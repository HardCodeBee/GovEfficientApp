package com.example.govefficientapp.CitizenTests;

import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.govefficientapp.R;
import com.example.govefficientapp.View.Citizen.Detail;

import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;

/**
 * Instrumented test for the Citizen Detail activity.
 * Ensures that data passed via Intent is displayed correctly in the UI.
 */
@RunWith(AndroidJUnit4.class)
public class DetailTest {

    @Test
    public void testDetailDisplaysIntentExtrasCorrectly() {
        // Create an intent and attach mock data simulating a report detail
        Intent intent = new Intent(ApplicationProvider.getApplicationContext(), Detail.class);
        intent.putExtra("email", "test@example.com");
        intent.putExtra("issueType", "ROAD_DAMAGE");
        intent.putExtra("description", "Test road issue");
        intent.putExtra("latitude", -35.123456);
        intent.putExtra("longitude", 149.123456);
        intent.putExtra("submitTime", "2025-05-10T12:00:00");

        // Launch the Detail activity with the prepared intent
        ActivityScenario.launch(intent);

        // Assert that each TextView correctly displays the corresponding value from the intent
        onView(withId(R.id.tv_issueType_content)).check(matches(withText("ROAD_DAMAGE")));
        onView(withId(R.id.tv_description_content)).check(matches(withText("Test road issue")));
        onView(withId(R.id.tv_latitude_content)).check(matches(withText("-35.123456")));
        onView(withId(R.id.tv_longitude_content)).check(matches(withText("149.123456")));
        onView(withId(R.id.tv_submitTime_content)).check(matches(withText("2025-05-10T12:00:00")));
    }
}
// @ Howard Zhang
