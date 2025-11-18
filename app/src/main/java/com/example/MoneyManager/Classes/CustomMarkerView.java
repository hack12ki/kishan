package com.example.MoneyManager.Classes;

import android.content.Context;
import android.widget.TextView;

import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.utils.MPPointF;
import com.example.MoneyManager.R;

public class CustomMarkerView extends MarkerView {

    private final TextView tvContent;
    private final String[] months; // For LineChart month labels

    // Constructor for PieChart (old behavior)
    public CustomMarkerView(Context context, int layoutResource) {
        super(context, layoutResource);
        this.months = null;
        tvContent = findViewById(R.id.tvContent);
    }

    // Overloaded constructor for LineChart (new behavior)
    public CustomMarkerView(Context context, int layoutResource, String[] months) {
        super(context, layoutResource);
        this.months = months;
        tvContent = findViewById(R.id.tvContent);
    }

    @Override
    public void refreshContent(Entry e, Highlight highlight) {
        if (e instanceof PieEntry) {
            // ✅ Existing PieChart logic (unchanged)
            PieEntry pieEntry = (PieEntry) e;
            String category = pieEntry.getLabel();
            float amount = pieEntry.getValue();

            tvContent.setText(category + "\n$ " + String.format("%,.2f", amount));

        } else {
            // ✅ New LineChart logic
            int index = (int) e.getX();
            float yValue = e.getY();

            String month = (months != null && index < months.length) ? months[index] : "";

            String sign = yValue < 0 ? "-$" : "$";
            float absValue = Math.abs(yValue);

            String formatted = String.format("%,.2f",absValue);
            tvContent.setText(month + "\n" + formatted);
        }

        super.refreshContent(e, highlight);
    }

    @Override
    public MPPointF getOffset() {
        // Centers horizontally, slightly above the chart point
        return new MPPointF(-(getWidth() / 2f), -getHeight() - 10f);
    }
}
