package com.example.foodconnect;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

public class DonationHistoryActivity extends AppCompatActivity {

    TextView tvHistoryCount, tvNoHistory;
    LinearLayout historyContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donation_history);

        tvHistoryCount = findViewById(R.id.tvHistoryCount);
        tvNoHistory = findViewById(R.id.tvNoHistory);
        historyContainer = findViewById(R.id.historyContainer);

        loadDonationHistory();
    }

    private void loadDonationHistory() {

        SharedPreferences preferences =
                getSharedPreferences("FoodConnectData", MODE_PRIVATE);

        String savedDonations = preferences.getString("donations", "[]");

        try {
            JSONArray donations = new JSONArray(savedDonations);

            tvHistoryCount.setText("Total Donations: " + donations.length());

            if (donations.length() == 0) {
                tvNoHistory.setVisibility(TextView.VISIBLE);
                return;
            }

            tvNoHistory.setVisibility(TextView.GONE);

            for (int i = 0; i < donations.length(); i++) {

                JSONObject donation = donations.getJSONObject(i);

                String foodName = donation.optString("foodName", "Unknown Food");
                String category = donation.optString("category", "Not specified");
                String quantity = donation.optString("quantity", "0");
                String expiry = donation.optString("expiry", "Not specified");
                String location = donation.optString("location", "Not specified");
                String status = donation.optString("status", "Available");

                TextView card = new TextView(this);

                card.setText(
                        "🍲 " + foodName +
                                "\nCategory: " + category +
                                "\nQuantity: " + quantity +
                                "\nExpiry: " + expiry +
                                "\nLocation: " + location +
                                "\nStatus: " + status
                );

                card.setTextSize(16);
                card.setTextColor(0xFF222222);
                card.setPadding(25, 25, 25, 25);
                card.setBackgroundColor(0xFFE8F5E9);

                LinearLayout.LayoutParams params =
                        new LinearLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT
                        );

                params.setMargins(0, 10, 0, 10);

                historyContainer.addView(card, params);
            }

        } catch (Exception e) {
            e.printStackTrace();
            tvNoHistory.setVisibility(TextView.VISIBLE);
            tvNoHistory.setText("Unable to load donation history.");
        }
    }
}