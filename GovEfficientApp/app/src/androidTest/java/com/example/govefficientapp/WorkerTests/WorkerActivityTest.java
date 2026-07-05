package com.example.govefficientapp.WorkerTests;

import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.govefficientapp.Facade.AppFacade;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.Model.UserDAO.UserRole;
import com.example.govefficientapp.R;
import com.example.govefficientapp.View.Worker.WorkerActivity;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

@RunWith(AndroidJUnit4.class)
public class WorkerActivityTest {

    /**
     * Sets up a mock worker user and launches the WorkerActivity before each test.
     */
    @Before
    public void setUp() {
        // Create a test worker user instance
        User testWorker = new User(
                42,
                "Worker One",
                "worker@example.com",
                UserRole.WORKER,
                "0400000000",
                "password123"
        );

        // Set the user in the AppFacade to simulate a logged-in session
        AppFacade.getInstance(ApplicationProvider.getApplicationContext())
                .setCurrentLoginUser(testWorker);

        // Launch the WorkerActivity with mock intent data
        Intent intent = new Intent(ApplicationProvider.getApplicationContext(), WorkerActivity.class);
        intent.putExtra("email", testWorker.getEmail());
        intent.putExtra("id", testWorker.getUserId());
        ActivityScenario.launch(intent);
    }

    /**
     * Verifies that the key UI components are displayed when the activity loads.
     */
    @Test
    public void testUIElementsAreDisplayed() {
        onView(withId(R.id.report_container_worker)).check(matches(isDisplayed()));
        onView(withId(R.id.tv_no_report_wk)).check(matches(isDisplayed()));
        onView(withId(R.id.button_vca)).check(matches(isDisplayed()));
        onView(withId(R.id.worker_ai_button)).check(matches(isDisplayed()));
    }

    /**
     * Tests that clicking the AI button opens the AI assistant activity.
     */
    @Test
    public void testAIButtonLaunchesAIActivity() {
        onView(withId(R.id.worker_ai_button)).perform(click());
        onView(withId(R.id.chatTitle)).check(matches(isDisplayed()));
    }

    /**
     * Tests that clicking the "View Completed Assignments" button navigates to the correct screen.
     */
    @Test
    public void testViewCompletedAssignmentsButtonNavigatesCorrectly() {
        onView(withId(R.id.button_vca)).perform(click());
        onView(withId(R.id.scroll_worker_vca)).check(matches(isDisplayed()));
    }
}
// @ Howard Zhang

