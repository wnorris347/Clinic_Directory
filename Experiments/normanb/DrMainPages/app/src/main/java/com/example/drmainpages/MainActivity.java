package com.example.drmainpages;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    String[] item = {"Calendar", "Patient Search"};

    AutoCompleteTextView autoCompleteTextView;
    ArrayAdapter<String>adapterItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        autoCompleteTextView = findViewById(R.id.auto_complete_txt);
        adapterItems = new ArrayAdapter<String>(this, R.layout.list_items, item);

        autoCompleteTextView.setAdapter(adapterItems);

        autoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener(){
            

            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String currItem = adapterView.getItemAtPosition(i).toString();
                Toast.makeText(MainActivity.this,"Item: "+ currItem, Toast.LENGTH_SHORT).show();
            }


        });

    }
}