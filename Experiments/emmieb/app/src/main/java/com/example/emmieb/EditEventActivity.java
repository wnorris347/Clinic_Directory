package com.example.emmieb;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Calendar;

/**
 *
 * @author emmieb
 *
 * Screen for the user to input an event into their Calendar
 *
 */
public class EditEventActivity extends AppCompatActivity implements View.OnClickListener, AdapterView.OnItemSelectedListener {

    /**
     * Button to be used:
     */
    private Button submit_button;

    /**
     * Data for created event:
     */
    private EditText event_name;
    private EditText date, time;
    private LocalTime lTime;
    private LocalDate lDate;
    private Spinner spinner;

    /**
     * Name of user to be communicated with the database
     */
    private String fname;
    private String lname;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_event);

        // set up buttons/dropdowns:
        submit_button = (Button) findViewById(R.id.submit_button);
        submit_button.setOnClickListener(this);

        spinner = (Spinner) findViewById(R.id.time_spinner);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.am_or_pm, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setOnItemSelectedListener(this);

        Intent intent = getIntent();
        fname = intent.getStringExtra("first name");
        lname = intent.getStringExtra("last name");

        // event name, time, and date to be received:
        event_name = (EditText) findViewById(R.id.new_event);
        date = (EditText) findViewById(R.id.new_event_date);
        time = (EditText) findViewById(R.id.new_event_time);
    }

    @Override
    public void onClick(View view) {
        Intent intent = new Intent(this, CalendarActivity.class);
        CharSequence str = "";

        // event must have all the required information:
        if(!TextUtils.isEmpty(event_name.getText()) && !TextUtils.isEmpty(date.getText()) && !TextUtils.isEmpty(time.getText()))   {
            intent.putExtra("event name", event_name.getText().toString());
            String arr[] = time.getText().toString().split(":", 2);

            // inputted time into local time:
            int hr = Integer.parseInt(arr[0]);
            int min = Integer.parseInt(arr[1]);
            // user selected PM:
            if (spinner.getSelectedItem().toString().equals("PM"))
                hr += 12;
            lTime = LocalTime.of(hr, min);

            //inputted date into local date:
            String arr1[] = date.getText().toString().split("/", 3);
            int month = Integer.parseInt(arr1[0]);
            int day = Integer.parseInt(arr1[1]);
            int year = Integer.parseInt(arr1[2]);
            CalendarUtils.selectedDate = LocalDate.of(year, month, day);

            Event newEvent = new Event(event_name.getText().toString(), CalendarUtils.selectedDate, lTime);
            Event.eventsList.add(newEvent);

            str = "Adding event...";
        }
        else {
            // Toast message stating that no information was sent:
            str = "No event added";
        }

        Toast t = Toast.makeText(this, str, Toast.LENGTH_SHORT);
        t.show();
        startActivity(intent);
    }

    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
        // do nothing
    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {
        // do nothing
    }
}