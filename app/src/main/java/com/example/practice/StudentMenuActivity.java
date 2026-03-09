package com.example.practice;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.practice.database.DatabaseHelper;
import com.example.practice.models.Food;
import com.example.practice.models.OrderItem;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class StudentMenuActivity extends AppCompatActivity implements StudentFoodAdapter.CartUpdateListener {

    private ListView lvStudentFoods;
    private TextView tvTotalCost;
    private Button btnCheckout;
    private EditText etSearchFood;
    private Spinner spinnerPriceFilter;

    private DatabaseHelper dbHelper;
    private StudentFoodAdapter adapter;
    private List<Food> availableFoods;
    private List<Food> filteredFoods = new ArrayList<>();
    private List<OrderItem> cartItems = new ArrayList<>();
    private double currentTotal = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_menu);

        dbHelper = new DatabaseHelper(this);

        lvStudentFoods = findViewById(R.id.lvStudentFoods);
        tvTotalCost = findViewById(R.id.tvTotalCost);
        btnCheckout = findViewById(R.id.btnCheckout);
        etSearchFood = findViewById(R.id.etSearchFood);
        spinnerPriceFilter = findViewById(R.id.spinnerPriceFilter);

        setupFilters();
        loadMenu();

        btnCheckout.setOnClickListener(v -> {
            if (currentTotal == 0.0 || cartItems.isEmpty()) {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show();
                return;
            }
            
            Intent intent = new Intent(StudentMenuActivity.this, CheckoutActivity.class);
            intent.putExtra("TOTAL_COST", currentTotal);
            intent.putExtra("CART_ITEMS", (Serializable) cartItems);
            startActivity(intent);
        });
    }

    private void setupFilters() {
        // Setup Spinner
        String[] priceOptions = {"All Prices", "Under $5", "Under $10", "Under $20"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, priceOptions);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPriceFilter.setAdapter(spinnerAdapter);

        spinnerPriceFilter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filterMenu();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // Setup Search
        etSearchFood.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterMenu();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void loadMenu() {
        availableFoods = dbHelper.getAvailableFoods();
        filteredFoods.clear();
        filteredFoods.addAll(availableFoods);
        
        adapter = new StudentFoodAdapter(this, R.layout.item_student_food, filteredFoods, this);
        lvStudentFoods.setAdapter(adapter);
    }

    private void filterMenu() {
        if (availableFoods == null) return;
        
        filteredFoods.clear();
        String query = etSearchFood.getText().toString().toLowerCase().trim();
        int selectedPricePos = spinnerPriceFilter.getSelectedItemPosition();
        
        double maxPrice = Double.MAX_VALUE;
        if (selectedPricePos == 1) maxPrice = 5.0;
        else if (selectedPricePos == 2) maxPrice = 10.0;
        else if (selectedPricePos == 3) maxPrice = 20.0;

        for (Food food : availableFoods) {
            boolean matchesName = food.getName().toLowerCase().contains(query);
            boolean matchesPrice = food.getPrice() <= maxPrice;

            if (matchesName && matchesPrice) {
                filteredFoods.add(food);
            }
        }
        
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override
    public void onCartUpdated(Food food, int quantity) {
        // Find existing item in cart
        OrderItem existingItem = null;
        for (OrderItem item : cartItems) {
            if (item.getFoodId() == food.getId()) {
                existingItem = item;
                break;
            }
        }

        if (quantity > 0) {
            if (existingItem != null) {
                // Update quantity and subtotal
                existingItem.setQuantity(quantity);
                existingItem.setSubtotal(food.getPrice() * quantity);
            } else {
                // Add new item to cart
                OrderItem newItem = new OrderItem();
                newItem.setFoodId(food.getId());
                newItem.setQuantity(quantity);
                newItem.setSubtotal(food.getPrice() * quantity);
                cartItems.add(newItem);
            }
        } else {
            // Remove item from cart if quantity is 0
            if (existingItem != null) {
                cartItems.remove(existingItem);
            }
        }

        recalculateTotal();
    }

    private void recalculateTotal() {
        currentTotal = 0.0;
        for (OrderItem item : cartItems) {
            currentTotal += item.getSubtotal();
        }
        tvTotalCost.setText(String.format("$%.2f", currentTotal));
    }
}
