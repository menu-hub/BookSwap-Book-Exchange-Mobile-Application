package com.example.bookswapapp.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.*;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bookswapapp.R;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.MultipartBody;
import okhttp3.MediaType;
import okhttp3.Response;

import org.json.JSONObject;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class SellBookActivity extends AppCompatActivity {

    private static final int PICK_IMAGE = 1001;
    private ImageView imagePreview;
    private EditText etTitle, etAuthor, etPrice, etDiscountPrice;
    private EditText etSellerName, etSellerEmail, etSellerContact;
    private Button btnPickImage, btnUploadAndSave;
    private Spinner spinnerGrade, spinnerSubject;
    private Uri imageUri;

    // Cloudinary config
    private static final String CLOUD_NAME = "dlwnrlxvw";
    private static final String UPLOAD_PRESET = "book_preset";

    private OkHttpClient httpClient = new OkHttpClient.Builder()
            .connectTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
            .writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
            .readTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
            .build();

    private FirebaseFirestore db;
    private String selectedGradeCode = "";
    private String selectedSubject = "";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sell_book);

        // Book fields
        etTitle = findViewById(R.id.etTitle);
        etAuthor = findViewById(R.id.etAuthor);
        etPrice = findViewById(R.id.etPrice);
        etDiscountPrice = findViewById(R.id.etDiscountPrice);

        // Seller fields
        etSellerName = findViewById(R.id.etSellerName);
        etSellerEmail = findViewById(R.id.etSellerEmail);
        etSellerContact = findViewById(R.id.etSellerContact);

        // Other UI
        imagePreview = findViewById(R.id.imagePreview);
        btnPickImage = findViewById(R.id.btnPickImage);
        btnUploadAndSave = findViewById(R.id.btnUploadAndSave);
        spinnerGrade = findViewById(R.id.spinnerGrade);
        spinnerSubject = findViewById(R.id.spinnerSubject);

        db = FirebaseFirestore.getInstance();
        setupGradeSpinner();

        btnPickImage.setOnClickListener(v -> pickImageFromGallery());
        btnUploadAndSave.setOnClickListener(v -> {
            if (imageUri == null) {
                Toast.makeText(this, "Pick an image first", Toast.LENGTH_SHORT).show();
                return;
            }
            btnUploadAndSave.setEnabled(false);
            uploadImageToCloudinary(imageUri);
        });
    }

    private void setupGradeSpinner() {
        String[] grades = {"Grade 5", "O/L", "A/L"};
        String[] gradeCodes = {"G5", "OL", "AL"}; // Firestore codes

        ArrayAdapter<String> adapterGrade = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, grades);
        adapterGrade.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGrade.setAdapter(adapterGrade);

        spinnerGrade.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                selectedGradeCode = gradeCodes[position];
                setupSubjectSpinner(grades[position]);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });
    }

    private void setupSubjectSpinner(String grade) {
        String[] subjects;
        switch (grade) {
            case "Grade 5":
                subjects = new String[]{"Buddhism", "Maths", "Sinhala", "Science", "English", "History"};
                break;
            case "O/L":
                subjects = new String[]{"Buddhism", "Maths", "Science", "English", "Sinhala", "History", "Bucket1", "Bucket2", "Bucket3"};
                break;
            case "A/L":
                subjects = new String[]{"Combinedmaths", "Physics", "Chemistry", "Biology", "It", "Et", "Sft", "Economics",
                        "Businessstudies", "Accounting", "Socialscience", "Religious&civilization", "Aesthatic", "Languages"};
                break;
            default:
                subjects = new String[]{};
        }

        ArrayAdapter<String> adapterSubject = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, subjects);
        adapterSubject.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSubject.setAdapter(adapterSubject);

        spinnerSubject.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                selectedSubject = subjects[position];
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });
    }

    private void pickImageFromGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        startActivityForResult(intent, PICK_IMAGE);
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (req == PICK_IMAGE && res == RESULT_OK && data != null) {
            imageUri = data.getData();
            imagePreview.setImageURI(imageUri);
        }
    }

    private byte[] uriToBytes(Uri uri) throws Exception {
        InputStream is = getContentResolver().openInputStream(uri);
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        byte[] buf = new byte[1024];
        int r;
        while ((r = is.read(buf)) != -1) bos.write(buf, 0, r);
        is.close();
        return bos.toByteArray();
    }

    private void uploadImageToCloudinary(Uri uri) {
        try {
            byte[] bytes = uriToBytes(uri);
            MediaType mediaType = MediaType.parse(getContentResolver().getType(uri) != null
                    ? getContentResolver().getType(uri) : "image/*");
            RequestBody fileBody = RequestBody.create(bytes, mediaType);

            MultipartBody requestBody = new MultipartBody.Builder()
                    .setType(MultipartBody.FORM)
                    .addFormDataPart("file", "upload.jpg", fileBody)
                    .addFormDataPart("upload_preset", UPLOAD_PRESET)
                    .build();

            Request request = new Request.Builder()
                    .url("https://api.cloudinary.com/v1_1/dlwnrlxvw/image/upload")
                    .post(requestBody)
                    .build();

            httpClient.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {
                    runOnUiThread(() -> {
                        btnUploadAndSave.setEnabled(true);
                        Toast.makeText(SellBookActivity.this, "Upload failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                        Log.e("Cloudinary", "Upload failed", e);
                    });
                }

                @Override
                public void onResponse(Call call, Response response) {
                    try {
                        String body = response.body().string();
                        if (!response.isSuccessful()) {
                            runOnUiThread(() -> {
                                btnUploadAndSave.setEnabled(true);
                                Toast.makeText(SellBookActivity.this, "Upload error: " + body, Toast.LENGTH_LONG).show();
                                Log.e("Cloudinary", "Error body: " + body);
                            });
                            return;
                        }
                        JSONObject json = new JSONObject(body);
                        String secureUrl = json.getString("secure_url");
                        runOnUiThread(() -> saveBookToFirestore(secureUrl));
                    } catch (Exception e) {
                        runOnUiThread(() -> {
                            btnUploadAndSave.setEnabled(true);
                            Toast.makeText(SellBookActivity.this, "Upload parse error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                        });
                    }
                }
            });

        } catch (Exception e) {
            btnUploadAndSave.setEnabled(true);
            Toast.makeText(this, "Error reading image: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void saveBookToFirestore(String imageUrl) {
        String title = etTitle.getText().toString().trim();
        String author = etAuthor.getText().toString().trim();
        String price = etPrice.getText().toString().trim();
        String discountPrice = etDiscountPrice.getText().toString().trim();

        String sellerName = etSellerName.getText().toString().trim();
        String sellerEmail = etSellerEmail.getText().toString().trim();
        String sellerContact = etSellerContact.getText().toString().trim();

        if (title.isEmpty() || author.isEmpty() ||
                sellerName.isEmpty() || sellerEmail.isEmpty() || sellerContact.isEmpty()) {
            Toast.makeText(this, "Enter all book and seller details", Toast.LENGTH_SHORT).show();
            btnUploadAndSave.setEnabled(true);
            return;
        }

        Map<String, Object> book = new HashMap<>();
        book.put("title", title);
        book.put("author", author);
        book.put("gradeCode", selectedGradeCode);
        book.put("subject", selectedSubject);
        book.put("price", price.isEmpty() ? 0 : Double.parseDouble(price));
        book.put("discountPrice", discountPrice.isEmpty() ? 0 : Double.parseDouble(discountPrice));
        book.put("imageUrl", imageUrl);
        book.put("sellerName", sellerName);
        book.put("sellerEmail", sellerEmail);
        book.put("sellerContact", sellerContact);
        book.put("status", "available");
        book.put("createdAt", FieldValue.serverTimestamp());

        db.collection("books").add(book)
                .addOnSuccessListener(docRef -> {
                    btnUploadAndSave.setEnabled(true);
                    Toast.makeText(this, "Book saved!", Toast.LENGTH_SHORT).show();
                    clearFields();
                })
                .addOnFailureListener(e -> {
                    btnUploadAndSave.setEnabled(true);
                    Toast.makeText(this, "Save failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    Log.e("Firestore", "Save failed", e);
                });
    }

    private void clearFields() {
        etTitle.setText("");
        etAuthor.setText("");
        etPrice.setText("");
        etDiscountPrice.setText("");
        etSellerName.setText("");
        etSellerEmail.setText("");
        etSellerContact.setText("");
        imagePreview.setImageURI(null);
        imageUri = null;
        spinnerGrade.setSelection(0);
        spinnerSubject.setSelection(0);
    }
}
