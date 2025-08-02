package com.example.arplacementapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private Spinner drillSpinner;
    private Button startArBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drillSpinner = findViewById(R.id.drill_spinner);
        startArBtn = findViewById(R.id.start_ar_btn);

        String[] drills = {"Drill 1", "Drill 2", "Drill 3"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, drills);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        drillSpinner.setAdapter(adapter);

        startArBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String selectedDrill = drillSpinner.getSelectedItem().toString();
                Intent intent = new Intent(MainActivity.this, ArActivity.class);
                intent.putExtra("drill", selectedDrill);
                startActivity(intent);
            }
        });
    }
}