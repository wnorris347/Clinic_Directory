package com.example.cyhealthfrontend.patientSearch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.R;
import com.example.cyhealthfrontend.drViews.DrMainPage;
import com.example.cyhealthfrontend.drViews.DrViewPatientBasic;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
import com.example.cyhealthfrontend.receptionist.ReceptionistHomeActivity;
import com.example.cyhealthfrontend.users.UserInfo;
import com.example.cyhealthfrontend.utils.Const;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;

/**
 * @author Em Bradley-DeHaan
 */

/**
 * Patient Search Page.
 * This page contains a directory of all patients within the hospital's database. Items in the
 * ListView will contain their profile picture and full name, which can be clicked to direct the
 * User to the Patient Profile Page.
 * This is the Patient Search Page that the Receptionist will specifically see.
 */
public class PatientSearchActivity extends AppCompatActivity implements View.OnClickListener {
    /**
     * ArrayList containing Patient UserInfo.
     */
    private ArrayList<UserInfo> patientsList = new ArrayList<>();
    /**
     * ListView displaying Patient names and profile pictures.
     */
    private ListView patients;
    /**
     * Search Bar for the user to filter out Patients.
     */
    private SearchView searchView;
    /**
     * Type of User, will determine what the user sees when selecting a Patient.
     */
    private String userType;
    /**
     * ID of the User.
     */
    private int id, userInfoID;
    /**
     * Volley Request Queue.
     */
    private RequestQueue rq;
    /**
     * URL to communicate with the Server.
     */
    private String url = Const.URL_GET_PATIENTS;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_search);

        // retrieve user id:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 1);
        patients = findViewById(R.id.patient_list);
        userInfoID = intent.getIntExtra("userInfoID", userInfoID);
        userType = intent.getStringExtra("userType");

        // set up list:
        getData();
        setListView();
        setListClicker();

        // set up search:
        searchView = findViewById(R.id.search);
        setSearchView();

        // initialize buttons:
        findViewById(R.id.logout).setOnClickListener(this);
        findViewById(R.id.return_home).setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.logout)
            startActivity(new Intent(this, LoginActivity.class));
        else if (v.getId() == R.id.return_home) {
            // check user type:
            if (userType.equals("RECEPTIONIST"))    {
                Intent intent = new Intent(this, ReceptionistHomeActivity.class);
                intent.putExtra("id", id);
                intent.putExtra("userInfoID", userInfoID);
                intent.putExtra("userType", userType);
                startActivity(intent);
            }
            else if (userType.equals("DOCTOR")) {
                Intent intent = new Intent(this, DrMainPage.class);
                intent.putExtra("id", id);
                intent.putExtra("userInfoID", userInfoID);
                intent.putExtra("userType", userType);
                startActivity(intent);
            }
        }
    }

    private void getData() {
        //send an HTTP GET request to retrieve all user info:
        rq = Volley.newRequestQueue(this);

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                for (int i = 0; i < response.length(); ++i) {
                    //get user info and store it in the userinfo array
                    try {
                        JSONObject obj = response.getJSONObject(i);
                        // only get patients:
                        if (obj.getString("userType").equals("PATIENT")) {
                            // extract user info:
                            int user_id = obj.getInt("id");
                            String firstName = obj.getString("firstName");
                            String lastName = obj.getString("lastName");
                            String email = obj.getString("email");
                            String phone_number = obj.getString("phoneNumber");
                            String ssn = obj.getString("ssn");
//                            String[] date = obj.getString("birthDate").split("/", 3);
//                            LocalDate dob = LocalDate.of(Integer.parseInt(date[2]), Integer.parseInt(date[0]), Integer.parseInt(date[1]));
//                            String address = obj.getString("address");
                            patientsList.add(new UserInfo(user_id, firstName, lastName, email, phone_number, ssn));
                            setListView();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Log.e("Error", e.getMessage());
                    }
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("Error", "Failed to retrieve data.");
            }
        });
        rq.add(request);
    }


    private void setListView() {
        PatientSearchAdapter adapter = new PatientSearchAdapter(this, 0, patientsList);
        patients.setAdapter(adapter);
    }


    private void setSearchView() {
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                ArrayList<UserInfo> filteredPatients = new ArrayList<>();
                for (UserInfo u : patientsList) {
                    if ((u.getFirstName() + " " + u.getLastName()).toLowerCase().contains(newText.toLowerCase())) {
                        filteredPatients.add(u);
                    }
                }

                PatientSearchAdapter adapter = new PatientSearchAdapter(getApplicationContext(), 0, filteredPatients);
                patients.setAdapter(adapter);
                return false;
            }
        });
    }

    private void setListClicker() {
        patients.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long ID) {
                UserInfo u = (UserInfo) patients.getItemAtPosition(position);
                if (userType.equals("DOCTOR")) {
                    Class nextPage = DrViewPatientBasic.class;
                    Intent intent = new Intent(getApplicationContext(), nextPage);
                    intent.putExtra("id", id);
                    intent.putExtra("userType", userType);
                    intent.putExtra("userInfoID", userInfoID);
                    intent.putExtra("patientID", u.getId());
                    intent.putExtra("patientName", u.getFirstName() + " " + u.getLastName());
                    startActivity(intent);
                } else if (userType.equals("RECEPTIONIST")) {
                    Class nextPage = PatientProfileActivity.class;
                    Intent intent = new Intent(getApplicationContext(), nextPage);
                    intent.putExtra("id", id);
                    intent.putExtra("userType", userType);
                    intent.putExtra("userInfoID", userInfoID);
                    intent.putExtra("patientID", u.getId());
                    startActivity(intent);
                }
            }
        });
    }

}