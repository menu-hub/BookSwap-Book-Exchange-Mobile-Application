package com.example.bookswapapp.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bookswapapp.R;
import com.example.bookswapapp.adapters.ReviewAdapter;
import com.example.bookswapapp.models.Review;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Nullable;

public class ReviewsActivity extends AppCompatActivity {

    private RatingBar ratingBar;
    private EditText etReview;
    private Button btnSubmit;
    private RecyclerView recyclerReviews;

    private ReviewAdapter adapter;
    private List<Review> reviewList = new ArrayList<>();

    private FirebaseFirestore db;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reviews);

        ratingBar = findViewById(R.id.ratingBar);
        etReview = findViewById(R.id.etReview);
        btnSubmit = findViewById(R.id.btnSubmit);
        recyclerReviews = findViewById(R.id.recyclerReviews);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        adapter = new ReviewAdapter(reviewList);
        recyclerReviews.setLayoutManager(new LinearLayoutManager(this));
        recyclerReviews.setAdapter(adapter);

        // Load existing reviews
        loadReviews();

        btnSubmit.setOnClickListener(v -> {
            String reviewText = etReview.getText().toString().trim();
            float rating = ratingBar.getRating();
            String userEmail = auth.getCurrentUser() != null ? auth.getCurrentUser().getEmail() : "Anonymous";

            if (!TextUtils.isEmpty(reviewText) && rating > 0) {
                Map<String, Object> review = new HashMap<>();
                review.put("userEmail", userEmail);
                review.put("reviewText", reviewText);
                review.put("rating", rating);
                review.put("timestamp", System.currentTimeMillis());

                db.collection("reviews")
                        .add(review)
                        .addOnSuccessListener(documentReference -> {
                            Toast.makeText(this, "Review submitted", Toast.LENGTH_SHORT).show();
                            etReview.setText("");
                            ratingBar.setRating(0);
                        })
                        .addOnFailureListener(e -> {
                            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        });

            } else {
                Toast.makeText(this, "Please add text & rating", Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void loadReviews() {
        db.collection("reviews")
                .orderBy("timestamp", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .addSnapshotListener((value, error) -> {
                    if (error != null) {
                        Toast.makeText(ReviewsActivity.this, "Error loading reviews", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (value != null) {
                        reviewList.clear(); // clear existing list
                        for (var doc : value.getDocuments()) {
                            Review review = doc.toObject(Review.class);
                            reviewList.add(review);
                        }
                        adapter.notifyDataSetChanged();
                    }
                });
    }

}
