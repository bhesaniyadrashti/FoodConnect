package com.example.foodconnect;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class RoleSelectionActivity extends AppCompatActivity {

    Button btnDonor, btnNGO, btnReceiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        btnDonor = findViewById(R.id.btnDonor);
        btnNGO = findViewById(R.id.btnNGO);
        btnReceiver = findViewById(R.id.btnReceiver);

        btnDonor.setOnClickListener(v -> {

            Intent intent = new Intent(
                    RoleSelectionActivity.this,
                    DonorDashboardActivity.class
            );

            startActivity(intent);
        });

        btnNGO.setOnClickListener(v -> {
            Intent intent = new Intent(
                    RoleSelectionActivity.this,
                    NGODashboardActivity.class
            );
            startActivity(intent);
        });

        btnReceiver.setOnClickListener(v -> {
            Intent intent = new Intent(
                    RoleSelectionActivity.this,
                    ReceiverDashboardActivity.class
            );
            startActivity(intent);
        });
    }
}