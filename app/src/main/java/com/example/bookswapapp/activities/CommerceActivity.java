package com.example.bookswapapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.bookswapapp.R;

public class CommerceActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_commerce);


        Button EconomicsButton = findViewById(R.id.btn_Economics);
        EconomicsButton.setOnClickListener(v -> {
            Intent intent = new Intent(CommerceActivity.this, EconomicsActivity.class);
            startActivity(intent);
        });

        Button BSButton = findViewById(R.id.btn_BS);
        BSButton.setOnClickListener(v -> {
            Intent intent = new Intent(CommerceActivity.this, BSActivity.class);
            startActivity(intent);
        });

        Button AccountingButton = findViewById(R.id.btn_accounting);
        AccountingButton.setOnClickListener(v -> {
            Intent intent = new Intent(CommerceActivity.this, AccountingActivity.class);
            startActivity(intent);
        });

        Button ICTButton = findViewById(R.id.btn_ICT);
        ICTButton.setOnClickListener(v -> {
            Intent intent = new Intent(CommerceActivity.this, ITActivity.class);
            startActivity(intent);
        });

    }
}
