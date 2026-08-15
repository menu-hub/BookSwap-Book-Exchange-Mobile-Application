package com.example.bookswapapp.activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.bookswapapp.R;

public class OlActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ol);

        Button ScienceButton = findViewById(R.id.btn_science);
        ScienceButton.setOnClickListener(v -> {
            Intent intent = new Intent(OlActivity.this, ScienceActivity.class);
            startActivity(intent);
        });

        Button Maths2Button = findViewById(R.id.btn_maths2);
        Maths2Button.setOnClickListener(v -> {
            Intent intent = new Intent(OlActivity.this, Maths2Activity.class);
            startActivity(intent);
        });

        Button Sinhala2Button = findViewById(R.id.btn_sinhala2);
        Sinhala2Button.setOnClickListener(v -> {
            Intent intent = new Intent(OlActivity.this, Sinhala2Activity.class);
            startActivity(intent);
        });

        Button Buddhism2Button = findViewById(R.id.btn_buddhism2);
        Buddhism2Button.setOnClickListener(v -> {
            Intent intent = new Intent(OlActivity.this, Buddhism2Activity.class);
            startActivity(intent);
        });

        Button English2Button = findViewById(R.id.btn_english2);
        English2Button.setOnClickListener(v -> {
            Intent intent = new Intent(OlActivity.this, English2Activity.class);
            startActivity(intent);
        });

        Button HistoryButton = findViewById(R.id.btn_history);
        HistoryButton.setOnClickListener(v -> {
            Intent intent = new Intent(OlActivity.this, HistoryActivity.class);
            startActivity(intent);
        });

        Button Bucket1Button = findViewById(R.id.btn_bucket1);
        Bucket1Button.setOnClickListener(v -> {
            Intent intent = new Intent(OlActivity.this, Bucket1Activity.class);
            startActivity(intent);
        });

        Button Bucket2Button = findViewById(R.id.btn_bucket2);
        Bucket2Button.setOnClickListener(v -> {
            Intent intent = new Intent(OlActivity.this, Bucket2Activity.class);
            startActivity(intent);
        });

        Button Bucket3Button = findViewById(R.id.btn_bucket3);
        Bucket3Button.setOnClickListener(v -> {
            Intent intent = new Intent(OlActivity.this, Bucket3Activity.class);
            startActivity(intent);
        });
    }
}
