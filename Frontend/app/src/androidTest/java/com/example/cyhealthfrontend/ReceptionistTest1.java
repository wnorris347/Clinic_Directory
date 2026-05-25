package com.example.cyhealthfrontend;

import com.example.cyhealthfrontend.calendar.CalendarActivity;
import com.example.cyhealthfrontend.calendar.DailyViewActivity;
import com.example.cyhealthfrontend.calendar.EditEventActivity;
import com.example.cyhealthfrontend.calendar.SchedulePatientApptActivity;
import com.example.cyhealthfrontend.calendar.WeeklyViewActivity;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
import com.example.cyhealthfrontend.patientSearch.PatientProfileActivity;
import com.example.cyhealthfrontend.patientSearch.PatientSearchActivity;
import com.example.cyhealthfrontend.receptionist.ReceptionistHomeActivity;

import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.intent.Intents;
import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.*;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withParentIndex;

import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.CoreMatchers.anything;

import org.junit.After;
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
public class ReceptionistTest1 {

    private static final int DELAY_MS = 500;
    private ActivityScenario<ReceptionistHomeActivity> activityScenario;
    private String username = "BarbieGirl";
    private String password = "12345";


    /**
     * Set up the Launcher.
     */
    @Before
    public void setup() {
        Intents.init();
    }


    /**
     * Release for Intents for each Intents.init() call.
     */
    @After
    public void release()   {
        Intents.release();
    }


    /**
     * Test if a user with a Receptionist userType will be directed to the receptionist home page.
     */
    @Test
    public void loginTest() {
        // input a receptionist's username and password at the login screen:
        ActivityScenario<LoginActivity> login = ActivityScenario.launch(LoginActivity.class);
        onView(withId(R.id.inputUsername)).perform(typeText(username));
        onView(withId(R.id.inputPassword)).perform(typeText(password));

        // log in:
        onView(withId(R.id.btnLogin)).perform(click());

        // put thread to sleep to allow processing:
        try {
            Thread.sleep(DELAY_MS);
        }   catch (InterruptedException e)  {}

        // verify that the current activity is the receptionist home page:
        intended(hasComponent(ReceptionistHomeActivity.class.getName()));
    }


    /**
     * Tests if the Receptionist can be directed to the Monthly Calendar.
     */
    @Test
    public void calendarTest()    {
        activityScenario = ActivityScenario.launch(ReceptionistHomeActivity.class);
        // click the calendar button:
        onView(withId(R.id.to_calendar)).perform(click());

        intended(hasComponent(CalendarActivity.class.getName()));
    }


    /**
     * Tests if the Receptionist can be directed to the Weekly Calendar.
     */
    @Test
    public void weeklyCalendarTest()    {
        ActivityScenario<CalendarActivity> calendar = ActivityScenario.launch(CalendarActivity.class);
        // go to weekly calendar:
        onView(withId(R.id.weekView)).perform(click());

        intended(hasComponent(WeeklyViewActivity.class.getName()));
    }


    /**
     * Tests if the Receptionist can be directed to the Daily Calendar.
     */
    @Test
    public void dailyCalendarTest() {
        ActivityScenario<CalendarActivity> calendar = ActivityScenario.launch(CalendarActivity.class);
        // go to daily calendar:
        onView(withId(R.id.dailyView)).perform(click());

        intended(hasComponent(DailyViewActivity.class.getName()));
    }


    /**
     * Tests if the Receptionist can be directed to the Schedule Patient Appointment Activity.
     */
    @Test
    public void editActivityTest()  {
        activityScenario = ActivityScenario.launch(ReceptionistHomeActivity.class);
        // go to edit activity page:
        onView(withId(R.id.to_calendar)).perform(click());
        try {
            Thread.sleep(DELAY_MS);
        }   catch (InterruptedException e)  {}
        onView(withId(R.id.event_add)).perform(click());

        intended(hasComponent(SchedulePatientApptActivity.class.getName()));
    }


    /**
     * Tests if the Receptionist can be directed to the Patient Search.
     */
    @Test
    public void patientSearchTest() {
        activityScenario = ActivityScenario.launch(ReceptionistHomeActivity.class);
        // direct to the patient search:
        onView(withId(R.id.patient_search)).perform(click());

        intended(hasComponent(PatientSearchActivity.class.getName()));
    }


    /**
     * Tests if the Receptionist gets guided to the correct Patient Profile View.
     */
    @Test
    public void patientDisplayTest()    {
        ActivityScenario<PatientSearchActivity> patientScenario = ActivityScenario.launch(PatientSearchActivity.class);
        // click the first item of the list and check if it displays the correct view:
        onData(anything()).inAdapterView(withId(R.id.patient_list)).atPosition(0).perform(click());

        intended(hasComponent(PatientProfileActivity.class.getName()));
    }


    /**
     * Tests if the Receptionist can be returned to the Receptionist Home Page after going through
     * various Calendar Activities.
     */
    @Test
    public void redirectTest()  {
        ActivityScenario<ReceptionistHomeActivity> redirectScenario = ActivityScenario.launch(ReceptionistHomeActivity.class);
        // direct through the calendars:
        onView(withId(R.id.to_calendar)).perform(click());
        try {
            Thread.sleep(DELAY_MS);
        }   catch (InterruptedException e)  {}
        onView(withId(R.id.dailyView)).perform(click());
        try {
            Thread.sleep(DELAY_MS);
        }   catch (InterruptedException e)  {}
        onView(withId(R.id.return_home)).perform(click());

        intended(hasComponent(ReceptionistHomeActivity.class.getName()));
    }
}
