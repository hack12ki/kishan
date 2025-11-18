package com.example.MoneyManager.Fragment;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.MoneyManager.Classes.CustomMarkerView;
import com.example.MoneyManager.Database.DAO.TransactionDao;
import com.example.MoneyManager.Database.MyRoomDatabase;
import com.example.MoneyManager.Models.MonthTotal;
import com.example.MoneyManager.R;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TotalStatsFragment extends Fragment {
    ImageView btnBack;
    private TextView tvTitle, tvMonthYear, tvBalanceAmount;
    private LineChart lineChart;
    private BarChart barChart;
    private NumberFormat currencyFmt;
     private LinearLayout chartContainer, barChartContainer;

    @Override
    public View  onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view =  inflater.inflate(R.layout.fragment_total_stats, container, false);

       btnBack = view.findViewById(R.id.btnBack);
        tvTitle = view.findViewById(R.id.tvTitle);
        tvMonthYear = view.findViewById(R.id.tvMonthYear);
        tvBalanceAmount = view.findViewById(R.id.tvBalanceAmount);
        chartContainer = view.findViewById(R.id.chartContainer);
        barChartContainer = view.findViewById(R.id.barchartContainer);

        lineChart = view.findViewById(R.id.chart);
        barChart = view.findViewById(R.id.barChart);

        currencyFmt = NumberFormat.getCurrencyInstance(Locale.getDefault());

        btnBack.setOnClickListener(v -> {
            FragmentManager fm = requireActivity().getSupportFragmentManager();
            fm.popBackStack();
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                View overlay = requireActivity().findViewById(R.id.overlayContainer);

                if (overlay != null) overlay.setVisibility(View.GONE);

            }, 150); // wait for exit animation to finish
        });

        tvMonthYear.setText("Nov 2025");
        setupLineChart(lineChart);
        setupBarChart(barChart);
//      setupChartMonthRows(view);

//        loadSampleData();
        loadChartData();

        return view;
    }
    private void setupLineChart(LineChart chart) {
        // === Chart setup ===
        // --- Chart Setup ---
        List<Entry> entries = new ArrayList<>();
        entries.add(new Entry(0, -6929));
        entries.add(new Entry(1, -31589));
        entries.add(new Entry(2, -31589));
        entries.add(new Entry(3, 2534165));
        entries.add(new Entry(4, 2534165));


        LineDataSet dataSet = new LineDataSet(entries, "");
        dataSet.setMode(LineDataSet.Mode.LINEAR);
        dataSet.setDrawValues(false);
        dataSet.setColor(Color.parseColor("#2196F3"));
        dataSet.setLineWidth(1.0f);
        dataSet.setDrawCircles(true);
        dataSet.setCircleColor(Color.parseColor("#2196F3"));
        dataSet.setCircleHoleColor(Color.WHITE);
        dataSet.setCircleRadius(4f);
        dataSet.setDrawFilled(false);
        dataSet.setDrawHighlightIndicators(false);

        LineData data = new LineData(dataSet);
        chart.setData(data);

        chart.getDescription().setEnabled(false);
        chart.getLegend().setEnabled(false);
        chart.setDrawGridBackground(false);
        chart.setTouchEnabled(true);
        chart.setScaleEnabled(false);

// X-Axis labels (months)
        String[] months = {"Jun", "Jul", "Aug", "Sep", "Oct", "Nov"};
        CustomMarkerView marker = new CustomMarkerView(getContext(), R.layout.marker_linechart);
        marker.setChartView(lineChart);
        lineChart.setMarker(marker);


        XAxis xAxis = chart.getXAxis();
        xAxis.setDrawLabels(false); // ❌ Hide months from chart
        xAxis.setDrawGridLines(false);
        xAxis.setDrawAxisLine(false);

        chart.setDrawGridBackground(true);
        chart.setGridBackgroundColor(Color.parseColor("#FAFAFA"));
        chart.setDrawBorders(true);
        chart.setBorderColor(Color.parseColor("#E0E0E0"));
        chart.setBorderWidth(1f);

// Y-Axis setup
        YAxis leftAxis = chart.getAxisLeft();
        leftAxis.setDrawGridLines(true);
        leftAxis.setGridColor(Color.parseColor("#E0E0E0")); // light gray grid lines
        leftAxis.setGridLineWidth(1f);
        leftAxis.setTextSize(10f);
        leftAxis.setDrawAxisLine(false);
        leftAxis.setAxisMinimum(-2000000f);
        leftAxis.setAxisMaximum(4000000f);
        leftAxis.setLabelCount(4, true); // ✅ exactly 4 labels
        leftAxis.setGranularityEnabled(true);
        leftAxis.setGranularity(2000000f); // ✅ one grid line every 2M

        leftAxis.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                float absValue = Math.abs(value);
                if (absValue >= 1000000)
                    return String.format("%s%.0fM", (value < 0 ? "-" : ""), absValue / 1000000f);
                else if (absValue >= 1000)
                    return String.format("%s%.0fK", (value < 0 ? "-" : ""), absValue / 1000f);
                else
                    return String.format("%.0f", value);
            }
        });
        chart.getAxisRight().setEnabled(false);

        leftAxis.setSpaceTop(0f);
        leftAxis.setSpaceBottom(0f);
        chart.invalidate();

// --- Add month + value layout below chart ---
        chart.post(() -> {
            chartContainer.removeAllViews();
            chartContainer.addView(chart);

            LinearLayout valueRow = new LinearLayout(requireContext());
            valueRow.setOrientation(LinearLayout.HORIZONTAL);
            valueRow.setLayoutParams(new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            ));
            valueRow.setGravity(Gravity.CENTER);
            valueRow.setPadding(16, 4, 16, 8);


            // Use same months array — don't redefine it
            String[] valueLabels = {
                    "-6,929.00", "-31,589.00", "-31,589.00",
                    "2,534,165.00", "2,534,165.00", "2,534,165.00"
            };

            for (int i = 0; i < months.length; i++) {
                // Each month+value column
                LinearLayout column = new LinearLayout(requireContext());
                column.setOrientation(LinearLayout.VERTICAL);
                column.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
                column.setGravity(Gravity.CENTER_HORIZONTAL);

                TextView monthTv = new TextView(requireContext());
                monthTv.setText(months[i]);
                monthTv.setTextSize(10f);
                monthTv.setTextColor(Color.parseColor("#707070"));
                monthTv.setGravity(Gravity.CENTER);

                TextView valueTv = new TextView(requireContext());
                valueTv.setText(valueLabels[i]);
                valueTv.setTextSize(7f);
                valueTv.setGravity(Gravity.CENTER);

                // Color code positive/negative
                if (valueLabels[i].startsWith("-")) {
                    valueTv.setTextColor(Color.parseColor("#E53935")); // red
                } else {
                    valueTv.setTextColor(Color.parseColor("#1E88E5")); // blue
                }

                column.addView(monthTv);
                column.addView(valueTv);
                valueRow.addView(column);

                // Add divider except after last column
                if (i < months.length - 1) {
                    View divider = new View(requireContext());
                    LinearLayout.LayoutParams dividerParams = new LinearLayout.LayoutParams(1, ViewGroup.LayoutParams.MATCH_PARENT);
                    dividerParams.setMargins(0, 8, 0, 8);
                    divider.setLayoutParams(dividerParams);
                    divider.setBackgroundColor(Color.parseColor("#E0E0E0"));
                    valueRow.addView(divider);
                }
            }

            chartContainer.addView(valueRow);
        });

    }
    private void setupBarChart(BarChart chart) {
        List<BarEntry> incomeEntries = new ArrayList<>();
        incomeEntries.add(new BarEntry(0, 0));
        incomeEntries.add(new BarEntry(1, 0));
        incomeEntries.add(new BarEntry(2, 0));
        incomeEntries.add(new BarEntry(3, 2565764));
        incomeEntries.add(new BarEntry(4, 0));
        incomeEntries.add(new BarEntry(5, 0));

        BarDataSet incomeSet = new BarDataSet(incomeEntries, "Income");
        incomeSet.setColor(Color.parseColor("#64B5F6")); // Blue

        BarData data = new BarData(incomeSet);
        data.setBarWidth(0.4f);
        data.setValueTextSize(10f);
        data.setValueTextColor(Color.BLACK);
        chart.setData(data);

        XAxis xAxis = chart.getXAxis();
        xAxis.setDrawLabels(false); // ❌ Hide months from chart
        xAxis.setDrawGridLines(false);
        xAxis.setDrawAxisLine(false);

        chart.setDrawGridBackground(true);
        chart.setGridBackgroundColor(Color.parseColor("#FAFAFA")); // very light gray box background

        chart.setBorderColor(Color.parseColor("#E0E0E0")); // border color like box edge

        chart.getAxisRight().setEnabled(false);
        chart.getDescription().setEnabled(false);
        chart.getLegend().setEnabled(false);

        YAxis leftAxis = barChart.getAxisLeft();
        leftAxis.setDrawGridLines(true);
        leftAxis.setGridColor(Color.parseColor("#E0E0E0"));
        leftAxis.setGridLineWidth(1f);
        leftAxis.setTextSize(10f);
        leftAxis.setDrawAxisLine(false);
        leftAxis.setAxisMinimum(0f);
        leftAxis.setAxisMaximum(4000000f);
        leftAxis.setLabelCount(4, true);
        leftAxis.setGranularityEnabled(true);
        leftAxis.setGranularity(2000000f);

        leftAxis.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                if (value >= 1000000) {
                    return String.format("%.0fM", value / 1000000f);
                } else if (value >= 1000) {
                    return String.format("%.0fK", value / 1000f);
                } else {
                    return String.format("%.0f", value);
                }
            }
        });

        chart.setTouchEnabled(false);
        chart.setScaleEnabled(false);
        chart.invalidate();

        if (barChartContainer.getChildCount() > 1) {
            barChartContainer.removeViews(1, barChartContainer.getChildCount() - 1);
        }

// --- Create horizontal row layout for chart labels ---
        LinearLayout rowLayout = new LinearLayout(requireContext());
        rowLayout.setOrientation(LinearLayout.HORIZONTAL);
        rowLayout.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        rowLayout.setPadding(8, 12, 8, 12);
        rowLayout.setGravity(Gravity.CENTER);
//        rowLayout.setBackgroundColor(Color.parseColor("#F9F9F9"));

// Month and data values
        String[] months = {"Jun", "Jul", "Aug", "Sep", "Oct", "Nov"};
        String[] income = {"2,000", "2,40,000", "00.00", "00.00", "00.00", "00.00"};
        String[] expense = {"-31000", "-28000", "-33K", "-25K", "-30K", "-27K"};

// --- Add one column for each month ---
        for (int i = 0; i < months.length; i++) {
            LinearLayout column = new LinearLayout(requireContext());
            LinearLayout.LayoutParams colParams =
                    new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            column.setLayoutParams(colParams);
            column.setOrientation(LinearLayout.VERTICAL);
            column.setGravity(Gravity.CENTER);

            // Month text (top)
            TextView monthText = new TextView(requireContext());
            monthText.setText(months[i]);
            monthText.setTextColor(Color.parseColor("#707070"));
            monthText.setTextSize(9f);
            monthText.setTypeface(Typeface.DEFAULT_BOLD);
            monthText.setGravity(Gravity.CENTER);
            monthText.setPadding(0, 0, 0, 4);

            // Income text (middle)
            TextView incomeText = new TextView(requireContext());
            incomeText.setText(income[i]);
            incomeText.setTextColor(Color.parseColor("#00AFD8")); // green
            incomeText.setTextSize(9f);
            incomeText.setGravity(Gravity.CENTER);

            // Expense text (bottom)
            TextView expenseText = new TextView(requireContext());
            expenseText.setText(expense[i]);
            expenseText.setTextColor(Color.parseColor("#D32F2F")); // red
            expenseText.setTextSize(9f);
            expenseText.setGravity(Gravity.CENTER);

            column.addView(monthText);
            column.addView(incomeText);
            column.addView(expenseText);

            // Add to row
            rowLayout.addView(column);
        }

        barChartContainer.addView(rowLayout);

    }

    private void loadChartData() {

        new Thread(() -> {

            MyRoomDatabase db = MyRoomDatabase.getDb(requireContext());
            TransactionDao dao = db.transactionDao();

            // Example: load totals for year
            List<MonthTotal> monthlyTotals = dao.getMonthlyTotals("2025");

            List<Entry> entries = new ArrayList<>();
            int i = 0;

            for (MonthTotal m : monthlyTotals) {
                entries.add(new Entry(i, (float) m.total));
                i++;
            }

            requireActivity().runOnUiThread(() -> setupLineChart(entries));

        }).start();
    }

    // --- YOUR METHOD GOES HERE ---
    private void setupLineChart(List<Entry> entries) {

        LineDataSet dataSet = new LineDataSet(entries, "");
        dataSet.setDrawValues(false);
        dataSet.setColor(Color.parseColor("#2196F3"));
        dataSet.setLineWidth(1.2f);
        dataSet.setDrawCircles(true);

        LineData data = new LineData(dataSet);
        lineChart.setData(data);
        lineChart.invalidate();
    }
//    private void loadSampleData() {
//
//        final String[] months = new String[]{"Jun", "Jul", "Aug", "Sep", "Oct", "Nov"};
//
//        List<Entry> lineEntries = new ArrayList<>();
//
//        float[] balances = new float[]{ -6929f, -31589f, -31589f, 2534165f, 2534165f};
//        for (int i = 0; i < balances.length; i++) {
//            lineEntries.add(new Entry(i, balances[i]));
//        }
//        LineDataSet lineSet = new LineDataSet(lineEntries, "Balance");
//        lineSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
//        lineSet.setLineWidth(2f);
//        lineSet.setCircleRadius(4f);
//        lineSet.setCircleColor(Color.parseColor("#FF7043"));
//        lineSet.setColor(Color.parseColor("#FF7043"));
//        lineSet.setDrawFilled(false);
//        lineSet.setDrawValues(false);
//
//        LineData lineData = new LineData(lineSet);
//
//        lineChart.setData(lineData);
//
//        lineChart.getXAxis().setValueFormatter(new ValueFormatter() {
//            @Override
//            public String getAxisLabel(float value, AxisBase axis) {
//                int idx = Math.round(value);
//                if (idx >= 0 && idx < months.length) return months[idx];
//
//                return "";
//            }
//        });
//
//        lineChart.invalidate();
//        lineChart.animateX(800);
//
//        List<BarEntry> barEntries = new ArrayList<>();
//        float[] incomes = new float[]{0f, 0f, 0f, 2565764f, 0f, 0f};
//        for (int i = 0; i < incomes.length; i++) barEntries.add(new BarEntry(i, incomes[i]));
//
//        BarDataSet barSet = new BarDataSet(barEntries, "Income");
//        barSet.setColor(Color.parseColor("#64B5F6"));
//        barSet.setDrawValues(false);
//
//        BarData barData = new BarData(barSet);
//        barData.setBarWidth(0.6f);
//
//
//        barChart.setData(barData);
//        barChart.getXAxis().setValueFormatter(new ValueFormatter() {
//            @Override
//            public String getAxisLabel(float value, AxisBase axis) {
//                int idx = Math.round(value);
//                if (idx >= 0 && idx < months.length) return months[idx];
//                return "";
//            }
//        });
//
//        barChart.invalidate();
//        barChart.animateY(800);
//    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

        View overlay = requireActivity().findViewById(R.id.overlayContainer);
        if (overlay != null) {
            overlay.setVisibility(View.GONE);
        }
    }
}