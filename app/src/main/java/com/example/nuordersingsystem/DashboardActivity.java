package com.example.nuordersingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DashboardActivity extends AppCompatActivity {
    TextView txtWelcome, txtTotal;
    CheckBox cbBurger, cbFries, cbIcedTea;
    Button btnShare;

    private static final double PRICE_BURGER = 65.00;
    private static final double PRICE_FRIES = 45.00;
    private static final double PRICE_ICED_TEA = 35.00;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dashboard);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtWelcome = findViewById(R.id.txtWelcome);
        txtTotal = findViewById(R.id.txtTotal);
        cbBurger = findViewById(R.id.cbBurger);
        cbFries = findViewById(R.id.cbFries);
        cbIcedTea = findViewById(R.id.cbIcedTea);
        btnShare = findViewById(R.id.btnShare);

        String receivedUsername = getIntent().getStringExtra("username");
        final String username = (receivedUsername == null || receivedUsername.trim().isEmpty())
                ? "Guest"
                : receivedUsername;

        txtWelcome.setText("Welcome, " + username + "!");

        CompoundButton.OnCheckedChangeListener totalListener = (buttonView, isChecked) -> updateTotal();
        cbBurger.setOnCheckedChangeListener(totalListener);
        cbFries.setOnCheckedChangeListener(totalListener);
        cbIcedTea.setOnCheckedChangeListener(totalListener);

        btnShare.setOnClickListener(v -> {
            List<String> selectedItems = new ArrayList<>();
            double total = 0.0;

            if (cbBurger.isChecked()) {
                selectedItems.add("Burger (₱65.00)");
                total += PRICE_BURGER;
            }
            if (cbFries.isChecked()) {
                selectedItems.add("Fries (₱45.00)");
                total += PRICE_FRIES;
            }
            if (cbIcedTea.isChecked()) {
                selectedItems.add("Iced Tea (₱35.00)");
                total += PRICE_ICED_TEA;
            }

            if (selectedItems.isEmpty()) {
                Toast.makeText(DashboardActivity.this, "Please select at least one food item!", Toast.LENGTH_SHORT).show();
                return;
            }

            String orderMessage = "NU Ordering System - Order Summary\n"
                    + "Customer: " + username + "\n"
                    + "Order: " + TextUtils.join(", ", selectedItems) + "\n"
                    + String.format(Locale.getDefault(), "Total Price: ₱%.2f", total);

            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, orderMessage);
            startActivity(Intent.createChooser(share, "Share Order"));
        });
    }

    private void updateTotal() {
        double total = 0.0;
        if (cbBurger.isChecked()) total += PRICE_BURGER;
        if (cbFries.isChecked()) total += PRICE_FRIES;
        if (cbIcedTea.isChecked()) total += PRICE_ICED_TEA;

        txtTotal.setText(String.format(Locale.getDefault(), "Total: ₱%.2f", total));
    }
}