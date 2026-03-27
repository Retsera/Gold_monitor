package com.example.baitapquatrinh_b1.fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.baitapquatrinh_b1.adapter.GoldAdapter;
import com.example.baitapquatrinh_b1.databinding.FragmentDashboardBinding;
import com.example.baitapquatrinh_b1.model.GoldPrice;
import com.example.baitapquatrinh_b1.network.GoldResponse;
import com.example.baitapquatrinh_b1.network.RetrofitClient;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DashboardFragment extends Fragment {
    private FragmentDashboardBinding binding;
    private static final String API_KEY = "68032184f17a664bd89efbc2a87e7a45";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDashboardBinding.inflate(inflater, container, false);
        binding.rvGoldPrices.setLayoutManager(new LinearLayoutManager(getContext()));
        fetchGoldPrices();
        return binding.getRoot();
    }

    private void fetchGoldPrices() {
        // Fetching prices with USD as base for simplicity in calculation
        RetrofitClient.getApiService().getLatestPrices(API_KEY, "USD", "XAU,XAG,VND")
                .enqueue(new Callback<GoldResponse>() {
            @Override
            public void onResponse(Call<GoldResponse> call, Response<GoldResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    updateUI(response.body());
                } else {
                    showError("Lỗi lấy dữ liệu API");
                }
            }

            @Override
            public void onFailure(Call<GoldResponse> call, Throwable t) {
                showError("Lỗi kết nối: " + t.getMessage());
            }
        });
    }

    private void updateUI(GoldResponse data) {
        if (data.rates == null) return;

        Double xauPerUsd = data.rates.get("XAU");
        Double vndPerUsd = data.rates.get("VND");

        if (xauPerUsd == null || vndPerUsd == null) return;

        // 1 XAU = 1 Ounce Gold
        // Price of 1 Ounce in USD = 1 / xauPerUsd
        double priceOunceUsd = 1.0 / xauPerUsd;
        double priceOunceVnd = priceOunceUsd * vndPerUsd;

        // 1 Lượng (Tael) ≈ 1.20565 Ounces
        double priceTaelVnd = priceOunceVnd * 1.20565;

        List<GoldPrice> prices = new ArrayList<>();
        prices.add(new GoldPrice("Vàng Thế Giới", priceOunceUsd, priceOunceUsd, "USD/Ounce"));
        prices.add(new GoldPrice("Vàng SJC (Quy đổi)", priceTaelVnd * 0.98, priceTaelVnd, "VND/Lượng"));
        prices.add(new GoldPrice("Vàng 24K (Quy đổi)", priceTaelVnd * 0.95, priceTaelVnd * 0.97, "VND/Lượng"));
        
        GoldAdapter adapter = new GoldAdapter(prices);
        binding.rvGoldPrices.setAdapter(adapter);
    }

    private void showError(String msg) {
        if (getContext() != null) {
            Toast.makeText(getContext(), msg, Toast.LENGTH_SHORT).show();
        }
    }
}
