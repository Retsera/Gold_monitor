package com.example.baitapquatrinh_b1.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.baitapquatrinh_b1.database.AppDatabase;
import com.example.baitapquatrinh_b1.database.HistoryEntity;
import com.example.baitapquatrinh_b1.databinding.FragmentConverterBinding;
import com.example.baitapquatrinh_b1.model.GoldPrice;
import com.example.baitapquatrinh_b1.network.GoldResponse;
import com.example.baitapquatrinh_b1.network.RetrofitClient;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ConverterFragment extends Fragment {
    private FragmentConverterBinding binding;
    private List<GoldPrice> goldPrices = new ArrayList<>();
    private GoldPrice selectedGold;
    private DecimalFormat formatter = new DecimalFormat("#,###.##");
    private static final String API_KEY = "68032184f17a664bd89efbc2a87e7a45";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentConverterBinding.inflate(inflater, container, false);
        
        fetchPrices();
        setupListeners();
        
        return binding.getRoot();
    }

    private void fetchPrices() {
        RetrofitClient.getApiService().getLatestPrices(API_KEY, "USD", "XAU,VND")
                .enqueue(new Callback<GoldResponse>() {
            @Override
            public void onResponse(Call<GoldResponse> call, Response<GoldResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    processData(response.body());
                }
            }
            @Override
            public void onFailure(Call<GoldResponse> call, Throwable t) {}
        });
    }

    private void processData(GoldResponse data) {
        if (data.rates == null) return;
        Double xauPerUsd = data.rates.get("XAU");
        Double vndPerUsd = data.rates.get("VND");
        if (xauPerUsd == null || vndPerUsd == null) return;

        double priceOunceUsd = 1.0 / xauPerUsd;
        double priceOunceVnd = priceOunceUsd * vndPerUsd;
        double priceTaelVnd = priceOunceVnd * 1.20565;

        goldPrices.clear();
        goldPrices.add(new GoldPrice("Vàng SJC (Lượng)", priceTaelVnd, priceTaelVnd, "VND"));
        goldPrices.add(new GoldPrice("Vàng 24K (Lượng)", priceTaelVnd * 0.97, priceTaelVnd * 0.97, "VND"));
        goldPrices.add(new GoldPrice("Vàng Ounce (USD)", priceOunceUsd, priceOunceUsd, "USD"));

        setupSpinner();
    }

    private void setupSpinner() {
        if (getContext() == null) return;
        List<String> names = new ArrayList<>();
        for (GoldPrice p : goldPrices) names.add(p.getType());
        
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, names);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerGoldType.setAdapter(adapter);
        
        binding.spinnerGoldType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedGold = goldPrices.get(position);
                calculate();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupListeners() {
        binding.etAmount.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculate();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });
        binding.btnSaveHistory.setOnClickListener(v -> saveToHistory());
    }

    private void calculate() {
        if (selectedGold == null) return;
        String amountStr = binding.etAmount.getText().toString();
        if (amountStr.isEmpty()) {
            binding.tvResultVnd.setText("Kết quả: 0 " + selectedGold.getUnit());
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            double total = amount * selectedGold.getSellPrice();
            binding.tvResultVnd.setText("Kết quả: " + formatter.format(total) + " " + selectedGold.getUnit());
        } catch (NumberFormatException e) {
            binding.tvResultVnd.setText("Lỗi định dạng");
        }
    }

    private void saveToHistory() {
        if (selectedGold == null) return;
        String amountStr = binding.etAmount.getText().toString();
        if (amountStr.isEmpty()) return;

        double amount = Double.parseDouble(amountStr);
        String result = binding.tvResultVnd.getText().toString().replace("Kết quả: ", "");
        String date = new SimpleDateFormat("dd/MM HH:mm", Locale.getDefault()).format(new Date());

        HistoryEntity entity = new HistoryEntity(date, selectedGold.getType(), amount, result);

        new Thread(() -> {
            AppDatabase.getInstance(requireContext()).historyDao().insert(entity);
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    Toast.makeText(getContext(), "Đã lưu lịch sử", Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }
}
