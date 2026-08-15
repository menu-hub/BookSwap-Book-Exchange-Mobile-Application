package com.example.bookswapapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.bookswapapp.R;

public class Grade5Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grade5);

        // Find the button by ID and set click listener
        Button mathsButton = findViewById(R.id.btn_maths);
        mathsButton.setOnClickListener(v -> {
            Intent intent = new Intent(Grade5Activity.this, MathsActivity.class);
            startActivity(intent);
        });

        Button TamilButton = findViewById(R.id.btn_tamil);
        TamilButton.setOnClickListener(v -> {
            Intent intent = new Intent(Grade5Activity.this, TamilActivity.class);
            startActivity(intent);
        });

        Button EnglishButton = findViewById(R.id.btn_english);
        EnglishButton.setOnClickListener(v -> {
            Intent intent = new Intent(Grade5Activity.this, EnglishActivity.class);
            startActivity(intent);
        });

        Button SinhalaButton = findViewById(R.id.btn_sinhala);
        SinhalaButton.setOnClickListener(v -> {
            Intent intent = new Intent(Grade5Activity.this, SinhalaActivity.class);
            startActivity(intent);
        });

        Button ParisarayaButton = findViewById(R.id.btn_parisaraya);
        ParisarayaButton.setOnClickListener(v -> {
            Intent intent = new Intent(Grade5Activity.this, ParisarayaActivity.class);
            startActivity(intent);
        });

        Button BuddhismButton = findViewById(R.id.btn_buddhism);
        BuddhismButton.setOnClickListener(v -> {
            Intent intent = new Intent(Grade5Activity.this, BuddhismActivity.class);
            startActivity(intent);
        });


    }
}
