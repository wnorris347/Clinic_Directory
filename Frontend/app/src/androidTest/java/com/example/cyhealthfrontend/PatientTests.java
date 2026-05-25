package com.example.cyhealthfrontend;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withEffectiveVisibility;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.intent.Intents;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;

import com.example.cyhealthfrontend.loginActivity.LoginActivity;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4ClassRunner.class)
@LargeTest
public class PatientTests {
    private static final int DELAY_MS = 500;
    /**
     * Set up the Launcher
     */
    /**
     * Set up an Intents initialization:
     */
    @Before
    public void setup() {
        Intents.init();
    }


    /**
     * Test if a Doctor will be directed to the Doctor Home Page.
     */
    @Test
    public void loginTest() {
        // launch login:
        ActivityScenario<LoginActivity> loginScenario = ActivityScenario.launch(LoginActivity.class);

        // enter credentials:
        onView(withId(R.id.inputUsername)).perform(typeText("manmcmann"));
        onView(withId(R.id.inputPassword)).perform(typeText("blahblahblah"));
        onView(withId(R.id.btnLogin)).perform(click());

        try {
            Thread.sleep(DELAY_MS);
        }   catch (InterruptedException e)  {}
        onView(withId(R.id.notifications)).check(matches(withEffectiveVisibility(ViewMatchers.Visibility.VISIBLE)));
    }

    @Test
    public void logoutTest() {
        // launch login:
        loginTest();
        try {
            Thread.sleep(DELAY_MS);
        }   catch (InterruptedException e)  {}
        onView(withId(R.id.logout)).perform(click());
        try {
            Thread.sleep(DELAY_MS);
        }   catch (InterruptedException e)  {}

        onView(withId(R.id.inputUsername)).check(matches(withEffectiveVisibility(ViewMatchers.Visibility.VISIBLE)));


    }
    /**
     * Release Intents.
     */
    @After
    public void teardown()  {
        Intents.release();
    }
}

