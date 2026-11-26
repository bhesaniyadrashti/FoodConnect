package com.example.foodconnect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NGODashboardActivity extends AppCompatActivity {

    Button btnBrowseFood, btnMyRequests, btnNGOHistory, btnNGOLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ngo_dashboard);

        btnBrowseFood = findViewById(R.id.btnBrowseFood);
        btnMyRequests = findViewById(R.id.btnMyRequests);
        btnNGOHistory = findViewById(R.id.btnNGOHistory);
        btnNGOLogout = findViewById(R.id.btnNGOLogout);

        btnBrowseFood.setOnClickListener(v -> {
            Intent intent = new Intent(
                    NGODashboardActivity.this,
                    BrowseFoodActivity.class
            );

            intent.putExtra("USER_ROLE", "NGO");

            startActivity(intent);
        });

        btnMyRequests.setOnClickListener(v -> {
            Intent intent = new Intent(
                    NGODashboardActivity.this,
                    MyRequestsActivity.class
            );

            intent.putExtra("USER_ROLE", "NGO");

            startActivity(intent);
        });

        btnNGOHistory.setOnClickListener(v -> {
            Intent intent = new Intent(
                    NGODashboardActivity.this,
                    NGORequestHistoryActivity.class
            );
            startActivity(intent);
        });

        btnNGOLogout.setOnClickListener(v -> {
            Intent intent = new Intent(
                    NGODashboardActivity.this,
                    MainActivity.class
            );
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP |
                    Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}