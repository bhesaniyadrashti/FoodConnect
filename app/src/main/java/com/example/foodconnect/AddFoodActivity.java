package com.example.foodconnect;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;

import androidx.appcompat.app.AppCompatActivity;

public class AddFoodActivity extends AppCompatActivity {

    EditText etFoodName, etQuantity;
    EditText etPreparationTime, etExpiryTime;
    EditText etLocation, etDescription;

    Spinner spFoodCategory;

    Button btnUploadImage, btnSubmitDonation;

    ImageView ivFoodImage;

    Uri imageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_food);

        etFoodName = findViewById(R.id.etFoodName);
        etQuantity = findViewById(R.id.etQuantity);
        etPreparationTime = findViewById(R.id.etPreparationTime);
        etExpiryTime = findViewById(R.id.etExpiryTime);
        etLocation = findViewById(R.id.etLocation);
        etDescription = findViewById(R.id.etDescription);

        spFoodCategory = findViewById(R.id.spFoodCategory);

        btnUploadImage = findViewById(R.id.btnUploadImage);
        btnSubmitDonation = findViewById(R.id.btnSubmitDonation);

        ivFoodImage = findViewById(R.id.ivFoodImage);

        // Food categories
        String[] categories = {
                "Select Food Category",
                "Vegetarian",
                "Non-Vegetarian",
                "Vegan",
                "Other"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categories
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spFoodCategory.setAdapter(adapter);

        // Upload food image
        btnUploadImage.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);

            intent.setType("image/*");

            startActivityForResult(
                    Intent.createChooser(intent, "Select Food Image"),
                    100
            );
        });

        // Submit donation
        btnSubmitDonation.setOnClickListener(v -> {

            String foodName = etFoodName.getText().toString().trim();
            String quantity = etQuantity.getText().toString().trim();
            String preparation = etPreparationTime.getText().toString().trim();
            String expiry = etExpiryTime.getText().toString().trim();
            String location = etLocation.getText().toString().trim();
            String description = etDescription.getText().toString().trim();

            String category = spFoodCategory.getSelectedItem().toString();

            if (foodName.isEmpty() || quantity.isEmpty()
                    || preparation.isEmpty() || expiry.isEmpty()
                    || location.isEmpty()) {

                Toast.makeText(this,
                        "Please fill all required fields",
                        Toast.LENGTH_SHORT).show();

            } else if (category.equals("Select Food Category")) {

                Toast.makeText(this,
                        "Please select a food category",
                        Toast.LENGTH_SHORT).show();

            } else if (Integer.parseInt(quantity) <= 0) {

                Toast.makeText(this,
                        "Enter a valid quantity",
                        Toast.LENGTH_SHORT).show();

            } else {

                try {

                    // Get existing saved donations
                    SharedPreferences preferences =
                            getSharedPreferences("FoodConnectData", MODE_PRIVATE);

                    String savedData = preferences.getString("donations", "[]");

                    JSONArray donations = new JSONArray(savedData);

                    // Create a new donation
                    JSONObject donation = new JSONObject();

                    donation.put("foodName", foodName);
                    donation.put("category", category);
                    donation.put("quantity", quantity);
                    donation.put("preparation", preparation);
                    donation.put("expiry", expiry);
                    donation.put("location", location);
                    donation.put("description", description);
                    donation.put("imageUri",
                            imageUri != null ? imageUri.toString() : "");

                    donation.put("status", "Available");

                    // Add donation to the list
                    donations.put(donation);

                    // Save all donations
                    preferences.edit()
                            .putString("donations", donations.toString())
                            .apply();

                    Toast.makeText(this,
                            "Donation saved successfully!",
                            Toast.LENGTH_LONG).show();

                    finish();

                } catch (Exception e) {

                    Toast.makeText(this,
                            "Error saving donation: " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    // Display selected image
    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 100 && resultCode == RESULT_OK
                && data != null) {

            imageUri = data.getData();

            ivFoodImage.setImageURI(imageUri);

            ivFoodImage.setVisibility(ImageView.VISIBLE);
        }
    }
}