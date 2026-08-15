package com.example.bookswapapp.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bookswapapp.R;
import com.example.bookswapapp.adapters.CartAdapter;
import com.example.bookswapapp.models.Book;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    RecyclerView rvCart;
    CartAdapter adapter;
    List<Book> cartList = new ArrayList<>();
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        rvCart = findViewById(R.id.rvCart);
        rvCart.setLayoutManager(new LinearLayoutManager(this));

        adapter = new CartAdapter(this, cartList);
        rvCart.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();
        loadCart();
    }

    private void loadCart() {
        String currentUserId = FirebaseAuth.getInstance().getCurrentUser().getUid();

        db.collection("cart")
                .whereEqualTo("userUID", currentUserId) // filter by current user
                .get()
                .addOnSuccessListener(snapshot -> {
                    cartList.clear();
                    for (QueryDocumentSnapshot doc : snapshot) {

                        // Manually read fields including seller info
                        String title = doc.getString("title");
                        String author = doc.getString("author");
                        String imageUrl = doc.getString("imageUrl");
                        double price = doc.getDouble("price") != null ? doc.getDouble("price") : 0;
                        double discountPrice = doc.getDouble("discountPrice") != null ? doc.getDouble("discountPrice") : 0;

                        String sellerName = doc.getString("sellerName") != null ? doc.getString("sellerName") : "Unknown";
                        String sellerEmail = doc.getString("sellerEmail") != null ? doc.getString("sellerEmail") : "unknown@example.com";
                        String sellerContact = doc.getString("sellerContact") != null ? doc.getString("sellerContact") : "Not provided";

                        Book book = new Book(title, author, imageUrl, price, discountPrice,
                                sellerName, sellerEmail, sellerContact);

                        cartList.add(book);
                    }
                    adapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e -> {
                    e.printStackTrace();
                });
    }
}
