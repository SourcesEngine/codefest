package com.example.practice;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.practice.database.DatabaseHelper;
import com.example.practice.models.Order;
import com.example.practice.models.OrderItem;

import java.util.List;

public class CheckoutActivity extends AppCompatActivity {

    private TextView tvCheckoutTotal;
    private RadioGroup rgPaymentMethod;
    private RadioButton rbCash, rbEWallet;
    private Button btnPlaceOrder, btnCancelOrder;

    private DatabaseHelper dbHelper;
    private double totalCost = 0.0;
    private List<OrderItem> cartItems;
    private int currentUserId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        dbHelper = new DatabaseHelper(this);

        tvCheckoutTotal = findViewById(R.id.tvCheckoutTotal);
        rgPaymentMethod = findViewById(R.id.rgPaymentMethod);
        rbCash = findViewById(R.id.rbCash);
        rbEWallet = findViewById(R.id.rbEWallet);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);
        btnCancelOrder = findViewById(R.id.btnCancelOrder);

        // Get User ID from SharedPreferences
        SharedPreferences prefs = getSharedPreferences("CanteenAppPrefs", Context.MODE_PRIVATE);
        currentUserId = prefs.getInt("USER_ID", -1);

        // Extract intent data
        Intent intent = getIntent();
        if (intent != null) {
            totalCost = intent.getDoubleExtra("TOTAL_COST", 0.0);
            cartItems = (List<OrderItem>) intent.getSerializableExtra("CART_ITEMS");
            tvCheckoutTotal.setText(String.format("Total Amount: $%.2f", totalCost));
        }

        btnCancelOrder.setOnClickListener(v -> finish());

        btnPlaceOrder.setOnClickListener(v -> processOrder());
    }

    private void processOrder() {
        if (currentUserId == -1) {
            Toast.makeText(this, "User not logged in!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (cartItems == null || cartItems.isEmpty()) {
            Toast.makeText(this, "Cart is empty!", Toast.LENGTH_SHORT).show();
            return;
        }

        String paymentMethod = "Cash";
        if (rgPaymentMethod.getCheckedRadioButtonId() == R.id.rbEWallet) {
            paymentMethod = "E-wallet";
        }

        Order order = new Order();
        order.setStudentId(currentUserId);
        order.setTotalCost(totalCost);
        order.setPaymentMethod(paymentMethod);
        order.setStatus("Processing"); // Initial status

        long orderId = dbHelper.placeOrder(order, cartItems);

        if (orderId != -1) {
            Toast.makeText(this, "Order placed successfully!", Toast.LENGTH_LONG).show();
            // Go back to the dashboard, clearing the menu stack
            Intent intent = new Intent(CheckoutActivity.this, StudentDashboardActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        } else {
            // Reaches here if balance is insufficient
            Toast.makeText(this, "Failed to place order. Check E-wallet balance.", Toast.LENGTH_LONG).show();
        }
    }
}
