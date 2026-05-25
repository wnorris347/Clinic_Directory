package com.example.newpatienttests;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.newpatienttests.R;

public class NextActivity extends AppCompatActivity {
    TextView lastName, firstName;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.secondscreen);

        //Set value to point to to first and last name output boxes
        lastName = findViewById(R.id.getlName);
        firstName = findViewById(R.id.getfName);
//
        //put user input name from last screen into variables lName and fName
        Intent intent = getIntent();
        String lName = intent.getStringExtra("lName");
        String fName = intent.getStringExtra("fName");
//
        //place values from last screen into
        lastName.setText(lName);
        firstName.setText(fName);



    }
}
