package com.example.MoneyManager.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.MoneyManager.Models.CategoryStat;
import com.example.MoneyManager.R;

import java.util.List;

public class CategoryStatsAdapter extends RecyclerView.Adapter<CategoryStatsAdapter.ViewHolder> {

    private List<CategoryStat> stats;

    public CategoryStatsAdapter(List<CategoryStat> stats) {
        this.stats = stats;

    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_category_stat, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CategoryStat stat = stats.get(position);

        holder.tvCategory.setText(stat.category);   
        holder.tvAmount.setText("$" + String.format("%.2f", stat.amount));
        holder.tvPercent.setText(stat.percent + "%");
        holder.tvPercent.setBackgroundColor(stat.color);

    }

    @Override
    public int getItemCount() {
        return stats.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvPercent, tvCategory, tvAmount;

        public ViewHolder(View itemView) {
            super(itemView);
            tvPercent = itemView.findViewById(R.id.tvPercent);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvAmount = itemView.findViewById(R.id.tvAmount);
        }
    }
}
