package com.example.nuordersingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Locale;

public class ShareOrder extends AppCompatActivity {

    TextView txtCustomerName, txtOrderItems, txtTotal;
    Button btnShare, btnBack;
    private double totalAmount = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_share_order);

        txtCustomerName = findViewById(R.id.txtCustomerName);
        txtOrderItems = findViewById(R.id.txtOrderItems);
        txtTotal = findViewById(R.id.txtTotal);
        btnShare = findViewById(R.id.btnShare);
        btnBack = findViewById(R.id.btnBack);

        String receivedUsername = getIntent().getStringExtra("username");
        final String username = (receivedUsername == null || receivedUsername.trim().isEmpty())
                ? "Guest"
                : receivedUsername;
        ArrayList<String> receivedItems = getIntent().getStringArrayListExtra("selectedItems");
        final ArrayList<String> selectedItems = (receivedItems != null) ? receivedItems : new ArrayList<>();
        txtCustomerName.setText("Customer: " + username);

        // Display items and compute total from each item's "₱" price tag
        ArrayList<String> formattedDisplayItems = new ArrayList<>();
        totalAmount = 0.0;

        for (String item : selectedItems) {
            formattedDisplayItems.add("• " + item);
            totalAmount += extractPrice(item);
        }

        txtOrderItems.setText(TextUtils.join("\n", formattedDisplayItems));
        txtTotal.setText(String.format(Locale.getDefault(), "Total: ₱%.2f", totalAmount));

        btnShare.setOnClickListener(v -> {
            String orderMessage = "NU Ordering System - Order Summary\n"
                    + "Customer: " + username + "\n\n"
                    + "Order:\n" + TextUtils.join("\n", formattedDisplayItems) + "\n\n"
                    + String.format(Locale.getDefault(), "Total Price: ₱%.2f", totalAmount);

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, orderMessage);
            startActivity(Intent.createChooser(shareIntent, "Share Order"));
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private double extractPrice(String itemText) {
        int pesoIndex = itemText.indexOf("₱");
        if (pesoIndex != -1 && pesoIndex + 1 < itemText.length()) {
            try {
                String priceStr = itemText.substring(pesoIndex + 1).trim();
                return Double.parseDouble(priceStr);
            } catch (NumberFormatException ignored) {
                return 0.0;
            }
        }
        return 0.0;
    }
}