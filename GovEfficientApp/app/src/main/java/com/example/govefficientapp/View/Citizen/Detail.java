package com.example.govefficientapp.View.Citizen;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import com.example.govefficientapp.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;


/**
 * Activity that displays detailed information about a specific maintenance report.
 * Information includes issue type, description, coordinates, and submission time.
 * @author Howard Zhang
 */
public class Detail extends AppCompatActivity {

    /** Return button to go back to the main CitizenActivity screen */
    private FloatingActionButton btReturn;

    /** Text view displaying the issue type of the report */
    private TextView tvIssueType;

    /** Text view displaying the report's description */
    private TextView tvDescription;

    /** Text view displaying the latitude coordinate */
    private TextView tvLatitude;

    /** Text view displaying the longitude coordinate */
    private TextView tvLongitude;

    /** Text view displaying the submission timestamp */
    private TextView tvSubmitTime;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_citizen_detail);// Load the detail screen layout

        // Bind UI elements to layout components
        btReturn = findViewById(R.id.citizen__back_button_dt);
        tvIssueType = findViewById(R.id.tv_issueType_content);
        tvDescription = findViewById(R.id.tv_description_content);
        tvLatitude = findViewById(R.id.tv_latitude_content);
        tvLongitude = findViewById(R.id.tv_longitude_content);
        tvSubmitTime = findViewById(R.id.tv_submitTime_content);

        // Get email from the intent (used when navigating back)
        String email = getIntent().getStringExtra("email");

        // Set values to the text views from intent extras
        setText();


        // Return button logic: go back to CitizenActivity and pass back the email
        btReturn.setOnClickListener(v->{
            Intent intent = new Intent(this, CitizenActivity.class);
            intent.putExtra("email",email);
            finish();
        });

    }

    /**
     * Extracts data from the intent extras and populates the corresponding TextViews.
     */
    private void setText(){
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
