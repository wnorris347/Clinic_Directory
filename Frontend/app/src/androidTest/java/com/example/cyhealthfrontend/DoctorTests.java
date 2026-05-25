package com.example.cyhealthfrontend;

import com.example.cyhealthfrontend.drViews.DrMainPage;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;


import androidx.lifecycle.Lifecycle;
import androidx.test.espresso.intent.Intents;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;
import androidx.test.rule.ActivityTestRule;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withEffectiveVisibility;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.core.StringEndsWith.endsWith;


import androidx.test.core.app.ActivityScenario;
import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.hamcrest.CoreMatchers.is;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * Test for the Receptionist Class. Will check if each button goes to the appropriate
 * Views and pull up the correct data.
 *
 */
@RunWith(AndroidJUnit4ClassRunner.class)
@LargeTest
public class DoctorTests {

    private int id = 2;
    private ActivityScenario<DrMainPage> scenario;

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
        onView(withId(R.id.inputUsername)).perform(typeText("DocGrey"));
        onView(withId(R.id.inputPassword)).perform(typeText("secret"));
        onView(withId(R.id.btnLogin)).perform(click());

        try {
            Thread.sleep(DELAY_MS);
        }   catch (InterruptedException e)  {}
        onView(withId(R.id.patientSearch)).check(matches(withEffectiveVisibility(ViewMatchers.Visibility.VISIBLE)));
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

//    @Test
//    public void

    /**
     * More testing options:
     * Check patient display info, all filled out and page go to accurately
     */
    /**
     * Test View paths
     */
    @Test
    public void viewPatient() {
        loginTest();
        onView(withId(R.id.patientSearch)).perform(click());
        try {
            Thread.sleep(DELAY_MS);
        }   catch (InterruptedException e)  {}
        //Check landed on userSearch page
        onView(withId(R.id.search)).check(matches(withEffectiveVisibility(ViewMatchers.Visibility.VISIBLE)));

    }

    /**
     * Release Intents.
     */
    @After
    public void teardown()  {
        Intents.release();
    }
}
