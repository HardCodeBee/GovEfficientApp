package com.example.govefficientapp.View.Worker;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.govefficientapp.Facade.AppFacade;
import com.example.govefficientapp.Model.AssignmentDAO.Assignment;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

/**
 * Activity for workers to view a list of their completed assignments.
 * Each completed assignment displays report information and allows access to its details and instructions.
 * @author Howard Zhang
 */
public class ViewCompletedAssignments extends AppCompatActivity {

    /** Logged-in user's email, passed via intent */
    private String email;

    /** Application facade for accessing business logic */
    private AppFacade appFacade;

    /** Text view displayed when there are no completed assignments */
    private TextView noCurCompletedAssignments;

    /** Button to return to the main WorkerActivity */
    private FloatingActionButton btnReturn;


    /** Currently logged-in user */
    private User user;

    /** Container for displaying completed assignment cards */
    private LinearLayout assignmentContainer;


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_worker_vca);// Load layout for completed assignments page


        // Bind views
        btnReturn = findViewById(R.id.worker_back_button_vca);
        assignmentContainer = findViewById(R.id.assignment_container_worker_vca);
        noCurCompletedAssignments = findViewById(R.id.tv_no_completed_report_wk_vca);

        // Get backend logic instance
        appFacade = AppFacade.getInstance(getApplicationContext());

        // Get worker email from previous activity
        email = getIntent().getStringExtra("email");

        // Get user object based on email
        user = appFacade.getCurrentLoginUser();


        // Set return button behavior
        btnReturn.setOnClickListener(v -> {
            Intent intent = new Intent(this, WorkerActivity.class);
            intent.putExtra("email",email);
            finish();
        });

        // Populate completed assignment list
        refreshAssignmentList(user,email);


    }


    /**
     * Loads and displays all assignments marked as completed for the worker.
     *
     * @param user  the logged-in user
     * @param email email of the user, passed for navigation context
     */
    private void refreshAssignmentList(User user, String email) {
        List<Assignment> assignmentList = appFacade.workerGetFinishedAssignments(user);

        if (assignmentContainer.getChildCount() > 1) {
            assignmentContainer.removeViews(1, assignmentContainer.getChildCount() - 1);
        }

        if (assignmentList == null || assignmentList.isEmpty()) {
            noCurCompletedAssignments.setVisibility(View.VISIBLE);
        } else {
            noCurCompletedAssignments.setVisibility(View.GONE);

            LayoutInflater inflater = LayoutInflater.from(this);


            for (Assignment assignment : assignmentList) {
                View cardView = inflater.inflate(R.layout.worker_assignment_card_done, assignmentContainer, false);

                MaintenanceReport report = assignment.getReport();

                TextView reportIdView = cardView.findViewById(R.id.assignment_id_wk_done);
                TextView toiView = cardView.findViewById(R.id.toi_wk_done);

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

                Button detailBtn = cardView.findViewById(R.id.btn_worker_detail_done);
                Button instructionBtn = cardView.findViewById(R.id.btn_instruction_done);

                detailBtn.setOnClickListener(v -> {
                    Intent intent = new Intent(this, DetailOfWorker.class);
                    intent.putExtra("reportID", reportID);
                    intent.putExtra("email", email);
                    intent.putExtra("issueType", issueType);
                    intent.putExtra("description", description);
                    intent.putExtra("latitude", latitude);
                    intent.putExtra("longitude", longitude);
                    intent.putExtra("submitTime", submitTime);

                    startActivity(intent);
                });

                instructionBtn.setOnClickListener(v -> {
                    Intent intent = new Intent(this, InstructionOfWorker.class);
                    intent.putExtra("coordinatorID", coordinatorID);
                    intent.putExtra("instruction", instruction);
                    intent.putExtra("assignedAT", assignedAT);
                    intent.putExtra("email", email);

                    startActivity(intent);
                });

                assignmentContainer.addView(cardView);
            }
        }
    }
}
