package com.example.govefficientapp.View.Citizen;

import static com.example.govefficientapp.Model.MaintenanceReportDAO.ReportStatus.REJECTED;
import static com.example.govefficientapp.Model.MaintenanceReportDAO.ReportStatus.SUBMITTED;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.MaintenanceReportDAO.ReportStatus;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.R;
import com.example.govefficientapp.Facade.AppFacade;  // Adjust the package name if you placed it elsewhere
import com.example.govefficientapp.View.AI.AIActivity;
import com.example.govefficientapp.View.LoginActivity;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;

import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;

import android.widget.TextView;
import android.widget.Toast;
import java.util.HashMap;
import java.util.List;

import java.util.Map;
import java.util.concurrent.TimeUnit;
import android.view.Menu;
import android.view.MenuItem;


/**
 * Activity representing the main screen for citizen users.
 * Allows viewing and managing submitted maintenance reports,
 * including report creation, viewing details, and checking status.
 * @author Howard Zhang
 */
public class CitizenActivity extends AppCompatActivity {
    /** Application facade providing centralized access to services */
    private AppFacade appFacade;

    /** Layout container to hold dynamically generated report cards */
    private LinearLayout reportContainer;

    /** Text view shown when no reports exist */
    private TextView noCurReportText;

    /** Button to create a new report */
    private Button createReportBtn;

    /** Button to launch AI assistant */
    private Button btAI;

    /** Logged-in user's ID */
    private int userID;

    /** Logged-in user's email */
    private String email;

    /** Currently logged-in user */
    private User user;

    /** Interval for refreshing report list (10 seconds) */
    private static final long REFRESH_INTERVAL_MS =
            TimeUnit.SECONDS.toMillis(10);


    /** Handler for periodic UI refresh */
    private final Handler refreshHandler = new Handler(Looper.getMainLooper());

    /** Runnable that refreshes report list periodically */
    private final Runnable refreshRunnable = new Runnable() {
        @Override
        public void run() {
            user = appFacade.gerUserById(getIntent().getIntExtra("id", -1));
            refreshReportList(user, email);
            refreshHandler.postDelayed(this, REFRESH_INTERVAL_MS);
        }
    };

    /** Launcher for CreateANewReport activity */
    private ActivityResultLauncher<Intent> reportLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_citizen);// Load layout


        // Initialize views
        reportContainer = findViewById(R.id.report_container);
        noCurReportText = findViewById(R.id.tv_no_report);
        createReportBtn = findViewById(R.id.button_create_rp);
        btAI = findViewById(R.id.citizen_ai_button);

        appFacade = AppFacade.getInstance(getApplicationContext());// Singleton for app logic

        email = getIntent().getStringExtra("email");

        userID = getIntent().getIntExtra("id",-1);
        user = appFacade.getCurrentLoginUser();//Get current user


        // Handle null user (e.g. invalid login)
        if (user == null) {
            Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show();
            return;
        } else {
            Toast.makeText(this, "User: " + user.getName() + " has been logged in.", Toast.LENGTH_SHORT).show();
        }


        // Register launcher to receive result from CreateANewReport activity
        reportLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        refreshReportList(user, email);
                    }
                }
        );


        // Launch CitizenAI when button is clicked.
        btAI.setOnClickListener(v -> {
            Intent intent = new Intent(this, AIActivity.class);
            intent.putExtra("email",email);
            intent.putExtra("id",userID);
            startActivity(intent);
        });



        // Launch CreateANewReport when button is clicked
        createReportBtn.setOnClickListener(v -> {
            Intent intent = new Intent(this, CreateANewReport.class);
            intent.putExtra("email",email);
            intent.putExtra("id",userID);
            reportLauncher.launch(intent);
        });
        //appFacade.citizenSubmitReport(user,"1","1",1.0,1.0);
        // Test case


        refreshReportList(user,email);// Load report list initially

    }

        //@Howard Zhang

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu from XML (menu_main.xml) and add items to the app bar
        getMenuInflater().inflate(R.menu.menu_main, menu);
        // Display the menu
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Check if the selected item is the "logout" menu item
        if (item.getItemId() == R.id.action_logout) {
            // Stop the data stream (if your app has an ongoing background service or stream)
            appFacade.stopStream();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            // Indicate the item was handled
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    //@Howard Zhang


    /**
     * Populates the report container with cards representing each submitted report.
     *
     * @param user  the citizen user
     * @param email the email used for context passing
     */
    private void refreshReportList(User user,String email) {
        List<MaintenanceReport> reportList = appFacade.citizenGetAllSubmittedReport(user);


        // Remove all cards except the first child
        if (reportContainer.getChildCount() > 1) {
            reportContainer.removeViews(1, reportContainer.getChildCount() - 1);
        }


        // Show message if no reports exist
        if (reportList == null || reportList.isEmpty()) {
            noCurReportText.setVisibility(View.VISIBLE);
        } else {
            noCurReportText.setVisibility(View.GONE);

            LayoutInflater inflater = LayoutInflater.from(this);


            // For each report, create a new card view
            for (MaintenanceReport report : reportList) {
                View cardView = inflater.inflate(R.layout.citizen_report_card, reportContainer, false);


                // Populate report card fields
                TextView reportIdView = cardView.findViewById(R.id.report_id);
                TextView toiView = cardView.findViewById(R.id.toi_citizen);
                int reportID = report.getReportId();
                String issueType = report.getIssueType().toString();
                String description = report.getDescription();
                double latitude = report.getLatitude();
                double longitude = report.getLongitude();
                String submitTime = report.getSubmitTime().toString();
                reportIdView.setText("Report ID: #" + reportID);
                toiView.setText("Type of issue: "+ issueType);
                Button detailBtn = cardView.findViewById(R.id.btn_report_detail);
                Button statusBtn = cardView.findViewById(R.id.btn_status);


                // When user clicks "Details", go to report detail screen
                detailBtn.setOnClickListener(v -> {
                    Intent intent = new Intent(this, Detail.class);
                    intent.putExtra("reportID",reportID);
                    intent.putExtra("email",email);
                    intent.putExtra("issueType",issueType);
                    intent.putExtra("description",description);
                    intent.putExtra("latitude",latitude);
                    intent.putExtra("longitude",longitude);
                    intent.putExtra("submitTime",submitTime);
                    intent.putExtra("id",userID);
                    startActivity(intent);
                });

                // When user clicks "Status", show status dialog
                statusBtn.setOnClickListener(v -> {
                    ReportStatus currentStatus = report.getCurrentStatus();

                    LayoutInflater inflaterStatus = getLayoutInflater();
                    View dialogView = inflaterStatus.inflate(R.layout.activity_citizen_status, null);

                    ImageView ballSubmitted = dialogView.findViewById(R.id.ball_submitted);
                    ImageView ballApproved = dialogView.findViewById(R.id.ball_approved);
                    ImageView ballWorking = dialogView.findViewById(R.id.ball_working);
                    ImageView ballDone = dialogView.findViewById(R.id.ball_done);

                    ImageView[] balls = {ballSubmitted, ballApproved, ballWorking, ballDone};

                    Map<ReportStatus, Integer> statusPosition = new HashMap<>();
                    statusPosition.put(SUBMITTED, 0);
                    statusPosition.put(ReportStatus.APPROVED, 1);
                    statusPosition.put(ReportStatus.WORKING, 2);
                    statusPosition.put(ReportStatus.DONE, 3);
                    TextView statusMessage = dialogView.findViewById(R.id.status_message);

                    int currentPosition = statusPosition.getOrDefault(currentStatus, -1);

                    for (int i = 0; i < balls.length; i++) {
                        if (i <= currentPosition) {
                            balls[i].setImageResource(R.drawable.ball_active);
                        } else {
                            balls[i].setImageResource(R.drawable.ball_inactive);
                        }
                    }

                    if(currentStatus == REJECTED){
                        for (ImageView ball : balls){
                            ball.setImageResource(R.drawable.ball_inactive);
                        }
                    }

                    switch (currentStatus) {
                        case SUBMITTED:
                            statusMessage.setText("Your report has been submitted.");
                            break;
                        case APPROVED:
                            statusMessage.setText("Your report has been approved.");
                            break;
                        case REJECTED:
                            statusMessage.setText("Your report was rejected.");
                            break;
                        case WORKING:
                            statusMessage.setText("Your report is being worked on.");
                            break;
                        case DONE:
                            statusMessage.setText("Your report is done!");
                            break;
                        default:
                            statusMessage.setText("Unknown status.");
                            break;
                    }

                    new AlertDialog.Builder(this)
                            .setTitle("Report Progress")
                            .setView(dialogView)
                            .setPositiveButton("OK", null)
                            .show();
                });

                reportContainer.addView(cardView); // Add card to layout
            }
        }
    }


    @Override
    protected void onResume() {
        super.onResume();
        refreshHandler.postDelayed(refreshRunnable, REFRESH_INTERVAL_MS);

    }

    @Override
    protected void onPause() {
        super.onPause();
        refreshHandler.removeCallbacks(refreshRunnable);

    }

}