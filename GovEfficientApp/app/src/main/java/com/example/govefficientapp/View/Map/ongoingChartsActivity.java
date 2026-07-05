package com.example.govefficientapp.View.Map;

import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.view.View;

import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.*;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.example.govefficientapp.R;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import com.example.govefficientapp.Facade.AppFacade;







/**
 * Activity to visualize ongoing maintenance reports in real-time.
 * Displays data in bar, pie, and line charts using MPAndroidChart.
 * Periodically fetches updates from the AppFacade service layer.
 * @author Ruimin Ba
 */
public class ongoingChartsActivity extends AppCompatActivity {

    private BarChart barChart;
    private LineChart lineChart;
    private PieChart pieChart;
    private Handler handler = new Handler();
    private Random random = new Random();
    private AppFacade appFacade;


    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
    List<MaintenanceReport> ongoing = new ArrayList<>();
    private final Runnable fetchRealtimeReportsRunnable = new Runnable() {
        @Override
        public void run() {

            ongoing = appFacade.gerAllOngoingReport();
            //Log.d("aaa", String.valueOf(ongoing.size()));
            updateCharts();
            handler.postDelayed(this, 5000);//fetch ongoing reports every 5 seconds
        }
    };


    // Runnable that updates the line chart every 10 seconds
    private final Runnable updateLineChartRunnable = new Runnable() {
        @Override
        public void run() {
            updateLineChart(lineChart, ongoing);
            handler.postDelayed(this, 10000);//10s
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ongoing);

        appFacade = AppFacade.getInstance(getApplicationContext());

        barChart = findViewById(R.id.barChart2);
        lineChart = findViewById(R.id.lineChart2);
        pieChart = findViewById(R.id.pieChart2);

        handler.post(fetchRealtimeReportsRunnable);
        handler.post(updateLineChartRunnable);

        View decorView = getWindow().getDecorView();//full-screen layout
        decorView.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
    }


    // Stop periodic updates when activity is destroyed
    @Override

    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(fetchRealtimeReportsRunnable);
        handler.removeCallbacks(updateLineChartRunnable);
    }

    // Update bar and pie charts with the current report counts
    private void updateCharts() {
        Map<String, Integer> stateCount = getOngoingStateCount(ongoing);
        setupBarChart(barChart, stateCount);
        setupPieChart(pieChart, stateCount);
    }

    /**
     * Counts number of reports grouped by their current status.
     * @param reports list of reports
     * @return map of (status,count)
     */
    private Map<String, Integer> getOngoingStateCount(List<MaintenanceReport> reports) {
        Map<String, Integer> map = new HashMap<>();
        for (MaintenanceReport report : reports) {
            String status = report.getCurrentStatus().toString();
            map.put(status, map.getOrDefault(status, 0) + 1);
        }
        return map;
    }

    /**
     * Sets up the bar chart with given report counts.
     * @param chart BarChart instance to configure
     * @param map (status,count)
     */
    private void setupBarChart(BarChart chart, Map<String, Integer> map) {
        List<BarEntry> list = new ArrayList<>();
        List<String> list1 = new ArrayList<>(map.keySet());
        List<Integer> color = new ArrayList<>();

        for (int i = 0; i < list1.size(); i++) {
            String label = list1.get(i);
            list.add(new BarEntry(i, map.get(label)));
            color.add(getColorForStatus(label));
        }

        BarDataSet set = new BarDataSet(list, "Onging States");
        set.setColors(color);
        set.setValueTextSize(10f);

        BarData data = new BarData(set);
        chart.setData(data);
        //X-axis
        XAxis xAxis = chart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(list1));
        xAxis.setGranularity(1f);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawAxisLine(true);
        xAxis.setDrawGridLines(false);
        xAxis.setTextSize(10f);




        //other properties
        chart.getAxisLeft().setTextSize(10f);
        chart.getAxisRight().setEnabled(false);
        chart.getLegend().setTextSize(10f);
        chart.getDescription().setEnabled(true);
        chart.getDescription().setText("X: Status   Y: Count");
        chart.getDescription().setTextSize(10f);
        chart.getDescription().setTextAlign(Paint.Align.RIGHT);

        //update cart
        chart.post(() -> {
            float margin = 10f;
            chart.getDescription().setPosition(chart.getWidth() - margin, chart.getHeight() - margin);
            chart.invalidate();
        });
    }



    // Setup the pie chart with current status counts
    private void setupPieChart(PieChart chart, Map<String, Integer> stateCount) {
        List<PieEntry> list = new ArrayList<>();
        List<Integer> colors = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : stateCount.entrySet()) {
            list.add(new PieEntry(entry.getValue(), entry.getKey()));
            colors.add(getColorForStatus(entry.getKey()));
        }

        PieDataSet set = new PieDataSet(list, "");
        set.setColors(colors);
        set.setValueTextSize(10f);
        chart.setData(new PieData(set));
        applyChartStyle(chart);
        chart.invalidate();
    }



    /**
     * Updates the line chart with data showing status count trends.
     * @param chart LineChart
     * @param reports report list
     */
    private void updateLineChart(LineChart chart, List<MaintenanceReport> reports) {
        chart.getDescription().setEnabled(false);

        Map<String, List<Entry>> map1 = new HashMap<>();
        Map<String, List<String>> map2 = new HashMap<>();
        String[] arr = {"WORKING", "SUBMITTED", "APPROVED"};
        int max = 10;

        for (String status : arr) {
            map1.put(status, new ArrayList<>());
            map2.put(status, new ArrayList<>());
        }

        int pointIndex = 0;
        int totalReports = reports.size();

        // Sample report statuses at regular intervals
        for (int i = 0; i < totalReports; i += 4) {
            Map<String, Integer> snapshot = new HashMap<>();
            for (String status : arr) {
                snapshot.put(status, 0);
            }

            for (int j = 0; j <= i && j < totalReports; j++) {
                String status = reports.get(j).getCurrentStatus().toString();
                if (snapshot.containsKey(status)) {
                    snapshot.put(status, snapshot.get(status) + 1);
                }
            }

            String s = LocalDateTime.now().plusSeconds(i * 5).format(timeFormatter);

            for (String status : arr) {
                List<Entry> list = map1.get(status);
                list.add(new Entry(pointIndex, snapshot.get(status)));

                List<String> labels = map2.get(status);
                labels.add(s);
                if (list.size() > max) {
                    list.remove(0);
                    labels.remove(0);
                }
            }

            pointIndex++;
        }

        List<ILineDataSet> dataSets = new ArrayList<>();
        for (String status : arr) {
            LineDataSet dataSet = new LineDataSet(map1.get(status), status);
            dataSet.setColor(getColorForStatus(status));
            dataSet.setCircleColor(getColorForStatus(status));
            dataSet.setLineWidth(2f);
            dataSet.setCircleRadius(3f);
            dataSet.setDrawValues(false);
            dataSets.add(dataSet);
        }

        chart.setData(new LineData(dataSets));


        XAxis xAxis = chart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(map2.get("SUBMITTED")));
        xAxis.setGranularity(1f);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawAxisLine(true);
        xAxis.setDrawGridLines(false);
        xAxis.setTextSize(10f);


        chart.getAxisLeft().setTextSize(10f);
        chart.getAxisRight().setEnabled(false);

        chart.getLegend().setTextSize(10f);


        // Add description in lower-right
        chart.post(() -> {
            chart.getDescription().setEnabled(true);
            chart.getDescription().setText("X: Status   Y: Count");
            chart.getDescription().setTextSize(10f);
            chart.getDescription().setTextAlign(Paint.Align.RIGHT);
            chart.getDescription().setPosition(chart.getWidth() - 10f, chart.getHeight() - 10f); // 底部右侧
            chart.invalidate();
        });

        chart.invalidate();
    }



    // set colors
    private int getColorForStatus(String status) {
        switch (status) {
            case "WORKING":
                return Color.BLUE;
            case "SUBMITTED":
                return Color.rgb(255, 165, 0); // Orange
            case "APPROVED":
                return Color.GREEN;
            case "REJECTED":
                return Color.RED;
            case "DONE":
                return Color.MAGENTA;
            default:
                return Color.GRAY;
        }
    }
    //barchart style
    private void applyChartStyle(BarChart chart) {
        chart.getXAxis().setTextSize(10f);
        chart.getAxisLeft().setTextSize(10f);
        chart.getAxisRight().setTextSize(10f);
        chart.getLegend().setTextSize(10f);
        chart.getDescription().setEnabled(false);
    }


    //piechart style
    private void applyChartStyle(PieChart chart) {
        chart.getLegend().setTextSize(10f);
        chart.getDescription().setEnabled(false);
    }

}
