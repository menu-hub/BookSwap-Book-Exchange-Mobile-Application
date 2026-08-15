package com.example.bookswapapp.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.bookswapapp.R;

public class BookDetailsActivity extends AppCompatActivity {

    TextView tvTitle, tvAuthor, tvPrice, tvDiscountPrice, tvSellerName, tvSellerEmail, tvSellerContact;
    ImageView ivBook;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_details);

        tvTitle = findViewById(R.id.tvTitle);
        tvAuthor = findViewById(R.id.tvAuthor);
        tvPrice = findViewById(R.id.tvPrice);
        tvDiscountPrice = findViewById(R.id.tvDiscountPrice);
        ivBook = findViewById(R.id.ivBook);

        tvSellerName = findViewById(R.id.tvSellerName);
        tvSellerEmail = findViewById(R.id.tvSellerEmail);
        tvSellerContact = findViewById(R.id.tvSellerContact);

        // Get data from intent
        tvTitle.setText(getIntent().getStringExtra("title"));
        tvAuthor.setText(getIntent().getStringExtra("author"));
        tvPrice.setText("Price: Rs " + getIntent().getDoubleExtra("price", 0));
        tvDiscountPrice.setText("Discount Price: Rs " + getIntent().getDoubleExtra("discountPrice", 0));
        Glide.with(this).load(getIntent().getStringExtra("imageUrl")).into(ivBook);

        tvSellerName.setText("Seller: " + getIntent().getStringExtra("sellerName"));
        tvSellerEmail.setText("Email: " + getIntent().getStringExtra("sellerEmail"));
        tvSellerContact.setText("Contact: " + getIntent().getStringExtra("sellerContact"));
    }
}
