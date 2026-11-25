package com.example.foodconnect;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

public class NGORequestHistoryActivity extends AppCompatActivity {

    TextView tvNGOHistoryCount, tvNoNGOHistory;
    LinearLayout ngoHistoryContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ngo_request_history);

        tvNGOHistoryCount = findViewById(R.id.tvNGOHistoryCount);
        tvNoNGOHistory = findViewById(R.id.tvNoNGOHistory);
        ngoHistoryContainer = findViewById(R.id.ngoHistoryContainer);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadRequestHistory();
    }

    private void loadRequestHistory() {

        ngoHistoryContainer.removeAllViews();

        SharedPreferences preferences =
                getSharedPreferences("FoodConnectData", MODE_PRIVATE);

        String data = preferences.getString("requests", "[]");

        try {
            JSONArray requestsArray = new JSONArray(data);

            int historyCount = 0;

            for (int i = 0; i < requestsArray.length(); i++) {

                JSONObject request = requestsArray.getJSONObject(i);

                String status = request.optString("status", "Pending");

                if (status.equalsIgnoreCase("Accepted")
                        || status.equalsIgnoreCase("Rejected")) {

                    historyCount++;

                    String foodName = request.optString("foodName", "Food");
                    String quantity = request.optString("quantity", "Not specified");
                    String location = request.optString("location", "Not specified");
                    String requester = request.optString("requester", "NGO");

                    LinearLayout card = new LinearLayout(this);
                    card.setOrientation(LinearLayout.VERTICAL);
                    card.setPadding(20, 20, 20, 20);
                    card.setBackgroundColor(0xFFE8F5E9);

                    LinearLayout.LayoutParams params =
                            new LinearLayout.LayoutParams(
                                    LinearLayout.LayoutParams.MATCH_PARENT,
                                    LinearLayout.LayoutParams.WRAP_CONTENT
                            );

                    params.setMargins(0, 10, 0, 15);
                    card.setLayoutParams(params);

                    addText(card, "Food: " + foodName);
                    addText(card, "Requester: " + requester);
                    addText(card, "Quantity: " + quantity);
                    addText(card, "Location: " + location);
                    addText(card, "Final Status: " + status);

                    ngoHistoryContainer.addView(card);
                }
            }

            tvNGOHistoryCount.setText(
                    "Total Processed Requests: " + historyCount
            );

            if (historyCount == 0) {
                tvNoNGOHistory.setVisibility(View.VISIBLE);
            } else {
                tvNoNGOHistory.setVisibility(View.GONE);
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