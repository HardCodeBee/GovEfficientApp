package com.example.govefficientapp.View.Citizen;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.govefficientapp.Facade.AppFacade;
import com.example.govefficientapp.Model.MaintenanceReportDAO.IssueType;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.R;
import com.example.govefficientapp.View.Map.LocationPickerActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;


/**
 * Activity that allows a citizen user to create and submit a new maintenance report.
 * Users can select an issue type, write a description, and specify a location manually or via GPS.
 * @author Howard Zhang
 */
public class CreateANewReport extends AppCompatActivity {
    /** Facade instance providing access to application logic */
    private AppFacade appFacade;


    /** Button to pick location using map (GPS) */
    private Button btGPS;


    /** Button to submit the report */
    private Button btSubmit;


    /** Button to cancel and return */
    private FloatingActionButton btReturn;

    /** Dropdown menu for selecting issue type */
    private Spinner spIssueType;

    /** Text input for issue description */
    private EditText etDescription;

    /** Text input for latitude coordinate */
    private EditText etLatitude;

    /** Text input for longitude coordinate */
    private EditText etLongitude;

    /** Current logged-in user */
    private User user;

    /** All available issue types */
    private IssueType[] issueTypes = IssueType.values();

    /** Launcher for LocationPickerActivity */
    private ActivityResultLauncher<Intent> pickLocationLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_citizen_createrp);

        appFacade = AppFacade.getInstance(getApplicationContext());

        // Bind UI components
        spIssueType = findViewById(R.id.spinner_cz_rp_it);
        etDescription = findViewById(R.id.et_description);
        etLatitude = findViewById(R.id.et_latitude);
        etLongitude = findViewById(R.id.et_longitude);
        btSubmit = findViewById(R.id.button_st);
        btGPS = findViewById(R.id.button_GPS);
        btReturn = findViewById(R.id.citizen_cp_back_button);


        // Get email passed from previous activity and find corresponding user
        String email = getIntent().getStringExtra("email");
        user = appFacade.getCurrentLoginUser();


        // Set up spinner and map picker
        initializeSpinner(issueTypes);

        mapSetUp();


        // Open LocationPickerActivity when GPS button is clicked
        btGPS.setOnClickListener(v -> {
            Intent intent = new Intent(this, LocationPickerActivity.class);
            pickLocationLauncher.launch(intent);
            intent.putExtra("email",email);
        });

        // Return to previous screen without submitting (cancel)
        btReturn.setOnClickListener(v->{
            setResult(RESULT_CANCELED);
            finish();
        });

        // Submit new report when all fields are valid
        btSubmit.setOnClickListener(v->{
            String issueType = spIssueType.getSelectedItem().toString();
            String enumName = issueType.toUpperCase().replace(" ", "_");
            String description = etDescription.getText().toString();
            String latitudeStr = etLatitude.getText().toString();
            String longitudeStr = etLongitude.getText().toString();
            if (issueType.isEmpty() || description.isEmpty() || latitudeStr.isEmpty() || longitudeStr.isEmpty()) {
                Toast.makeText(this, "Please fill all the text", Toast.LENGTH_SHORT).show();
                return;
            }
            try {
                double latitude = Double.parseDouble(latitudeStr);
                double longitude = Double.parseDouble(longitudeStr);

                appFacade.citizenSubmitReport(user, IssueType.valueOf(enumName), description, latitude, longitude);

                Intent resultIntent = new Intent();
                setResult(RESULT_OK, resultIntent);
                resultIntent.putExtra("email", email);
                finish();
            } catch (NumberFormatException e) {
                Toast.makeText(this, "latitude or longitude must be valid number", Toast.LENGTH_SHORT).show();
            }
        });
    }


    /**
     * Populates the issue type spinner with enum values.
     *
     * @param issueTypes array of IssueType enums
     */
    private void initializeSpinner(IssueType[] issueTypes){
        String[] issueTypeStrings = new String[issueTypes.length];

        for (int i = 0; i < issueTypes.length; i++) {
            issueTypeStrings[i] = issueTypes[i].toString();
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                issueTypeStrings
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spIssueType.setAdapter(adapter);
    }




    /**
     * Sets up a launcher to retrieve coordinates from a map-based location picker.
     */
    private void mapSetUp(){
        pickLocationLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        Intent data = result.getData();
                        if (data != null) {
                            String lat = data.getStringExtra("picked_latitude_str");
                            String lng = data.getStringExtra("picked_longitude_str");

                            etLatitude.setText(lat);
                            etLongitude.setText(lng);
                        }
                    }
                }
        );
    }
}
