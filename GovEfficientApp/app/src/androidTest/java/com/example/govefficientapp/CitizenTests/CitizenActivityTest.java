package com.example.govefficientapp.CitizenTests;

import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.govefficientapp.Facade.AppFacade;
import com.example.govefficientapp.Model.MaintenanceReportDAO.IssueType;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.MaintenanceReportDAO.ReportStatus;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.Model.UserDAO.UserRole;
import com.example.govefficientapp.R;
import com.example.govefficientapp.View.Citizen.CitizenActivity;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.time.LocalDateTime;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

/**
 * Instrumented UI tests for CitizenActivity.
 * These tests cover button behavior, activity transitions, and visibility of report elements.
 */
@RunWith(AndroidJUnit4.class)
public class CitizenActivityTest {

    /**
     * Set up a test user and inject a fake report before each test.
     * This ensures a consistent state for all UI interactions.
     */
    @Before
    public void setUp() {
        // Create a mock citizen user
        User testUser = new User(
                1,
                "Test User",
                "test@example.com",
                UserRole.CITIZEN,
                "0412345678",
                "password123"
        );

        // Set the test user as the currently logged-in user
        AppFacade.getInstance(ApplicationProvider.getApplicationContext())
                .setCurrentLoginUser(testUser);

        // Create a fake maintenance report for UI testing
        MaintenanceReport fakeReport = new MaintenanceReport(
                123,
                testUser.getUserId(),
                IssueType.ROAD_DAMAGE,
                "Test leak",
                LocalDateTime.now(),
                ReportStatus.SUBMITTED,
                -35.0,
                149.0
        );

        // Clear any existing reports and add the fake one
        AppFacade.getInstance(ApplicationProvider.getApplicationContext())
                .citizenGetAllSubmittedReport(testUser)
                .clear();

        AppFacade.getInstance(ApplicationProvider.getApplicationContext())
                .citizenGetAllSubmittedReport(testUser)
                .add(fakeReport);

        // Launch CitizenActivity with intent extras (user email and ID)
        Intent intent = new Intent(ApplicationProvider.getApplicationContext(), CitizenActivity.class);
        intent.putExtra("id", 1);
        intent.putExtra("email", "test@example.com");
        ActivityScenario.launch(intent);
    }

    /**
     * Test that clicking the "Create Report" button launches CreateANewReport activity.
     */
    @Test
    public void testCreateReportButtonNavigatesToCreateActivity() {
        onView(withId(R.id.button_create_rp)).perform(click());
        onView(withId(R.id.spinner_cz_rp_it)).check(matches(isDisplayed()));
    }

    /**
     * Test that clicking the AI assistant button opens the AIActivity.
     */
    @Test
    public void testAIAssistantButtonNavigatesToAIActivity() {
        onView(withId(R.id.citizen_ai_button)).perform(click());
        onView(withId(R.id.chatTitle)).check(matches(isDisplayed()));
    }

    /**
     * Test that the "No reports" message is shown when the citizen has no submitted reports.
     */
    @Test
    public void testNoReportTextVisibleWhenEmpty() {
        AppFacade.getInstance(ApplicationProvider.getApplicationContext())
                .citizenGetAllSubmittedReport(
                        AppFacade.getInstance(ApplicationProvider.getApplicationContext()).getCurrentLoginUser()
                ).clear();

        onView(withId(R.id.tv_no_report)).check(matches(isDisplayed()));
    }
}
// @ Howard Zhang

