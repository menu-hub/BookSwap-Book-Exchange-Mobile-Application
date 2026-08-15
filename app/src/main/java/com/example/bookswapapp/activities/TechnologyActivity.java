package com.example.bookswapapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.bookswapapp.R;

public class TechnologyActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_technology);

        Button etButton = findViewById(R.id.btn_et);
        etButton.setOnClickListener(v -> {
            Intent intent = new Intent(TechnologyActivity.this, ETActivity.class);
            startActivity(intent);
        });

        Button sftButton = findViewById(R.id.btn_sft);
        sftButton.setOnClickListener(v -> {
            Intent intent = new Intent(TechnologyActivity.this, SFTActivity.class);
            startActivity(intent);
        });

        Button ictButton = findViewById(R.id.btn_ict);
        ictButton.setOnClickListener(v -> {
            Intent intent = new Intent(TechnologyActivity.this, ITActivity.class);
            startActivity(intent);
        });
    }
}
