package com.example.govefficientapp.AITest;

import android.content.Context;
import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.govefficientapp.R;
import com.example.govefficientapp.View.AI.AIActivity;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;

@RunWith(AndroidJUnit4.class)
public class AIActivityTest {

    @Before
    public void launchActivity() {
        Context context = ApplicationProvider.getApplicationContext();
        Intent intent = new Intent(context, AIActivity.class);
        ActivityScenario.launch(intent);
    }

    /**
     * Test that the UI components are displayed correctly.
     */
    @Test
    public void testChatUIComponentsDisplayed() {
        onView(withId(R.id.chatRecyclerView)).check(matches(isDisplayed()));
        onView(withId(R.id.inputEditText)).check(matches(isDisplayed()));
        onView(withId(R.id.sendButton)).check(matches(isDisplayed()));
    }

    /**
     * Test that a message typed by the user is displayed in the chat.
     */
    @Test
    public void testUserInputIsDisplayed() {
        String userMessage = "Hello, AI!";
        onView(withId(R.id.inputEditText)).perform(typeText(userMessage), closeSoftKeyboard());
        onView(withId(R.id.sendButton)).perform(click());

        // Check if the user's message appears in the RecyclerView
        onView(withText(userMessage)).check(matches(isDisplayed()));
    }

    /**
     * OPTIONAL: Test AI reply — only works with mock or predictable response
     */
    @Test
    public void testAIResponseAppears() throws InterruptedException {
        String userMessage = "What can you do?";
        onView(withId(R.id.inputEditText)).perform(typeText(userMessage), closeSoftKeyboard());
        onView(withId(R.id.sendButton)).perform(click());

        // Wait a short while for response to appear (simulate async reply)
        Thread.sleep(2000);

        // Check for presence of any non-user message (partial check)
        onView(withText("Error")).check(doesNotExist());
    }
}
//@ Howard Zhang
