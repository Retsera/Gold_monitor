package com.example.baitapquatrinh_b1.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.baitapquatrinh_b1.R;
import com.example.baitapquatrinh_b1.model.GoldPrice;
import java.text.DecimalFormat;
import java.util.List;

public class GoldAdapter extends RecyclerView.Adapter<GoldAdapter.ViewHolder> {
    private List<GoldPrice> goldPrices;
    private DecimalFormat formatter = new DecimalFormat("#,###");

    public GoldAdapter(List<GoldPrice> goldPrices) {
        this.goldPrices = goldPrices;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_gold_price, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        GoldPrice price = goldPrices.get(position);
        holder.tvGoldType.setText(price.getType() + " (" + price.getUnit() + ")");
        holder.tvBuyPrice.setText("Mua: " + formatter.format(price.getBuyPrice()) + " VND");
        holder.tvSellPrice.setText("Bán: " + formatter.format(price.getSellPrice()) + " VND");
    }

    @Override
    public int getItemCount() {
        return goldPrices.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvGoldType, tvBuyPrice, tvSellPrice;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvGoldType = itemView.findViewById(R.id.tvGoldType);
            tvBuyPrice = itemView.findViewById(R.id.tvBuyPrice);
            tvSellPrice = itemView.findViewById(R.id.tvSellPrice);
        }
    }
}
