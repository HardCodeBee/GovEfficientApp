package com.example.govefficientapp.WorkerTests;

import android.content.Context;
import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.govefficientapp.R;
import com.example.govefficientapp.View.Worker.DetailOfWorker;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;

@RunWith(AndroidJUnit4.class)
public class DetailOfWorkerTest {

    // Example data
    private final String issueType = "WATER_ISSUE";
    private final String description = "Pipe burst near kitchen";
    private final double latitude = -35.123;
    private final double longitude = 149.456;
    private final String submitTime = "2025-05-13T14:25:00";
    private final String email = "worker@example.com";

    @Before
    public void launchActivity() {
        Context context = ApplicationProvider.getApplicationContext();
        Intent intent = new Intent(context, DetailOfWorker.class);
        intent.putExtra("issueType", issueType);
        intent.putExtra("description", description);
        intent.putExtra("latitude", latitude);
        intent.putExtra("longitude", longitude);
        intent.putExtra("submitTime", submitTime);
        intent.putExtra("email", email);

        ActivityScenario.launch(intent);
    }

    /**
     * Verifies that all TextViews display the correct values passed through the intent.
     */
    @Test
    public void testDetailContentIsDisplayedCorrectly() {
        onView(withId(R.id.tv_issueType_content_wk)).check(matches(withText(issueType)));
        onView(withId(R.id.tv_description_content_wk)).check(matches(withText(description)));
        onView(withId(R.id.tv_latitude_content_wk)).check(matches(withText(String.valueOf(latitude))));
        onView(withId(R.id.tv_longitude_content_wk)).check(matches(withText(String.valueOf(longitude))));
        onView(withId(R.id.tv_submitTime_content_wk)).check(matches(withText(submitTime)));
    }

    /**
     * Verifies that the return button is visible and clickable.
     * This does not assert the result of navigation to avoid NoActivityResumedException.
     */
    @Test
    public void testReturnButtonIsVisibleAndClickable() {
        onView(withId(R.id.worker_back_button_detail)).check(matches(isDisplayed()));
        onView(withId(R.id.worker_back_button_detail)).perform(click());
    }
}
// @ Howard Zhang
