package com.example.foodconnect;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

public class MyDonationsActivity extends AppCompatActivity {

    TextView tvDonationCount, tvNoDonations;
    LinearLayout donationContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_donations);

        tvDonationCount = findViewById(R.id.tvDonationCount);
        tvNoDonations = findViewById(R.id.tvNoDonations);
        donationContainer = findViewById(R.id.donationContainer);

        loadDonations();
    }

    private void loadDonations() {

        SharedPreferences preferences =
                getSharedPreferences("FoodConnectData", MODE_PRIVATE);

        String savedData = preferences.getString("donations", "[]");

        try {

            JSONArray donations = new JSONArray(savedData);

            int total = donations.length();

            tvDonationCount.setText("Total Donations: " + total);

            if (total == 0) {

                tvNoDonations.setVisibility(TextView.VISIBLE);

            } else {

                tvNoDonations.setVisibility(TextView.GONE);

                for (int i = 0; i < total; i++) {

                    JSONObject donation = donations.getJSONObject(i);

                    String foodName = donation.optString("foodName");
                    String category = donation.optString("category");
                    String quantity = donation.optString("quantity");
                    String expiry = donation.optString("expiry");
                    String location = donation.optString("location");
                    String status = donation.optString("status");

                    // Create donation card
                    LinearLayout card = new LinearLayout(this);

                    card.setOrientation(LinearLayout.VERTICAL);
                    card.setPadding(18, 18, 18, 18);
                    card.setBackgroundColor(0xFFE8F5E9);

                    LinearLayout.LayoutParams cardParams =
                            new LinearLayout.LayoutParams(
                                    LinearLayout.LayoutParams.MATCH_PARENT,
                                    LinearLayout.LayoutParams.WRAP_CONTENT
                            );

                    cardParams.setMargins(0, 12, 0, 12);

                    card.setLayoutParams(cardParams);

                    // Food details
                    addText(card, "🍱 " + foodName, 21, true);
                    addText(card, "Category: " + category, 15, false);
                    addText(card, "Quantity: " + quantity + " plates", 15, false);
                    addText(card, "Expiry: " + expiry, 15, false);
                    addText(card, "Location: " + location, 15, false);
                    addText(card, "Status: " + status, 16, true);

                    donationContainer.addView(card);
                }
            }

        } catch (Exception e) {

            tvNoDonations.setVisibility(TextView.VISIBLE);

            tvNoDonations.setText("Unable to load donations.");
        }
    }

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
            textView.setTypeface(null, android.graphics.Typeface.BOLD);
        }

        textView.setPadding(0, 6, 0, 6);

        card.addView(textView);
    }
}