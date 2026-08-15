package com.example.bookswapapp.adapters;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.bookswapapp.R;
import com.example.bookswapapp.activities.BookDetailsActivity;
import com.example.bookswapapp.activities.SellBookActivity;
import com.example.bookswapapp.models.Book;
//import com.example.bookswapapp.activities.CheckoutActivity; // Optional: for Buy Now
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private Context context;
    private List<Book> cartList;
    private FirebaseFirestore db = FirebaseFirestore.getInstance();

    public CartAdapter(Context context, List<Book> cartList){
        this.context = context;
        this.cartList = cartList;
    }

    @Override
    public CartViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        View view = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);

        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(CartViewHolder holder, int position){
        Book book = cartList.get(position);
        holder.title.setText(book.getTitle());
        holder.author.setText(book.getAuthor());
        holder.price.setText("Price: Rs " + book.getPrice());
        holder.discountPrice.setText("Discount Price: Rs " + book.getDiscountPrice());
        Glide.with(context).load(book.getImageUrl()).into(holder.image);

        // Delete button with confirmation
        holder.btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Delete Item")
                    .setMessage("Are you sure you want to delete " + book.getTitle() + " from cart?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        db.collection("cart").document(book.getTitle())
                                .delete()
                                .addOnSuccessListener(aVoid -> {
                                    Toast.makeText(context, book.getTitle() + " deleted from cart", Toast.LENGTH_SHORT).show();
                                    cartList.remove(position);
                                    notifyItemRemoved(position);
                                    notifyItemRangeChanged(position, cartList.size());
                                })
                                .addOnFailureListener(e ->
                                        Toast.makeText(context, "Failed to delete: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                                );
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        // Buy Now button

        holder.btnBuyNow.setOnClickListener(v -> {
            Intent intent = new Intent(context, BookDetailsActivity.class);
            intent.putExtra("title", book.getTitle());
            intent.putExtra("author", book.getAuthor());
            intent.putExtra("price", book.getPrice());
            intent.putExtra("discountPrice", book.getDiscountPrice());
            intent.putExtra("imageUrl", book.getImageUrl());

            // Pass seller info
            intent.putExtra("sellerName", book.getSellerName());
            intent.putExtra("sellerEmail", book.getSellerEmail());
            intent.putExtra("sellerContact", book.getSellerContact());

            context.startActivity(intent);
        });

    }

    @Override
    public int getItemCount(){
        return cartList.size();
    }

    public static class CartViewHolder extends RecyclerView.ViewHolder{
        TextView title, author, price, discountPrice;
        ImageView image;
        Button btnDelete, btnBuyNow;

        public CartViewHolder(View itemView){
            super(itemView);
            title = itemView.findViewById(R.id.tvTitle);
            author = itemView.findViewById(R.id.tvAuthor);
            price = itemView.findViewById(R.id.tvPrice);
            discountPrice = itemView.findViewById(R.id.tvDiscountPrice);
            image = itemView.findViewById(R.id.ivBook);

            btnDelete = itemView.findViewById(R.id.btnDelete);
            btnBuyNow = itemView.findViewById(R.id.btnBuyNow);
        }
    }
}
