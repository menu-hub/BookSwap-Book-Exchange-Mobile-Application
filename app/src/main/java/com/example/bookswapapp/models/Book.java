package com.example.bookswapapp.models;

public class Book {
    private String title;
    private String author;
    private String imageUrl;
    private double price;
    private double discountPrice;
    private int quantity;   // For cart

    // Seller info
    private String sellerName;
    private String sellerEmail;
    private String sellerContact;

    // Empty constructor required by Firestore
    public Book() {}

    // Constructor without seller info
    public Book(String title, String author, String imageUrl, double price, double discountPrice) {
        this.title = title;
        this.author = author;
        this.imageUrl = imageUrl;
        this.price = price;
        this.discountPrice = discountPrice;
        this.quantity = 1;       // default
        this.sellerName = "";
        this.sellerEmail = "";
        this.sellerContact = "";
    }

    // Constructor with seller info
    public Book(String title, String author, String imageUrl, double price, double discountPrice,
                String sellerName, String sellerEmail, String sellerContact) {
        this.title = title;
        this.author = author;
        this.imageUrl = imageUrl;
        this.price = price;
        this.discountPrice = discountPrice;
        this.quantity = 1; // default
        this.sellerName = sellerName;
        this.sellerEmail = sellerEmail;
        this.sellerContact = sellerContact;
    }

    // Getters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getImageUrl() { return imageUrl; }
    public double getPrice() { return price; }
    public double getDiscountPrice() { return discountPrice; }
    public int getQuantity() { return quantity; }

    public String getSellerName() { return sellerName; }
    public String getSellerEmail() { return sellerEmail; }
    public String getSellerContact() { return sellerContact; }

    // Setters
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public void setPrice(double price) { this.price = price; }
    public void setDiscountPrice(double discountPrice) { this.discountPrice = discountPrice; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public void setSellerName(String sellerName) { this.sellerName = sellerName; }
    public void setSellerEmail(String sellerEmail) { this.sellerEmail = sellerEmail; }
    public void setSellerContact(String sellerContact) { this.sellerContact = sellerContact; }
}
