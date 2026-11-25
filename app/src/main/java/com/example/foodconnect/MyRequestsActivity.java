package com.example.foodconnect;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

public class MyRequestsActivity extends AppCompatActivity {

    TextView tvMyRequestCount, tvNoMyRequests;
    LinearLayout myRequestsContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_requests);

        tvMyRequestCount = findViewById(R.id.tvMyRequestCount);
        tvNoMyRequests = findViewById(R.id.tvNoMyRequests);
        myRequestsContainer = findViewById(R.id.myRequestsContainer);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadMyRequests();
    }

    private void loadMyRequests() {

        myRequestsContainer.removeAllViews();

        SharedPreferences preferences =
                getSharedPreferences("FoodConnectData", MODE_PRIVATE);

        String data = preferences.getString("requests", "[]");

        try {
            JSONArray requestsArray = new JSONArray(data);

            int totalRequests = requestsArray.length();

            tvMyRequestCount.setText("Total Requests: " + totalRequests);

            if (totalRequests == 0) {
                tvNoMyRequests.setVisibility(View.VISIBLE);
                return;
            } else {
                tvNoMyRequests.setVisibility(View.GONE);
            }

            for (int i = 0; i < requestsArray.length(); i++) {

                JSONObject request = requestsArray.getJSONObject(i);

                String foodName = request.optString("foodName", "Food");
                String requester = request.optString("requester", "NGO");
                String quantity = request.optString("quantity", "Not specified");
                String location = request.optString("location", "Not specified");
                String status = request.optString("status", "Pending");

                LinearLayout card = new LinearLayout(this);
                card.setOrientation(LinearLayout.VERTICAL);
                card.setPadding(20, 20, 20, 20);
                card.setBackgroundColor(0xFFE8F5E9);

                LinearLayout.LayoutParams cardParams =
                        new LinearLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT
                        );

                cardParams.setMargins(0, 10, 0, 15);
                card.setLayoutParams(cardParams);

                addText(card, "Food: " + foodName);
                addText(card, "Requester: " + requester);
                addText(card, "Quantity: " + quantity);
                addText(card, "Location: " + location);
                addText(card, "Status: " + status);

                myRequestsContainer.addView(card);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addText(LinearLayout card, String text) {

        TextView textView = new TextView(this);

        textView.setText(text);
        textView.setTextSize(16);
        textView.setTextColor(0xFF222222);
        textView.setPadding(5, 8, 5, 8);

        card.addView(textView);
    }
}