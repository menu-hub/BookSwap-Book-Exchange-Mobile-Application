package com.example.bookswapapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.bookswapapp.R;

public class Maths3Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maths3);

        Button CombinedButton = findViewById(R.id.btn_combined);
        CombinedButton.setOnClickListener(v -> {
            Intent intent = new Intent(Maths3Activity.this, CombinedActivity.class);
            startActivity(intent);
        });

        Button ChemistryButton = findViewById(R.id.btn_chemistry2);
        ChemistryButton.setOnClickListener(v -> {
            Intent intent = new Intent(Maths3Activity.this, ChemistryActivity.class);
            startActivity(intent);
        });

        Button PhysicsButton = findViewById(R.id.btn_physics2);
        PhysicsButton.setOnClickListener(v -> {
            Intent intent = new Intent(Maths3Activity.this, PhysicsActivity.class);
            startActivity(intent);
        });
    }
}
