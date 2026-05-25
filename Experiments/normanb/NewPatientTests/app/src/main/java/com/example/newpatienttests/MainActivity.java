package com.example.newpatienttests;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    Button sButton;
    EditText lName, fName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sButton = findViewById(R.id.start);
        lName = findViewById(R.id.lName);
        fName = findViewById(R.id.fName);


        sButton.setOnClickListener(this);


    }
    @Override
    public void onClick(View v)
    {
        Intent intent = new Intent(MainActivity.this, NextActivity.class);
        intent.putExtra("lName",lName.getText().toString());
        intent.putExtra("fName",fName.getText().toString());
        startActivity(intent);
    }

}