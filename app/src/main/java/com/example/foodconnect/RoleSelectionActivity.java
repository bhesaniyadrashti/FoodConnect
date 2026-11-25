package com.example.foodconnect;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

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
            Toast.makeText(this,
                    "Donor selected",
                    Toast.LENGTH_SHORT).show();
        });

        btnNGO.setOnClickListener(v -> {
            Toast.makeText(this,
                    "NGO selected",
                    Toast.LENGTH_SHORT).show();
        });

        btnReceiver.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Receiver selected",
                    Toast.LENGTH_SHORT).show();
        });
    }
}