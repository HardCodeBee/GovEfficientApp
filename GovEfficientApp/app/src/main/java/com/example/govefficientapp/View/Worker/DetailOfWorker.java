package com.example.govefficientapp.View.Worker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


import com.example.govefficientapp.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;


/**
 * Activity that displays detailed information about a maintenance report
 * assigned to a worker. Includes issue type, description, coordinates, and timestamp.
 * @author Howard Zhang
 */
public class DetailOfWorker extends AppCompatActivity {

    /** Button to return to the main worker activity */
    private FloatingActionButton btReturn;

    /** Text view showing the type of issue reported */
    private TextView tvIssueType;

    /** Text view showing the report's description */
    private TextView tvDescription;

    /** Text view displaying the latitude of the reported issue */
    private TextView tvLatitude;

    /** Text view displaying the longitude of the reported issue */
    private TextView tvLongitude;

    /** Text view showing when the report was submitted */
    private TextView tvSubmitTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_worker_detail);// Set the layout for the worker's detail view


        // Bind UI elements to layout components
        btReturn = findViewById(R.id.worker_back_button_detail);
        tvIssueType = findViewById(R.id.tv_issueType_content_wk);
        tvDescription = findViewById(R.id.tv_description_content_wk);
        tvLatitude = findViewById(R.id.tv_latitude_content_wk);
        tvLongitude = findViewById(R.id.tv_longitude_content_wk);
        tvSubmitTime = findViewById(R.id.tv_submitTime_content_wk);


        // Get the email of the current worker from the intent (passed from the previous activity)
        String email = getIntent().getStringExtra("email");

        // Populate the TextViews with data from the intent
        setContent();

        // Set the return button to go back to WorkerActivity and pass back the email
        btReturn.setOnClickListener(v->{
            Intent intent = new Intent(this, WorkerActivity.class);
            intent.putExtra("email",email);
            finish();
        });

    }


    /**
     * Extracts report details from the intent and displays them in the UI.
     */
    private void setContent(){
        String issueType = getIntent().getStringExtra("issueType");
        String description = getIntent().getStringExtra("description");
        double latitude = getIntent().getDoubleExtra("latitude",-1.0);
        double longitude = getIntent().getDoubleExtra("longitude",-1.0);
        String submitTime = getIntent().getStringExtra("submitTime");


        String latitudeStr = String.valueOf(latitude);
        String longitudeStr = String.valueOf(longitude);


        tvIssueType.setText(issueType);
        tvDescription.setText(description);
        tvLatitude.setText(latitudeStr);
        tvLongitude.setText(longitudeStr);
        tvSubmitTime.setText(submitTime);
    }
}

