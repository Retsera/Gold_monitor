package com.example.baitapquatrinh_b1.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.baitapquatrinh_b1.adapter.HistoryAdapter;
import com.example.baitapquatrinh_b1.database.AppDatabase;
import com.example.baitapquatrinh_b1.database.HistoryEntity;
import com.example.baitapquatrinh_b1.databinding.FragmentHistoryBinding;
import java.util.List;

public class HistoryFragment extends Fragment {
    private FragmentHistoryBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHistoryBinding.inflate(inflater, container, false);
        setupRecyclerView();
        loadHistory();
        return binding.getRoot();
    }

    private void setupRecyclerView() {
        binding.rvHistory.setLayoutManager(new LinearLayoutManager(getContext()));
    }

    private void loadHistory() {
        new Thread(() -> {
            List<HistoryEntity> historyList = AppDatabase.getInstance(requireContext()).historyDao().getAllHistory();
            requireActivity().runOnUiThread(() -> {
                HistoryAdapter adapter = new HistoryAdapter(historyList);
                binding.rvHistory.setAdapter(adapter);
            });
        }).start();
    }
}
