package com.example.baitapquatrinh_b1.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitapquatrinh_b1.R;
import com.example.baitapquatrinh_b1.database.HistoryEntity;
import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {
    private List<HistoryEntity> historyList;

    public HistoryAdapter(List<HistoryEntity> historyList) {
        this.historyList = historyList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_history, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HistoryEntity history = historyList.get(position);
        holder.tvDate.setText(history.date);
        holder.tvDetails.setText(history.goldType + " - " + history.amount);
        holder.tvResult.setText(history.resultVnd);
    }

    @Override
    public int getItemCount() {
        return historyList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvDetails, tvResult;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tvHistoryDate);
            tvDetails = itemView.findViewById(R.id.tvHistoryDetails);
            tvResult = itemView.findViewById(R.id.tvHistoryResult);
        }
    }
}
