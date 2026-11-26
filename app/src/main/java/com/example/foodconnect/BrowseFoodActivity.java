package com.example.foodconnect;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.content.res.ColorStateList;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

public class BrowseFoodActivity extends AppCompatActivity {

    String userRole = "NGO";
    TextView tvAvailableCount, tvNoFood;
    LinearLayout foodContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_browse_food);

        userRole = getIntent().getStringExtra("USER_ROLE");

        if (userRole == null) {
            userRole = "NGO";
        }

        tvAvailableCount = findViewById(R.id.tvAvailableCount);
        tvNoFood = findViewById(R.id.tvNoFood);
        foodContainer = findViewById(R.id.foodContainer);

        loadAvailableFood();
    }

    private void loadAvailableFood() {

        SharedPreferences preferences =
                getSharedPreferences("FoodConnectData", MODE_PRIVATE);

        String savedDonations =
                preferences.getString("donations", "[]");

        try {
            JSONArray donations = new JSONArray(savedDonations);

            int availableCount = 0;

            for (int i = 0; i < donations.length(); i++) {

                JSONObject donation = donations.getJSONObject(i);

                String status = donation.optString("status", "Available");

                if (!status.equalsIgnoreCase("Available")) {
                    continue;
                }

                availableCount++;

                String foodName = donation.optString("foodName", "Unknown Food");
                String category = donation.optString("category", "Not specified");
                String quantity = donation.optString("quantity", "0");
                String expiry = donation.optString("expiry", "Not specified");
                String location = donation.optString("location", "Not specified");
                String description = donation.optString("description", "No description");

                // Create food card
                LinearLayout card = new LinearLayout(this);
                card.setOrientation(LinearLayout.VERTICAL);
                card.setPadding(25, 25, 25, 25);
                card.setBackgroundColor(0xFFE8F5E9);

                LinearLayout.LayoutParams cardParams =
                        new LinearLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT
                        );

                cardParams.setMargins(0, 10, 0, 10);
                card.setLayoutParams(cardParams);

                // Food details
                addText(card, "🍲 " + foodName, 21, true);
                addText(card, "Category: " + category, 15, false);
                addText(card, "Quantity: " + quantity + " plates", 15, false);
                addText(card, "Expiry: " + expiry, 15, false);
                addText(card, "Location: " + location, 15, false);
                addText(card, "Description: " + description, 15, false);
                addText(card, "Status: " + status, 15, true);

                // Request Food Button
                Button btnRequest = new Button(this);

                btnRequest.setText("REQUEST FOOD");
                btnRequest.setTextColor(0xFFFFFFFF);

                btnRequest.setBackgroundTintList(
                        ColorStateList.valueOf(0xFF168447)
                );

                btnRequest.setOnClickListener(v -> {

                    try {

                        // Use a different variable name to avoid conflicts
                        SharedPreferences requestPreferences =
                                getSharedPreferences(
                                        "FoodConnectData",
                                        MODE_PRIVATE
                                );

                        String savedRequests =
                                requestPreferences.getString("requests", "[]");

                        JSONArray requests = new JSONArray(savedRequests);

                        JSONObject request = new JSONObject();

                        request.put("foodName", foodName);
                        request.put("requester", userRole);
                        request.put("quantity", quantity);
                        request.put("phone", "Not provided");
                        request.put("location", location);
                        request.put("status", "Pending");

                        requests.put(request);

                        requestPreferences.edit()
                                .putString("requests", requests.toString())
                                .apply();

                        Toast.makeText(
                                BrowseFoodActivity.this,
                                "Food request submitted successfully!",
                                Toast.LENGTH_SHORT
                        ).show();

                        btnRequest.setEnabled(false);
                        btnRequest.setText("REQUESTED");

                    } catch (Exception e) {

                        e.printStackTrace();

                        Toast.makeText(
                                BrowseFoodActivity.this,
                                "Unable to submit request!",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });

                card.addView(btnRequest);

                foodContainer.addView(card);
            }

            tvAvailableCount.setText(
                    "Available Donations: " + availableCount
            );

            if (availableCount == 0) {
                tvNoFood.setVisibility(View.VISIBLE);
            } else {
                tvNoFood.setVisibility(View.GONE);
            }

        } catch (Exception e) {

            e.printStackTrace();

            tvNoFood.setVisibility(View.VISIBLE);
            tvNoFood.setText("Unable to load food donations.");
        }
    }

    // Method to create TextViews inside food cards
    private void addText(
            LinearLayout card,
            String text,
            int size,
            boolean bold) {

        TextView textView = new TextView(this);

        textView.setText(text);
        textView.setTextSize(size);
        textView.setTextColor(0xFF222222);

        if (bold) {
            textView.setTypeface(
                    null,
                    android.graphics.Typeface.BOLD
            );
        }

        textView.setPadding(0, 6, 0, 6);

        card.addView(textView);
    }
}