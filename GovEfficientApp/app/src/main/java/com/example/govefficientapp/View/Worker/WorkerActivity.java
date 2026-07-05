package com.example.govefficientapp.View.Worker;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.govefficientapp.Facade.AppFacade;  // Adjust package if necessary
import com.example.govefficientapp.Model.AssignmentDAO.Assignment;
import com.example.govefficientapp.Model.AssignmentDAO.AssignmentStatus;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.R;
import com.example.govefficientapp.View.AI.AIActivity;
import com.example.govefficientapp.View.LoginActivity;

import java.util.List;
import java.util.concurrent.TimeUnit;


/**
 * Activity for worker users to view and manage their ongoing assignments.
 * Workers can view assignment details, see instructions, and mark tasks as completed.
 * @author Howard Zhang
 */

public class WorkerActivity extends AppCompatActivity {

    /** Central app logic access via Facade pattern */
    private AppFacade appFacade;

    /** Container for dynamically populated assignment cards */
    private LinearLayout reportContainer;

    /** Button to view completed assignments */
    private Button btnVCA;

    /** Button to start AI service */
    private Button btnAI;

    /** Text shown when no current assignments exist */
    private TextView noCurReportText;

    /** Logged-in user's email */
    String email;

    /** Logged-in user's ID */
    private int userID;

    /** Logged-in user object */
    private User user;


    /** Refresh interval for updating the assignment list (10 seconds) */
    private static final long REFRESH_INTERVAL_MS =
            TimeUnit.SECONDS.toMillis(10); // refresh every 10s


    /** Handler for scheduling periodic UI updates */
    private final Handler refreshHandler = new Handler(Looper.getMainLooper());

    private final Runnable refreshRunnable = new Runnable() {
        @Override
        public void run() {
            user = appFacade.gerUserById(getIntent().getIntExtra("id", -1));
            refreshAssignmentList(user, email);
            refreshHandler.postDelayed(this, REFRESH_INTERVAL_MS);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_worker);// Load worker dashboard layout


        // Bind UI components
        reportContainer = findViewById(R.id.report_container_worker);
        noCurReportText = findViewById(R.id.tv_no_report_wk);
        btnVCA = findViewById(R.id.button_vca);
        btnAI =findViewById(R.id.worker_ai_button);

        // Retrieve the singleton instance of AppFacade
        appFacade = AppFacade.getInstance(getApplicationContext());

        // Retrieve email from intent and get user
        email = getIntent().getStringExtra("email");
        userID = getIntent().getIntExtra("id",-1);
        user = appFacade.getCurrentLoginUser();

        // Start AI service
        btnAI.setOnClickListener(v->{
            Intent intent = new Intent(this, AIActivity.class);
            intent.putExtra("email",email);
            intent.putExtra("id",userID);
            startActivity(intent);
        });

        // View Completed Assignments button
        btnVCA.setOnClickListener(v->{
            Intent intent = new Intent(this, ViewCompletedAssignments.class);
            intent.putExtra("email",email);
            intent.putExtra("id",userID);
            startActivity(intent);
        });


        // Populate assignment list on screen
        refreshAssignmentList(user,email);
    }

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



    /**
     * Loads and displays all ongoing assignments for the current worker.
     *
     * @param user  the currently logged-in worker
     * @param email the worker's email for context passing
     */
    private void refreshAssignmentList(User user, String email) {
        List<Assignment> assignmentList = appFacade.workerGetOngoingAssignments(user);

        if (reportContainer.getChildCount() > 1) {
            reportContainer.removeViews(1, reportContainer.getChildCount() - 1);
        }

        if (assignmentList == null || assignmentList.isEmpty()) {
            noCurReportText.setVisibility(View.VISIBLE);
        } else {
            noCurReportText.setVisibility(View.GONE);

            LayoutInflater inflater = LayoutInflater.from(this);


            for (Assignment assignment: assignmentList) {
                View cardView = inflater.inflate(R.layout.worker_assignment_card, reportContainer, false);

                MaintenanceReport report = assignment.getReport();

                TextView reportIdView = cardView.findViewById(R.id.assignment_id_wk);
                TextView toiView = cardView.findViewById(R.id.toi_wk);


                int reportID = report.getReportId();
                String issueType = report.getIssueType().toString();
                String description = report.getDescription();
                double latitude = report.getLatitude();
                double longitude = report.getLongitude();
                String submitTime = report.getSubmitTime().toString();

                String instruction = assignment.getInstruction();
                int assignmentID = assignment.getAssignmentId();
                int coordinatorID = assignment.getCoordinatorId();
                String assignedAT = assignment.getAssignedAt().toString();

                reportIdView.setText("Assignment ID: #" + assignmentID);
                toiView.setText("Type of issue: "+ issueType);

                Button detailBtn = cardView.findViewById(R.id.btn_worker_detail);
                Button markAsDoneBtn = cardView.findViewById(R.id.btn_markAsDone);
                Button instructionBtn = cardView.findViewById(R.id.btn_instruction);

                detailBtn.setOnClickListener(v -> {
                    Intent intent = new Intent(this, DetailOfWorker.class);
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

                instructionBtn.setOnClickListener(v->{
                    Intent intent = new Intent(this, InstructionOfWorker.class);
                    intent.putExtra("coordinatorID",coordinatorID);
                    intent.putExtra("instruction",instruction);
                    intent.putExtra("assignedAT",assignedAT);
                    intent.putExtra("email",email);
                    intent.putExtra("id",userID);
                    startActivity(intent);
                });

                markAsDoneBtn.setOnClickListener(v -> {
                    new AlertDialog.Builder(this)
                            .setTitle("Confirmation")
                            .setMessage("Are you sure you want to mark this task as done?")
                            .setPositiveButton("Yes", (dialog, which) -> {
                                try {
                                    if(assignment.getAssignmentStatusByWorkerId(user.getUserId()) == AssignmentStatus.IN_PROGRESS){
                                        appFacade.workerMarkAssignmentAsDone(user, assignment);
                                        assignmentList.remove(assignment);
                                        reportContainer.removeView(cardView);
                                        Toast.makeText(this, "Assignment marked as done", Toast.LENGTH_SHORT).show();
                                    }else {
                                        Toast.makeText(this, "You cannot mark an assignment that is already marked as done", Toast.LENGTH_SHORT).show();
                                    }

                                    if(assignmentList.isEmpty()) noCurReportText.setVisibility(View.VISIBLE);

                                } catch (Exception e) {
                                    Toast.makeText(this, "Failed to mark as done: " + e.getMessage(), Toast.LENGTH_LONG).show();
                                    e.printStackTrace();
                                }
                            })
                            .setNegativeButton("Cancel", null) // Dismisses the dialog
                            .show();
                });

                reportContainer.addView(cardView);
            }
        }
    }

    //@LBL
    @Override
    protected void onResume() {
        super.onResume();
        refreshHandler.postDelayed(refreshRunnable, REFRESH_INTERVAL_MS);
        //stream.start();
    }

    //@LBL
    @Override
    protected void onPause() {
        super.onPause();
        refreshHandler.removeCallbacks(refreshRunnable);
        //stream.stop();
    }
}
