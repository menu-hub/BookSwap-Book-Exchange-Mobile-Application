package com.example.bookswapapp.activities;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
// Correct import at the top of AccountingActivity.java
import com.example.bookswapapp.models.Book;


import com.example.bookswapapp.R;
import com.example.bookswapapp.adapters.BooksAdapter;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class AccountingActivity extends AppCompatActivity {

    private RecyclerView rvBooks;
    private BooksAdapter adapter;
    private List<Book> bookList = new ArrayList<>();
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accounting);

        rvBooks = findViewById(R.id.rvBooks);
        rvBooks.setLayoutManager(new LinearLayoutManager(this));
        adapter = new BooksAdapter(this, bookList);
        rvBooks.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();
        fetchBooks();
    }

    private void fetchBooks() {1
        db.collection("books")
                .whereEqualTo("gradeCode", "AL")      // make sure this matches your Firestore
                .whereEqualTo("subject", "Accounting")
                .get()
                .addOnSuccessListener(querySnapshot -> {
                    bookList.clear();
                    for (QueryDocumentSnapshot doc : querySnapshot) {
                        String title = doc.getString("title");
                        String author = doc.getString("author");
                        String imageUrl = doc.getString("imageUrl");// if you have a description field
                        double price = doc.getDouble("price") != null ? doc.getDouble("price") : 0;
                        double discountPrice = doc.getDouble("discountPrice") != null ? doc.getDouble("discountPrice") : 0;

                        String sellerName = doc.getString("sellerName");
                        String sellerEmail = doc.getString("sellerEmail");
                        String sellerContact = doc.getString("sellerContact");

                        Book book = new Book(title, author, imageUrl, price, discountPrice);
                        book.setSellerName(sellerName);
                        book.setSellerEmail(sellerEmail);
                        book.setSellerContact(sellerContact);

                        bookList.add(book);
                    }

                    adapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Failed to load books: " + e.getMessage(), Toast.LENGTH_LONG).show()
                );
    }

}

