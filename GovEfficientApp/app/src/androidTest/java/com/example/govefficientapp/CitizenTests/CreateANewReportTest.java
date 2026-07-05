package com.example.govefficientapp.CitizenTests;

import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.govefficientapp.Facade.AppFacade;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.Model.UserDAO.UserRole;
import com.example.govefficientapp.R;
import com.example.govefficientapp.View.Citizen.CreateANewReport;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static org.hamcrest.CoreMatchers.anything;

/**
 * Instrumented tests for the CreateANewReport activity.
 * These tests validate UI visibility and form submission behavior for citizens.
 */
@RunWith(AndroidJUnit4.class)
public class CreateANewReportTest {

    @Before
    public void setUp() {
        // Set up a mock logged-in citizen user before launching the activity
        User testUser = new User(
                1,
                "Test User",
                "test@example.com",
                UserRole.CITIZEN,
                "0400000000",
                "password"
        );

        AppFacade.getInstance(ApplicationProvider.getApplicationContext())
                .setCurrentLoginUser(testUser);

        // Launch the CreateANewReport activity with intent extras
        Intent intent = new Intent(ApplicationProvider.getApplicationContext(), CreateANewReport.class);
        intent.putExtra("email", "test@example.com");
        ActivityScenario.launch(intent);
    }

    /**
     * Verifies that all key UI components are visible on screen.
     * This includes input fields for description, coordinates, and submission buttons.
     */
    @Test
    public void testUIComponentsDisplayed() {
        onView(withId(R.id.spinner_cz_rp_it)).check(matches(isDisplayed()));
        onView(withId(R.id.et_description)).check(matches(isDisplayed()));
        onView(withId(R.id.et_latitude)).check(matches(isDisplayed()));
        onView(withId(R.id.et_longitude)).check(matches(isDisplayed()));
        onView(withId(R.id.button_st)).check(matches(isDisplayed()));
        onView(withId(R.id.citizen_cp_back_button)).check(matches(isDisplayed()));
        onView(withId(R.id.button_GPS)).check(matches(isDisplayed()));
    }

    /**
     * Tests that the form does not submit when required fields are left empty.
     * It expects the form to stay on screen without crashing or navigating away.
     */
    @Test
    public void testSubmitFailsWithEmptyFields() {
        onView(withId(R.id.button_st)).perform(click());
        onView(withId(R.id.spinner_cz_rp_it)).check(matches(isDisplayed())); // fallback visibility check
    }

    /**
     * Tests a successful report submission scenario.
     * It fills in all required fields with valid input and submits the form.
     */
    @Test
    public void testSubmitSucceedsWithValidData() {
        onView(withId(R.id.et_description)).perform(typeText("Test description"), closeSoftKeyboard());
        onView(withId(R.id.et_latitude)).perform(typeText("-35.2"), closeSoftKeyboard());
        onView(withId(R.id.et_longitude)).perform(typeText("149.1"), closeSoftKeyboard());

        onView(withId(R.id.spinner_cz_rp_it)).perform(click());
        onData(anything()).atPosition(0).perform(click());

        onView(withId(R.id.button_st)).perform(click());

    }
}
// @ Howard Zhang


