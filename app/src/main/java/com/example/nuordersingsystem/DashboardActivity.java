package com.example.nuordersingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {
    TextView txtWelcome;
    CheckBox cbEspresso, cbCappuccino, cbIcedCafeLatte, cbIcedCarMach, cbMatchaLatte, cbHojicha, cbIcedMatchaLatte, cbIcedHojichaLatte;
    Button btnClear, btnView, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dashboard);

        txtWelcome = findViewById(R.id.txtWelcome);
        cbEspresso = findViewById(R.id.cbEspresso);
        cbCappuccino = findViewById(R.id.cbCappuccino);
        cbIcedCafeLatte = findViewById(R.id.cbIcedCafeLatte);
        cbIcedCarMach = findViewById(R.id.cbIcedCarMach);
        cbMatchaLatte = findViewById(R.id.cbMatchaLatte);
        cbHojicha = findViewById(R.id.cbHojicha);
        cbIcedMatchaLatte = findViewById(R.id.cbIcedMatchaLatte);
        cbIcedHojichaLatte = findViewById(R.id.cbIcedHojichaLatte);
        btnClear = findViewById(R.id.btnClear);
        btnView = findViewById(R.id.btnView);
        btnLogout = findViewById(R.id.btnLogout);

        String receivedUsername = getIntent().getStringExtra("username");
        final String username = (receivedUsername == null || receivedUsername.trim().isEmpty())
                ? "Guest"
                : receivedUsername;

        txtWelcome.setText("Welcome, " + username + "!");

        btnClear.setOnClickListener(view -> clearSelections());

        btnView.setOnClickListener(view -> {
            ArrayList<String> selectedItems = getSelectedItems();

            if (selectedItems.isEmpty()) {
                Toast.makeText(DashboardActivity.this, "Please select at least one item!", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(DashboardActivity.this, ShareOrder.class);
            intent.putExtra("username", username);
            intent.putStringArrayListExtra("selectedItems", selectedItems);
            startActivity(intent);
        });

        btnLogout.setOnClickListener(view -> {
            Toast.makeText(DashboardActivity.this, "Logged out successfully", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    private ArrayList<String> getSelectedItems() {
        ArrayList<String> selectedItems = new ArrayList<>();

        if (cbEspresso.isChecked()) selectedItems.add("Espresso - ₱80");
        if (cbCappuccino.isChecked()) selectedItems.add("Cappuccino - ₱120");
        if (cbIcedCafeLatte.isChecked()) selectedItems.add("Iced Cafe Latte - ₱135");
        if (cbIcedCarMach.isChecked()) selectedItems.add("Iced Caramel Macchiato - ₱135");
        if (cbMatchaLatte.isChecked()) selectedItems.add("Matcha Latte - ₱170");
        if (cbHojicha.isChecked()) selectedItems.add("Hojicha - ₱165");
        if (cbIcedMatchaLatte.isChecked()) selectedItems.add("Iced Matcha Latte - ₱190");
        if (cbIcedHojichaLatte.isChecked()) selectedItems.add("Iced Hojicha Latte - ₱185");

        return selectedItems;
    }

    private void clearSelections() {
        cbEspresso.setChecked(false);
        cbCappuccino.setChecked(false);
        cbIcedCafeLatte.setChecked(false);
        cbIcedCarMach.setChecked(false);
        cbMatchaLatte.setChecked(false);
        cbHojicha.setChecked(false);
        cbIcedMatchaLatte.setChecked(false);
        cbIcedHojichaLatte.setChecked(false);
    }
}