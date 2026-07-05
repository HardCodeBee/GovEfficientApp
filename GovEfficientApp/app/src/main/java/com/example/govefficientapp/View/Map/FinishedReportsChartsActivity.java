package com.example.govefficientapp.View.Map;

import android.graphics.Paint;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;

import com.example.govefficientapp.Facade.AppFacade;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.*;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.example.govefficientapp.R;

import java.util.*;


/**
 * Activity that visualizes finished maintenance reports
 * Displays data in bar, line, and pie charts
 * @author Ruimin Ba
 */
public class FinishedReportsChartsActivity extends AppCompatActivity {

    private AppFacade facade;
    private BarChart barChart;
    private LineChart lineChart;
    private PieChart pieChart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_finish);

        // Initialize the app facade instance
        facade = AppFacade.getInstance(getApplicationContext());

        // Bind chart views
        barChart = findViewById(R.id.barChart1);
        lineChart = findViewById(R.id.lineChart1);
        pieChart = findViewById(R.id.pieChart1);

        List<MaintenanceReport> reports = loadFinishReports();
        // Calculate monthly counts for REJECTED and DONE statuses
        Map<String, Map<String, Integer>> monthlyData = getMonthlyStatusCount(reports);
        // Calculate total counts for REJECTED and DONE statuses
        Map<String, Integer> totalData = getTotalStatusCount(reports);

        // Setup the three charts
        setupBarChart(barChart, monthlyData, Arrays.asList("REJECTED", "DONE"));
        setupLineChart(lineChart, monthlyData, Arrays.asList("REJECTED", "DONE"));
        setupPieChart(pieChart, totalData);
    }

    /**
     * Loads Finish reports from the local JSON file.
     *
     * @return a list of report
     */
    private List<MaintenanceReport> loadFinishReports() {
        return facade.coordinatorGetAllFinishedReports();
    }

    /**
     * Calculates monthly counts of statuses (REJECTED, DONE).
     *
     * @param reports the list of reports
     * @return map (month,status-count map)
     */
    private Map<String, Map<String, Integer>> getMonthlyStatusCount(List<MaintenanceReport> reports) {
        Map<String, Map<String, Integer>> map = new TreeMap<>();
        for (MaintenanceReport i : reports) {
            String month = i.getSubmitTime().getYear() + "-" + String.format("%02d", i.getSubmitTime().getMonthValue());
            String status = i.getCurrentStatus().toString();
            if (!status.equals("REJECTED") && !status.equals("DONE")) continue;

            map.putIfAbsent(month, new HashMap<>());
            Map<String, Integer> count = map.get(month);
            count.put(status, count.getOrDefault(status, 0) + 1);
        }
        return map;
    }

    /**
     * Calculates total counts of statuses (REJECTED, DONE).
     *
     * @param reports the list of reports
     * @return a map of status to total count
     */
    private Map<String, Integer> getTotalStatusCount(List<MaintenanceReport> reports) {
        Map<String, Integer> map = new HashMap<>();
        for (MaintenanceReport i : reports) {
            String s = i.getCurrentStatus().toString();
            if (!s.equals("REJECTED") && !s.equals("DONE")) continue;

            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        return map;
    }

    /**
     * set up bar chart to show monthly counts.
     * @param chart    the chart
     * @param data     the monthly status count data
     * @param list list of statuses
     */
    private void setupBarChart(BarChart chart, Map<String, Map<String, Integer>> data, List<String> list) {
        List<BarEntry> entries1 = new ArrayList<>();
        List<BarEntry> entries2 = new ArrayList<>();
        List<String> labels = new ArrayList<>(data.keySet());

        for (int i = 0; i < labels.size(); i++) {
            Map<String, Integer> count = data.get(labels.get(i));
            entries1.add(new BarEntry(i, count.getOrDefault(list.get(0), 0)));
            entries2.add(new BarEntry(i, count.getOrDefault(list.get(1), 0)));
        }

        BarDataSet set1 = new BarDataSet(entries1, list.get(0));
        BarDataSet set2 = new BarDataSet(entries2, list.get(1));

        set1.setColor(Color.RED);
        set2.setColor(Color.GREEN);
        set1.setValueTextSize(10f);
        set2.setValueTextSize(10f);
        set1.setDrawValues(false);
        //set2.setDrawValues(false);


        BarData barData = new BarData(set1, set2);
        barData.setBarWidth(0.4f);

        chart.setData(barData);
        chart.setFitBars(true);

        XAxis xAxis = chart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
        xAxis.setGranularity(1f);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setTextSize(10f);

        chart.getAxisLeft().setTextSize(10f);
        chart.getAxisRight().setEnabled(false);
        chart.getLegend().setTextSize(10f);
        chart.getLegend().setXEntrySpace(10f);
        chart.getLegend().setYEntrySpace(5f);

        chart.getDescription().setEnabled(true);
        chart.getDescription().setText("X: Month   Y: Count");
        chart.getDescription().setTextSize(10f);
        chart.getDescription().setTextAlign(Paint.Align.RIGHT);

        chart.setDragEnabled(true);
        chart.setScaleEnabled(true);
        chart.setVisibleXRangeMaximum(6); //slideing

        chart.post(() -> {
            chart.getDescription().setPosition(chart.getWidth() - 10f, chart.getHeight() - 10f);
            chart.invalidate();
        });
    }


    /**
     * set up a line chart to show trends over time.
     * @param chart    the chart
     * @param data     the monthly status count data
     * @param list list of statuses
     */
    private void setupLineChart(LineChart chart, Map<String, Map<String, Integer>> data, List<String> list) {
        List<Entry> entries1 = new ArrayList<>();
        List<Entry> entries2 = new ArrayList<>();
        List<String> labels = new ArrayList<>(data.keySet());

        for (int i = 0; i < labels.size(); i++) {
            Map<String, Integer> count = data.get(labels.get(i));
            int val1 = count.getOrDefault(list.get(0), 0);
            int val2 = count.getOrDefault(list.get(1), 0);
            int total = val1 + val2;
            entries1.add(new Entry(i, total == 0 ? 0 : val1 * 100f / total));
            entries2.add(new Entry(i, total == 0 ? 0 : val2 * 100f / total));
        }

        LineDataSet set1 = new LineDataSet(entries1, list.get(0) + " %");
        LineDataSet set2 = new LineDataSet(entries2, list.get(1) + " %");
        set1.setColor(Color.RED);
        set1.setCircleColor(Color.RED);
        set2.setColor(Color.GREEN);
        set2.setCircleColor(Color.GREEN);
        set1.setLineWidth(2f);
        set2.setLineWidth(2f);
        set1.setCircleRadius(3f);
        set2.setCircleRadius(3f);
        set1.setValueTextSize(10f);
        set2.setValueTextSize(10f);
        chart.setData(new LineData(set1, set2));



        //X
        XAxis xAxis = chart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
        xAxis.setGranularity(1f);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setTextSize(10f);

        chart.getAxisLeft().setTextSize(10f);
        chart.getAxisRight().setEnabled(false);
        chart.getLegend().setTextSize(10f);

        chart.setDragEnabled(true);
        chart.setScaleEnabled(true);
        chart.setVisibleXRangeMaximum(6);

        chart.getDescription().setEnabled(true);
        chart.getDescription().setText("X: Month   Y: Percentage");
        chart.getDescription().setTextSize(10f);
        chart.getDescription().setTextAlign(Paint.Align.RIGHT);

        chart.post(() -> {
            chart.getDescription().setPosition(chart.getWidth() - 10f, chart.getHeight() - 10f);
            chart.invalidate();
        });
    }

    /**
     * set up a pie chart to show the total distribution of statuses
     * @param chart      chart
     * @param map total counts of each status
     */
    private void setupPieChart(PieChart chart, Map<String, Integer> map) {
        List<PieEntry> list = new ArrayList<>();
        List<Integer> colors = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            list.add(new PieEntry(entry.getValue(), entry.getKey()));
            if (entry.getKey().equals("REJECTED")) {
                colors.add(Color.RED);
            } else if (entry.getKey().equals("DONE")) {
                colors.add(Color.GREEN);
            } else {
                colors.add(Color.GRAY);
            }
        }

        PieDataSet set = new PieDataSet(list, "");
        set.setColors(colors);
        set.setValueTextSize(10f);

        chart.setData(new PieData(set));
        chart.getLegend().setTextSize(10f);
        chart.getDescription().setEnabled(false);
        chart.invalidate();
    }

}
