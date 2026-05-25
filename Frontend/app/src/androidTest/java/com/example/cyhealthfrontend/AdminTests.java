package com.example.cyhealthfrontend;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasExtra;
import static androidx.test.espresso.intent.matcher.IntentMatchers.toPackage;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withChild;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.CoreMatchers.anything;
import static org.hamcrest.CoreMatchers.instanceOf;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.startsWith;
import static org.hamcrest.JMock1Matchers.equalTo;
import static org.hamcrest.Matchers.hasEntry;
import static org.hamcrest.Matchers.hasToString;

import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.intent.Intents;
import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;

import com.example.cyhealthfrontend.admin.AdminHomeActivity;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
import com.example.cyhealthfrontend.masterSchedule.AddShiftActivity;
import com.example.cyhealthfrontend.masterSchedule.MasterScheduleActivity;
import com.example.cyhealthfrontend.masterSchedule.PersonalScheduleActivity;
import com.example.cyhealthfrontend.staffSearch.StaffAddActivity;
import com.example.cyhealthfrontend.staffSearch.StaffProfileActivity;
import com.example.cyhealthfrontend.staffSearch.StaffSearchActivity;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4ClassRunner.class)
@LargeTest
public class AdminTests {

    private static int DELAY = 500;
    private ActivityScenario<AdminHomeActivity> scenario;


    /**
     * Set up an Intents initialization:
     */
    @Before
    public void setup() {
        Intents.init();
    }


    /**
     * Test if an Admin user will be directed to the Admin Home Page.
     */
    @Test
    public void loginTest() {
        // launch login:
        ActivityScenario<LoginActivity> loginScenario = ActivityScenario.launch(LoginActivity.class);

        // enter credentials:
        onView(withId(R.id.inputUsername)).perform(typeText("testUser"));
        onView(withId(R.id.inputPassword)).perform(typeText("testPassword"));
        onView(withId(R.id.btnLogin)).perform(click());

        try {
            Thread.sleep(DELAY);
        }   catch (InterruptedException e)  {}

        // check if directed to the correct home page:
        intended(hasComponent(AdminHomeActivity.class.getName()));
    }


    /**
     * Test if an Admin user can be directed to the Master Schedule:
     */
    @Test
    public void masterScheduleTest()    {
        // launch home page:
        scenario = ActivityScenario.launch(AdminHomeActivity.class);
        onView(withId(R.id.masterSchedule)).perform(click());

        try {
            Thread.sleep(DELAY);
        } catch (InterruptedException e)    {}

        // check if directed to the Master Schedule Page:
        intended(hasComponent(MasterScheduleActivity.class.getName()));
    }


    /**
     * Test if an Admin can be directed to the Add Shift Activity page.
     */
    @Test
    public void addShiftTest()  {
        // launch master schedule:
        ActivityScenario<MasterScheduleActivity> scheduleScenario = ActivityScenario.launch(MasterScheduleActivity.class);
        onView(withId(R.id.add_shift)).perform(click());

        try {
            Thread.sleep(DELAY);
        }   catch (InterruptedException e)  {}

        // check if directed to the Add Shift Activity:
        intended(hasComponent(AddShiftActivity.class.getName()));
    }


    /**
     * Test if an Admin can be directed to the Staff Directory Activity.
     */
    @Test
    public void staffDirectoryTest()    {
        // launch home page:
        scenario = ActivityScenario.launch(AdminHomeActivity.class);
        onView(withId(R.id.staffDirectory)).perform(click());

        try {
            Thread.sleep(DELAY);
        }   catch (InterruptedException e)  {}

        // check if directed to the Staff Directory Page:
        intended(hasComponent(StaffSearchActivity.class.getName()));
    }


    /**
     * Test if Admin can be directed to Personal Schedule.
     */
//    @Test
//    public void personalScheduleTest()  {
//        // take to personal schedule:
//        scenario = ActivityScenario.launch(AdminHomeActivity.class);
//        onView(withId(R.id.personalCalendar)).perform(click());
//
//        try {
//            Thread.sleep(DELAY);
//        }   catch (InterruptedException e)  {}
//
//        // check if at personal schedule:
//        intended(hasComponent(PersonalScheduleActivity.class.getName()));
//    }


    /**
     * Test if user is redirected to the Admin Home Page.
     */
    @Test
    public void goBackTest()    {
        ActivityScenario<MasterScheduleActivity> scheduleScenario = ActivityScenario.launch(MasterScheduleActivity.class);
        onView(withId(R.id.return_home)).perform(click());

        try {
            Thread.sleep(DELAY);
        }   catch (InterruptedException e)  {}

        intended(hasComponent(AdminHomeActivity.class.getName()));
    }


    /**
     * Test if there is clickable data in the Staff Directory.
     */
    @Test
    public void dataTest()  {
        // launch staff directory:
        ActivityScenario<StaffSearchActivity> directoryScenario = ActivityScenario.launch(StaffSearchActivity.class);
        onData(anything()).inAdapterView(withId(R.id.staff_list)).atPosition(0).perform(click());

        try {
            Thread.sleep(DELAY);
        }   catch (InterruptedException e)  {}

        // check if directed to a staff's profile:
        intended(hasComponent(StaffProfileActivity.class.getName()));
    }
    

    /**
     * Release Intents.
     */
    @After
    public void teardown()  {
        Intents.release();
    }
}
