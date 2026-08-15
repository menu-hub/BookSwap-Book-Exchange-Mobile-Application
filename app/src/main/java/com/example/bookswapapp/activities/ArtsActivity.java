package com.example.bookswapapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.bookswapapp.R;

public class ArtsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_arts);

        Button SocialButton = findViewById(R.id.btn_social);
        SocialButton.setOnClickListener(v -> {
            Intent intent = new Intent(ArtsActivity.this, SocialActivity.class);
            startActivity(intent);
        });

        Button CivilizationButton = findViewById(R.id.btn_civilization);
        CivilizationButton.setOnClickListener(v -> {
            Intent intent = new Intent(ArtsActivity.this, CivilizationActivity.class);
            startActivity(intent);
        });

        Button AesthaticButton = findViewById(R.id.btn_aesthatic);
        AesthaticButton.setOnClickListener(v -> {
            Intent intent = new Intent(ArtsActivity.this, AesthaticActivity.class);
            startActivity(intent);
        });

        Button LanguagesButton = findViewById(R.id.btn_languages);
        LanguagesButton.setOnClickListener(v -> {
            Intent intent = new Intent(ArtsActivity.this, LanguagesActivity.class);
            startActivity(intent);
        });


    }
}
