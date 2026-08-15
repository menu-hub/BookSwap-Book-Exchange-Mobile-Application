package com.example.bookswapapp.activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.bookswapapp.R;

public class AlActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_al);

        Button Science3Button = findViewById(R.id.btn_bio);
        Science3Button.setOnClickListener(v -> {
            Intent intent = new Intent(AlActivity.this, Science3Activity.class);
            startActivity(intent);
        });

        Button Maths3Button = findViewById(R.id.btn_maths3);
        Maths3Button.setOnClickListener(v -> {
            Intent intent = new Intent(AlActivity.this, Maths3Activity.class);
            startActivity(intent);
        });

        Button CommerceButton = findViewById(R.id.btn_commerce);
        CommerceButton.setOnClickListener(v -> {
            Intent intent = new Intent(AlActivity.this, CommerceActivity.class);
            startActivity(intent);
        });

        Button ArtsButton = findViewById(R.id.btn_arts);
        ArtsButton.setOnClickListener(v -> {
            Intent intent = new Intent(AlActivity.this, ArtsActivity.class);
            startActivity(intent);
        });

        Button TechnologyButton = findViewById(R.id.btn_technology);
        TechnologyButton.setOnClickListener(v -> {
            Intent intent = new Intent(AlActivity.this, TechnologyActivity.class);
            startActivity(intent);
        });


    }
}