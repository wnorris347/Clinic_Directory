package com.example.layoutexperiments;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.view.View;


public class MainActivity extends AppCompatActivity{

    Button done;
    EditText item;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        done = findViewById(R.id.doneButton);




        done.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                CharSequence text = "Hello";
                //would like to be able to pull user value with this : item.getText().toString()
                int duration = Toast.LENGTH_SHORT;

                Toast toast = Toast.makeText(getApplicationContext(), text, duration);

                toast.show();
            }
        });

        }

    }