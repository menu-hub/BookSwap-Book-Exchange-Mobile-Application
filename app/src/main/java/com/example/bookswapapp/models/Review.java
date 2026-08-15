package com.example.bookswapapp.models;

public class Review {
    private String reviewText;
    private float rating;
    private String userEmail;  // new field

    public Review() {} // required for Firestore

    public Review(String reviewText, float rating, String userEmail) {
        this.reviewText = reviewText;
        this.rating = rating;
        this.userEmail = userEmail;
    }

    public String getReviewText() {
        return reviewText;
    }

    public float getRating() {
        return rating;
    }

    public String getUserEmail() {
        return userEmail;
    }
}
