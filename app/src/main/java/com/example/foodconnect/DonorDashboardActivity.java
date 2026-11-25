package com.example.foodconnect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DonorDashboardActivity extends AppCompatActivity {

    Button btnAddFood, btnMyDonations;
    Button btnDonationRequests, btnDonationHistory;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donor_dashboard);

        btnAddFood = findViewById(R.id.btnAddFood);
        btnMyDonations = findViewById(R.id.btnMyDonations);
        btnDonationRequests = findViewById(R.id.btnDonationRequests);
        btnDonationHistory = findViewById(R.id.btnDonationHistory);
        btnLogout = findViewById(R.id.btnLogout);

        btnAddFood.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DonorDashboardActivity.this,
                    AddFoodActivity.class
            );

            startActivity(intent);
        });

        btnMyDonations.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DonorDashboardActivity.this,
                    MyDonationsActivity.class
            );

            startActivity(intent);
        });

        btnDonationRequests.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DonorDashboardActivity.this,
                    DonationRequestsActivity.class
            );

            startActivity(intent);
        });

        btnDonationHistory.setOnClickListener(v -> {
            Intent intent = new Intent(DonorDashboardActivity.this,
                    DonationHistoryActivity.class);
            startActivity(intent);
        });
        btnLogout.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DonorDashboardActivity.this,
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