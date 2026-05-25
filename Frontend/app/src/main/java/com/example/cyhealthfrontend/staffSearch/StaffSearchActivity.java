package com.example.cyhealthfrontend.staffSearch;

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
import com.example.cyhealthfrontend.admin.AdminHomeActivity;
import com.example.cyhealthfrontend.loginActivity.LoginActivity;
import com.example.cyhealthfrontend.patientSearch.PatientProfileActivity;
import com.example.cyhealthfrontend.patientSearch.PatientSearchAdapter;
import com.example.cyhealthfrontend.users.UserInfo;
import com.example.cyhealthfrontend.utils.Const;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * @author Em Bradley-DeHaan
 */

/**
 * This is the Staff Directory page. From here, an Admin can either add a new Worker and set their
 * permissions or check out the personal and contact information of a worker user.
 */
public class StaffSearchActivity extends AppCompatActivity implements View.OnClickListener {
    /**
     * User ID.
     */
    private int id, userInfoID;
    /**
     * URL to communicate with the Server.
     */
    private String url = Const.URL_GET_USERS;
    /**
     * Volley RequestQueue.
     */
    private RequestQueue rq;
    /**
     * Search bar at the top of this View.
     */
    private SearchView staffSearch;
    /**
     * ListView containing all staff members.
     */
    private ListView staffList;
    /**
     * ArrayList containing all staff members.
     */
    private ArrayList<UserInfo> staff = new ArrayList<>();
    /**
     * String representation of the User's type.
     */
    private String userType;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_staff_search);

        // retrieve user id:
        Intent intent = getIntent();
        id = intent.getIntExtra("id", 0);
        userInfoID = intent.getIntExtra("userInfoID", 25);
        userType = intent.getStringExtra("userType");

        // initialize list:
        staffList = findViewById(R.id.staff_list);
        rq = Volley.newRequestQueue(this);
        getData();
        setListView();
        setListClicker();

        // initialize search:
        staffSearch = findViewById(R.id.search);
        setSearch();

        // initialize buttons:
        findViewById(R.id.logout).setOnClickListener(this);
        findViewById(R.id.return_home).setOnClickListener(this);
        findViewById(R.id.add_staff).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        // logout:
        if (v.getId() == R.id.logout)
            startActivity(new Intent(this, LoginActivity.class));
        // return to home page:
        else if (v.getId() == R.id.return_home) {
            Intent intent = new Intent(this, AdminHomeActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
        // create new worker:
        else if (v.getId() == R.id.add_staff) {
            Intent intent = new Intent(this, StaffAddActivity.class);
            intent.putExtra("id", id);
            intent.putExtra("userInfoID", userInfoID);
            intent.putExtra("userType", userType);
            startActivity(intent);
        }
    }

    private void getData() {
        // collect all shifts and display them
        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray response) {
                try {
                    for (int i = 0; i < response.length(); ++i) {
                        JSONObject obj = response.getJSONObject(i);
                        // only collect doctors and receptionists:
                        if (!obj.getString("userInfo").equals("null")) {
                            Log.i("Message", obj.toString());
                            JSONObject info = obj.getJSONObject("userInfo");
                            if (info.getString("userType").equals("DOCTOR")
                                    || info.getString("userType").equals("RECEPTIONIST")) {
                                int user_id = info.getInt("id");
                                String firstName = info.getString("firstName");
                                String lastName = info.getString("lastName");
                                String phoneNum = info.getString("phoneNumber");
                                String email = info.getString("email");
                                String ssn = info.getString("ssn");
//                                String address = info.getString("address");
//                                JSONObject date = info.getJSONObject("birthDate");
//                                LocalDate dob = LocalDate.of(date.getInt("year"), date.getInt("month"), date.getInt("day"));
                                staff.add(new UserInfo(user_id, firstName, lastName, phoneNum, email, ssn));
                                setListView();
                            }
                        }
                    }
                } catch (JSONException e) {
                    Log.e("JSON Error", e.getMessage());
                    e.printStackTrace();
                }
            }
        }, new Response.ErrorListener() {

            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("Volley Error", error.getMessage());
            }
        });

        rq.add(request);
    }

    private void setListView() {
        StaffSearchAdapter adapter = new StaffSearchAdapter(this, 0, staff);
        staffList.setAdapter(adapter);
    }

    private void setSearch() {
        staffSearch.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                ArrayList<UserInfo> filteredStaff = new ArrayList<>();
                for (UserInfo u : staff) {
                    if ((u.getFirstName() + " " + u.getLastName()).toLowerCase().contains(newText.toLowerCase())) {
                        filteredStaff.add(u);
                    }
                }

                StaffSearchAdapter adapter = new StaffSearchAdapter(getApplicationContext(), 0, filteredStaff);
                staffList.setAdapter(adapter);
                return false;
            }
        });
    }

    private void setListClicker() {
        staffList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long ID) {
                UserInfo u = (UserInfo) staffList.getItemAtPosition(position);
                Intent intent = new Intent(getApplicationContext(), StaffProfileActivity.class);
                intent.putExtra("id", id);
                intent.putExtra("user id", u.getId());
                startActivity(intent);
            }
        });
    }
}