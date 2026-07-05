package com.example.govefficientapp.WorkerTests;

import android.content.Context;
import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.govefficientapp.R;
import com.example.govefficientapp.View.Worker.InstructionOfWorker;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;

@RunWith(AndroidJUnit4.class)
public class InstructionOfWorkerTest {

    // Test data used for populating the InstructionOfWorker activity
    private final String testInstruction = "Check water leakage";
    private final int testCoordinatorId = 123;
    private final String testAssignedAt = "2024-05-01T12:34:56";
    private final String testEmail = "worker@test.com";

    /**
     * Launches the InstructionOfWorker activity with a mock intent before each test.
     */
    @Before
    public void launchActivityWithIntent() {
        Context context = ApplicationProvider.getApplicationContext();
        Intent intent = new Intent(context, InstructionOfWorker.class);
        intent.putExtra("instruction", testInstruction);
        intent.putExtra("coordinatorID", testCoordinatorId);
        intent.putExtra("assignedAT", testAssignedAt);
        intent.putExtra("email", testEmail);

        ActivityScenario.launch(intent);
    }

    /**
     * Verifies that the instruction content, coordinator ID, and assigned timestamp
     * are correctly displayed in their respective TextViews.
     */
    @Test
    public void testInstructionContentDisplayedCorrectly() {
        onView(withId(R.id.tv_instruction_wk_content)).check(matches(withText(testInstruction)));
        onView(withId(R.id.tv_coordinator_instruction_wk_content)).check(matches(withText(String.valueOf(testCoordinatorId))));
        onView(withId(R.id.tv_assignedAT_instruction_wk_content)).check(matches(withText(testAssignedAt)));
    }

    /**
     * Verifies that the return button is visible and can be clicked.
     * This test does not check navigation result to avoid activity state issues.
     */
    @Test
    public void testReturnButtonExistsAndIsClickable() {
        onView(withId(R.id.worker_back_button_instruction)).check(matches(isDisplayed()));
        onView(withId(R.id.worker_back_button_instruction)).perform(click());
    }
}
// @ Howard Zhang

