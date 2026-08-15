package com.example.bookswapapp.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.bookswapapp.R;
import com.example.bookswapapp.models.Book;
import com.example.bookswapapp.activities.CartActivity;
import com.example.bookswapapp.activities.BookDetailsActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BooksAdapter extends RecyclerView.Adapter<BooksAdapter.BookViewHolder> {

    private Context context;
    private List<Book> books;

    private FirebaseFirestore db = FirebaseFirestore.getInstance();

    public BooksAdapter(Context context, List<Book> books){
        this.context = context;
        this.books = books;
    }

    @Override
    public BookViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        View view = LayoutInflater.from(context).inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(BookViewHolder holder, int position){
        Book book = books.get(position);
        holder.title.setText(book.getTitle());
        holder.author.setText(book.getAuthor());

        holder.price.setText("Price: Rs " + book.getPrice());
        holder.discountPrice.setText("Discount Price: Rs " + book.getDiscountPrice());
        Glide.with(context).load(book.getImageUrl()).into(holder.image);

        // Add to Cart button
// Add to Cart button
        holder.btnAddToCart.setOnClickListener(v -> {
            String currentUserId = FirebaseAuth.getInstance().getCurrentUser().getUid();

            Map<String, Object> cartItem = new HashMap<>();
            cartItem.put("title", book.getTitle());
            cartItem.put("author", book.getAuthor());
            cartItem.put("price", book.getPrice());
            cartItem.put("discountPrice", book.getDiscountPrice());
            cartItem.put("imageUrl", book.getImageUrl());
            cartItem.put("userUID", currentUserId);

            // ✅ Add seller info here
            cartItem.put("sellerName", book.getSellerName());
            cartItem.put("sellerEmail", book.getSellerEmail());
            cartItem.put("sellerContact", book.getSellerContact());

            db.collection("cart")
                    .document(book.getTitle()) // or generate unique ID
                    .set(cartItem)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(context, book.getTitle() + " added to cart", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(context, CartActivity.class);
                        context.startActivity(intent);
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(context, "Failed to add to cart: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        });


        // Buy Now button → show book + seller details
        holder.btnBuyNow.setOnClickListener(v -> {
            String sellerName = (book.getSellerName() == null || book.getSellerName().isEmpty()) ? "Unknown" : book.getSellerName();
            String sellerEmail = (book.getSellerEmail() == null || book.getSellerEmail().isEmpty()) ? "not provided" : book.getSellerEmail();
            String sellerContact = (book.getSellerContact() == null || book.getSellerContact().isEmpty()) ? "not provided" : book.getSellerContact();

            Intent intent = new Intent(context, BookDetailsActivity.class);
            intent.putExtra("title", book.getTitle());
            intent.putExtra("author", book.getAuthor());
            intent.putExtra("price", book.getPrice());
            intent.putExtra("discountPrice", book.getDiscountPrice());
            intent.putExtra("imageUrl", book.getImageUrl());

            intent.putExtra("sellerName", sellerName);
            intent.putExtra("sellerEmail", sellerEmail);
            intent.putExtra("sellerContact", sellerContact);

            context.startActivity(intent);
        });


    }

    @Override
    public int getItemCount(){
        return books.size();
    }

    public static class BookViewHolder extends RecyclerView.ViewHolder{
        TextView title, author, price, discountPrice;
        ImageView image;
        Button btnAddToCart, btnBuyNow;

        public BookViewHolder(View itemView){
            super(itemView);
            title = itemView.findViewById(R.id.tvTitle);
            author = itemView.findViewById(R.id.tvAuthor);
            price = itemView.findViewById(R.id.tvPrice);
            discountPrice = itemView.findViewById(R.id.tvDiscountPrice);
            image = itemView.findViewById(R.id.ivBook);

            btnAddToCart = itemView.findViewById(R.id.btnAddToCart);
            btnBuyNow = itemView.findViewById(R.id.btnBuyNow);
        }
    }
}
