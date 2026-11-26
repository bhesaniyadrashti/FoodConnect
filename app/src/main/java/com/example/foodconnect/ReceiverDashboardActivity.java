package com.example.foodconnect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ReceiverDashboardActivity extends AppCompatActivity {

    Button btnReceiverBrowseFood;
    Button btnReceiverMyRequests;
    Button btnReceiverHistory;
    Button btnReceiverLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receiver_dashboard);

        btnReceiverBrowseFood = findViewById(R.id.btnReceiverBrowseFood);
        btnReceiverMyRequests = findViewById(R.id.btnReceiverMyRequests);
        btnReceiverHistory = findViewById(R.id.btnReceiverHistory);
        btnReceiverLogout = findViewById(R.id.btnReceiverLogout);

        // Browse Available Food
        btnReceiverBrowseFood.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ReceiverDashboardActivity.this,
                    BrowseFoodActivity.class
            );

            intent.putExtra("USER_ROLE", "Receiver");

            startActivity(intent);
        });

        // My Requests
        btnReceiverMyRequests.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ReceiverDashboardActivity.this,
                    MyRequestsActivity.class
            );

            intent.putExtra("USER_ROLE", "Receiver");

            startActivity(intent);
        });

        // Request History
        btnReceiverHistory.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ReceiverDashboardActivity.this,
                    NGORequestHistoryActivity.class
            );
            startActivity(intent);
        });

        // Logout
        btnReceiverLogout.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ReceiverDashboardActivity.this,
                    MainActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_NEW_TASK
            );

            startActivity(intent);
            finish();
        });
    }
}