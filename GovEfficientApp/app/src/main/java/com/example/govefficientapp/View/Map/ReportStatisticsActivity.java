package com.example.govefficientapp.View.Map;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.govefficientapp.R;

/**
 * Transforming between report statistics charts and map
 * Provides buttons to access charts.
 * @author Ruimin Ba
 */
public class ReportStatisticsActivity extends AppCompatActivity {
    private Button button1, button2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_statistics);

        button1 = findViewById(R.id.finished);
        button2 = findViewById(R.id.ongoing);

        button1.setOnClickListener(v -> {
            Intent intent = new Intent(this, FinishedReportsChartsActivity.class);
            startActivity(intent);
        });
        button2.setOnClickListener(v -> {
            Intent intent = new Intent(this, ongoingChartsActivity.class);
            startActivity(intent);
        });
    }
}
