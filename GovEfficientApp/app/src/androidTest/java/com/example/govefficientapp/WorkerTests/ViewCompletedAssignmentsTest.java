package com.example.govefficientapp.WorkerTests;

import android.content.Intent;
import android.content.Context;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.govefficientapp.Facade.AppFacade;
import com.example.govefficientapp.Model.AssignmentDAO.Assignment;
import com.example.govefficientapp.Model.MaintenanceReportDAO.IssueType;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.Model.UserDAO.UserRole;
import com.example.govefficientapp.R;
import com.example.govefficientapp.View.Worker.ViewCompletedAssignments;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;

@RunWith(AndroidJUnit4.class)
public class ViewCompletedAssignmentsTest {

    private User testWorker;
    private AppFacade facade;

    /**
     * Sets up a test environment before each test:
     * - Creates a test user
     * - Submits and completes an assignment
     * - Launches the ViewCompletedAssignments activity
     */
    @Before
    public void setUp() {
        Context context = ApplicationProvider.getApplicationContext();
        facade = AppFacade.getInstance(context);

        // Create a mock worker user
        testWorker = new User(999, "Test Worker", "worker@example.com", UserRole.WORKER, "0412000000", "password");
        facade.setCurrentLoginUser(testWorker);

        // Submit a new report as the test worker
        int reportId = facade.citizenSubmitReport(
                testWorker,
                IssueType.WATER_ISSUE,
                "Pipe fixed near wall",
                -35.0,
                149.0
        );
        MaintenanceReport report = facade.gerReportById(reportId);

        // Approve the report
        facade.coordinatorApproveReport(report);

        // Assign work to the test worker
        facade.coordinatorAssignWorkToWorks(1000, report.getReportId(), List.of(testWorker), "Fix the pipe");

        // Mark the assignment as done
        List<Assignment> assignments = facade.workerGetOngoingAssignments(testWorker);
        if (!assignments.isEmpty()) {
            facade.workerMarkAssignmentAsDone(testWorker, assignments.get(0));
        }

        // Launch the ViewCompletedAssignments activity with intent
        Intent intent = new Intent(context, ViewCompletedAssignments.class);
        intent.putExtra("email", testWorker.getEmail());
        intent.putExtra("id", testWorker.getUserId());
        ActivityScenario.launch(intent);
    }

    /**
     * Tests that the return button is visible in the completed assignments screen.
     */
    @Test
    public void testReturnButtonIsVisible() {
        onView(withId(R.id.worker_back_button_vca)).check(matches(isDisplayed()));
    }
}
// @ Howard Zhang
