 package com.example.foodconnect;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

public class DonationRequestsActivity extends AppCompatActivity {

    TextView tvRequestCount, tvNoRequests;
    LinearLayout requestContainer;

    SharedPreferences preferences;
    JSONArray requests;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donation_requests);

        tvRequestCount = findViewById(R.id.tvRequestCount);
        tvNoRequests = findViewById(R.id.tvNoRequests);
        requestContainer = findViewById(R.id.requestContainer);

        preferences = getSharedPreferences(
                "FoodConnectData", MODE_PRIVATE);

        loadRequests();
    }

    private void loadRequests() {

        requestContainer.removeAllViews();

        try {
            String savedData = preferences.getString("requests", "[]");
            requests = new JSONArray(savedData);

            int total = requests.length();

            tvRequestCount.setText("Total Requests: " + total);

            if (total == 0) {
                tvNoRequests.setVisibility(View.VISIBLE);
                return;
            }

            tvNoRequests.setVisibility(View.GONE);

            for (int i = 0; i < total; i++) {

                final int position = i;

                JSONObject request = requests.getJSONObject(i);

                String foodName = request.optString("foodName");
                String requester = request.optString("requester");
                String quantity = request.optString("quantity");
                String phone = request.optString("phone");
                String location = request.optString("location");
                String status = request.optString("status", "Pending");

                LinearLayout card = new LinearLayout(this);
                card.setOrientation(LinearLayout.VERTICAL);
                card.setPadding(20, 20, 20, 20);
                card.setBackgroundColor(0xFFE8F5E9);

                LinearLayout.LayoutParams params =
                        new LinearLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT
                        );

                params.setMargins(0, 15, 0, 15);
                card.setLayoutParams(params);

                addText(card, "🍱 " + foodName, 21, true);
                addText(card, "Requester: " + requester, 15, false);
                addText(card, "Quantity: " + quantity, 15, false);
                addText(card, "Phone: " + phone, 15, false);
                addText(card, "Location: " + location, 15, false);
                addText(card, "Status: " + status, 16, true);

                if (status.equals("Pending")) {

                    Button btnAccept = new Button(this);
                    btnAccept.setText("ACCEPT REQUEST");

                    btnAccept.setBackgroundTintList(
                            android.content.res.ColorStateList.valueOf(
                                    0xFF168447));

                    btnAccept.setTextColor(0xFFFFFFFF);

                    Button btnReject = new Button(this);
                    btnReject.setText("REJECT REQUEST");

                    btnReject.setBackgroundTintList(
                            android.content.res.ColorStateList.valueOf(
                                    0xFFD32F2F));

                    btnReject.setTextColor(0xFFFFFFFF);

                    card.addView(btnAccept);
                    card.addView(btnReject);

                    btnAccept.setOnClickListener(v -> {
                        updateStatus(position, "Accepted");
                    });

                    btnReject.setOnClickListener(v -> {
                        updateStatus(position, "Rejected");
                    });
                }

                requestContainer.addView(card);
            }

        } catch (Exception e) {

            tvNoRequests.setVisibility(View.VISIBLE);
            tvNoRequests.setText("Unable to load requests.");
        }
    }

    private void updateStatus(int position, String status) {

        try {

            JSONObject selectedRequest = requests.getJSONObject(position);

            // Handle rejection
            if (status.equals("Rejected")) {

                if (!selectedRequest.optString("status", "Pending")
                        .equals("Pending")) {
                    Toast.makeText(this,
                            "This request is no longer pending.",
                            Toast.LENGTH_SHORT).show();
                    loadRequests();
                    return;
                }

                selectedRequest.put("status", "Rejected");

                preferences.edit()
                        .putString("requests", requests.toString())
                        .apply();

                Toast.makeText(this,
                        "Request Rejected successfully!",
                        Toast.LENGTH_SHORT).show();

                loadRequests();
                return;
            }

            // Handle acceptance
            String donationId = selectedRequest.optString("donationId", "");

            if (donationId.isEmpty()) {

                Toast.makeText(this,
                        "This is an older request. Please create a new request.",
                        Toast.LENGTH_LONG).show();

                return;
            }

            if (!selectedRequest.optString("status", "Pending")
                    .equals("Pending")) {

                Toast.makeText(this,
                        "This request is no longer pending.",
                        Toast.LENGTH_SHORT).show();

                loadRequests();
                return;
            }

            // Load donations
            String donationData = preferences.getString("donations", "[]");
            JSONArray donations = new JSONArray(donationData);

            boolean donationFound = false;

            // Find the matching donation
            for (int i = 0; i < donations.length(); i++) {

                JSONObject donation = donations.getJSONObject(i);

                String savedDonationId =
                        donation.optString("donationId", "");

                if (savedDonationId.equals(donationId)) {

                    String donationStatus =
                            donation.optString("status", "Available");

                    if (!donationStatus.equals("Available")) {

                        Toast.makeText(this,
                                "This food is already accepted or unavailable.",
                                Toast.LENGTH_LONG).show();

                        loadRequests();
                        return;
                    }

                    // Mark donation as Accepted
                    donation.put("status", "Accepted");

                    donationFound = true;
                    break;
                }
            }

            if (!donationFound) {

                Toast.makeText(this,
                        "Donation not found. Please check again.",
                        Toast.LENGTH_LONG).show();

                return;
            }

            // Accept selected request
            selectedRequest.put("status", "Accepted");

            // Cancel all other pending requests for this donation
            for (int i = 0; i < requests.length(); i++) {

                JSONObject otherRequest = requests.getJSONObject(i);

                String otherDonationId =
                        otherRequest.optString("donationId", "");

                String otherStatus =
                        otherRequest.optString("status", "Pending");

                if (otherDonationId.equals(donationId)
                        && otherStatus.equals("Pending")
                        && i != position) {

                    otherRequest.put("status", "Cancelled");
                }
            }

            // Save donations and requests
            preferences.edit()
                    .putString("donations", donations.toString())
                    .putString("requests", requests.toString())
                    .apply();

            Toast.makeText(this,
                    "Request Accepted! Other requests cancelled.",
                    Toast.LENGTH_LONG).show();

            loadRequests();

        } catch (Exception e) {

            Toast.makeText(this,
                    "Unable to update request: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();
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
        textView.setPadding(0, 6, 0, 6);

        if (bold) {
            textView.setTypeface(null, Typeface.BOLD);
        }

        card.addView(textView);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadRequests();
    }
}
