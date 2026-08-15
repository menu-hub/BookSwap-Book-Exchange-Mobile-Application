package com.example.bookswapapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.bookswapapp.R;

public class Science3Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_science3);

        Button BiologyButton = findViewById(R.id.btn_biology);
        BiologyButton.setOnClickListener(v -> {
            Intent intent = new Intent(Science3Activity.this, BiologyActivity.class);
            startActivity(intent);
        });

        Button ChemistryButton = findViewById(R.id.btn_chemistry);
        ChemistryButton.setOnClickListener(v -> {
            Intent intent = new Intent(Science3Activity.this, ChemistryActivity.class);
            startActivity(intent);
        });

        Button PhysicsButton = findViewById(R.id.btn_physics);
        PhysicsButton.setOnClickListener(v -> {
            Intent intent = new Intent(Science3Activity.this, PhysicsActivity.class);
            startActivity(intent);
        });
    }
}
