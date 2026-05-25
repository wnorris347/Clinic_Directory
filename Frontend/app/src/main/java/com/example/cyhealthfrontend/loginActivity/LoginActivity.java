package com.example.cyhealthfrontend.loginActivity;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;

import android.content.Intent;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.cyhealthfrontend.admin.AdminHomeActivity;
import com.example.cyhealthfrontend.drViews.DrMainPage;
import com.example.cyhealthfrontend.patient.PatientHomePageActivity;
import com.example.cyhealthfrontend.receptionist.ReceptionistHomeActivity;
import com.example.cyhealthfrontend.users.User;

import java.lang.String;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;


import com.example.cyhealthfrontend.R;

/**
 * @author normanb
 */
/**
 * An activity for users to login through
 */
public class LoginActivity extends AppCompatActivity implements OnClickListener {
    /**
     * A new user object, all values are null and assigned later through a GET request
     */
    public User myUser = new User(null, null, null);

    /**
     * Buttons for login and registration functions
     */
    private Button bLogin, bRegister;
    /**
     * Input text fields for a user's username and password
     */
    private EditText i_username, i_password;
    /**
     * The URL for a GET request for our users
     */
    private String userRequestURL = "http://coms-309-068.class.las.iastate.edu:8080/users";
    //"https://db57bec8-d770-40bd-a7d1-07416fa1fb4b.mock.pstmn.io/users";
    //"http://coms-309-068.class.las.iastate.edu:8080/users";
    //"https://db57bec8-d770-40bd-a7d1-07416fa1fb4b.mock.pstmn.io/Object/";https://db57bec8-d770-40bd-a7d1-07416fa1fb4b.mock.pstmn.io/users
    //"http://coms-309-068.class.las.iastate.edu:8080/users";
    //URL_GET_USERS;
    /**
     * The volley request queue
     */
    private RequestQueue rq;
    /**
     * boolean values to set and check for login validity
     */
    int validUser, validPassword = 0;
    /**
     * Text boxes below the login input for test use
     * TODO: remove these
     */
    private TextView i_user, i_email;
    /**
     * Temporary strings to hold information retrieved from the server for each user
     */
    private String t_user, t_password, t_userType;

    /**
     * Object to hold returned info from GET request
     */
    private JSONObject t_userInfo;
    CharSequence invalidUser = "Username not recognized. Please register!";
    CharSequence invalidPassword = "Incorrect Password. Please try again!";
    CharSequence logonSuccess = "Successful Login. Welcome!";
    private String userType;
    private int t_userInfoID;
    //Testing variables
    private String s_message, s_success;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        i_username = (EditText) findViewById(R.id.inputUsername);
        i_password = (EditText) findViewById(R.id.inputPassword);
        bLogin = (Button) findViewById(R.id.btnLogin);
//        bRegister = (Button) findViewById(R.id.btnRegister);

        i_user = (TextView) findViewById(R.id.tuser);
        i_email = (TextView) findViewById(R.id.temail);

        bLogin.setOnClickListener(this);
//        bRegister.setOnClickListener(this);
    }

    @Override
    public void onClick(View v){
        String s_username = i_username.getText().toString();
        String s_password = i_password.getText().toString();

        if(v.getId()== R.id.btnLogin) {
            //validates input username and password, also sends user to correct landing page
            userType = checkLoginInfo(s_username, s_password);
        } else if(v.getId() == R.id.btnRegister){
            registerUser(s_username, s_password);
        }
    }

    private void registerUser(String username, String password) {
        rq = Volley.newRequestQueue(this);
        HashMap<String, String> params = new HashMap<String, String>();

        params.put("username", username);
        params.put("password", password);
//                return params;

        JsonObjectRequest jsonObjectReq = new JsonObjectRequest(Request.Method.POST, userRequestURL, new JSONObject(params),
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Toast.makeText(getApplicationContext(), "User Added to API. Please Login", Toast.LENGTH_SHORT).show();

                    }
                },
                new Response.ErrorListener(){
                    @Override public void onErrorResponse(VolleyError error){
                        Log.e("Volley Error", error.toString());
                        Toast.makeText(getApplicationContext(), "User Add Failed", Toast.LENGTH_SHORT).show();
                    }
                });
        rq.add(jsonObjectReq);

    }


    /**
     *
     * @param user User input value for username
     * @param pass User input value for password
     * @return returns the userType from a successfully logged in user
     */
    private String checkLoginInfo(String user, String pass) {
        myUser.setPassword(pass);
        myUser.setUsername(user);

        rq = Volley.newRequestQueue(this.getApplicationContext());

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(userRequestURL, new Response.Listener<JSONArray>() {

            @Override
            public void onResponse(JSONArray response) {
                try {
                    for (int i = 0; i < response.length(); ++i) {
                        JSONObject responseObj = response.getJSONObject(i);
                        t_user = responseObj.getString("username");
                        t_password = responseObj.getString("password");


                        if(user.equals(t_user)){
                            validUser = 1;
                            i_user.setText("good user");
                            //if correct username, check password
                            if(pass.equals(t_password)){
                                validPassword = 1;
                                Toast.makeText(getApplicationContext(), logonSuccess, Toast.LENGTH_SHORT).show();
                                if(responseObj.getString("userInfo")!= "null") {
                                    t_userInfo = responseObj.getJSONObject("userInfo");
                                    t_userType = t_userInfo.getString("userType");
                                    t_userInfoID = t_userInfo.getInt("id");
                                    i_user.setText(t_userType);
                                    myUser.setUserType(t_userType);
                                    sendToMain(myUser.getUserType(), responseObj.getInt("id"), t_userInfoID);
                                    break;
                                }

                            } else {
                                validUser = 0;
                                validPassword = 0;
                                //Toast.makeText(getApplicationContext(), invalidPassword, Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            validUser = 0;
                            //Toast.makeText(getApplicationContext(), invalidUser, Toast.LENGTH_SHORT).show();
                        }
                    }

                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error)    {
                Log.d("error", error.toString());
            }
        });
        rq.add(jsonArrayRequest);
        i_email.setText(myUser.getUserType());
        return myUser.getUserType();
    }
    public void sendToMain(String userType, int userID, int userInfoID){
        if(userType.equals("DOCTOR")){
            Intent intent = new Intent(this, DrMainPage.class);
            intent.putExtra("userType", userType);
            intent.putExtra("id", userID);
            intent.putExtra("userType", "DOCTOR");
            intent.putExtra("userInfoID", userInfoID);
            startActivity(intent);
        } else if(userType.equals("PATIENT")){
            //Send to patient main page
            Intent intent = new Intent(this, PatientHomePageActivity.class);
            intent.putExtra("userType", userType);
            intent.putExtra("id", userID);
            intent.putExtra("userType", "PATIENT");
            intent.putExtra("userInfoID", userInfoID);
            startActivity(intent);
        } else if(userType.equals("ADMIN")){
            //Send to admin main page
            Intent intent = new Intent(this, AdminHomeActivity.class);
            intent.putExtra("userType", userType);
            intent.putExtra("id", userID);
            intent.putExtra("userType", "ADMIN");
            intent.putExtra("userInfoID", userInfoID);
            startActivity(intent);
        } else if(userType.equals("RECEPTIONIST")){
            //send to receptionist main page
            Intent intent = new Intent(this, ReceptionistHomeActivity.class);
            intent.putExtra("userType", userType);
            intent.putExtra("id", userID);
            intent.putExtra("userType", "RECEPTIONIST");
            intent.putExtra("userInfoID", userInfoID);
            startActivity(intent);
        } else {
            Toast.makeText(getApplicationContext(), "Invalid User Type. Please try again", Toast.LENGTH_LONG).show();
        }
    }
}
