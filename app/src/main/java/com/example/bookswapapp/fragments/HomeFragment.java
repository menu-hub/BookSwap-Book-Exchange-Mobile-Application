package com.example.bookswapapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;
import com.example.bookswapapp.R;
import com.example.bookswapapp.activities.AlActivity;
import com.example.bookswapapp.activities.DonateActivity;
import com.example.bookswapapp.activities.Grade5Activity;
import com.example.bookswapapp.activities.OlActivity;
import com.example.bookswapapp.activities.QAActivity;
import com.example.bookswapapp.activities.ReviewsActivity;
import com.example.bookswapapp.activities.SellBookActivity;
import com.example.bookswapapp.activities.CartActivity;
import com.example.bookswapapp.adapters.BooksAdapter;
import com.example.bookswapapp.models.Book;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerView;
    private BooksAdapter adapter;
    private List<Book> booksList = new ArrayList<>();
    private FirebaseFirestore db = FirebaseFirestore.getInstance();

    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_home, container, false);

        // Image Slider
        ImageSlider imageSlider = root.findViewById(R.id.image_slider);
        List<SlideModel> slideModels = new ArrayList<>();
        slideModels.add(new SlideModel(R.drawable.slide1, "Great reads, Better value", ScaleTypes.CENTER_CROP));
        slideModels.add(new SlideModel(R.drawable.slide2, "Discount on Books", ScaleTypes.CENTER_CROP));
        slideModels.add(new SlideModel(R.drawable.slide3, "Good Service", ScaleTypes.CENTER_CROP));
        imageSlider.setImageList(slideModels);

        // Buttons
        root.findViewById(R.id.btn_grade5).setOnClickListener(v -> startActivity(new Intent(getActivity(), Grade5Activity.class)));
        root.findViewById(R.id.btn_ol).setOnClickListener(v -> startActivity(new Intent(getActivity(), OlActivity.class)));
        root.findViewById(R.id.btn_al).setOnClickListener(v -> startActivity(new Intent(getActivity(), AlActivity.class)));
        root.findViewById(R.id.btn_add_book).setOnClickListener(v -> startActivity(new Intent(getActivity(), SellBookActivity.class)));
        root.findViewById(R.id.btnReviews).setOnClickListener(v -> startActivity(new Intent(getActivity(), ReviewsActivity.class)));
        root.findViewById(R.id.btnCart).setOnClickListener(v -> startActivity(new Intent(getActivity(), CartActivity.class)));
        root.findViewById(R.id.btnDonate).setOnClickListener(v -> startActivity(new Intent(getActivity(), DonateActivity.class)));
        root.findViewById(R.id.btnQA).setOnClickListener(v -> startActivity(new Intent(getActivity(), QAActivity.class)));

        //RecyclerView for Books
        //recyclerView = root.findViewById(R.id.rvBooks); // Add this ID in fragment_home.xml
        //recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        //adapter = new BooksAdapter(getActivity(), booksList);
        //recyclerView.setAdapter(adapter);

        //loadBooks();

        return root;
    }

    private void loadBooks() {
        db.collection("books")
                .get()
                .addOnSuccessListener(snapshot -> {
                    booksList.clear();
                    for (DocumentSnapshot doc : snapshot) {
                        Book book = doc.toObject(Book.class);

                        if (book != null) {
                            // Ensure seller info is included
                            book.setSellerName(doc.getString("sellerName"));
                            book.setSellerEmail(doc.getString("sellerEmail"));
                            book.setSellerContact(doc.getString("sellerContact"));
                            booksList.add(book);
                        }
                    }
                    adapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e -> e.printStackTrace());
    }
}
