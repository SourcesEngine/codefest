package com.example.practice;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.practice.database.DatabaseHelper;
import com.example.practice.models.Food;

public class AddEditFoodActivity extends AppCompatActivity {

    private EditText etFoodName, etFoodDesc, etFoodPrice;
    private CheckBox cbFoodAvailability;
    private Button btnSaveFood;

    private DatabaseHelper dbHelper;
    private int foodId = -1; // -1 means adding new food

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_food);

        dbHelper = new DatabaseHelper(this);

        etFoodName = findViewById(R.id.etFoodName);
        etFoodDesc = findViewById(R.id.etFoodDesc);
        etFoodPrice = findViewById(R.id.etFoodPrice);
        cbFoodAvailability = findViewById(R.id.cbFoodAvailability);
        btnSaveFood = findViewById(R.id.btnSaveFood);

        // Check if we are editing
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("FOOD_ID")) {
            foodId = intent.getIntExtra("FOOD_ID", -1);
            if (foodId != -1) {
                loadFoodData(foodId);
                btnSaveFood.setText("Update Food");
            }
        }

        btnSaveFood.setOnClickListener(v -> saveFood());
    }

    private void loadFoodData(int id) {
        Food food = dbHelper.getFood(id);
        if (food != null) {
            etFoodName.setText(food.getName());
            etFoodDesc.setText(food.getDescription());
            etFoodPrice.setText(String.valueOf(food.getPrice()));
            cbFoodAvailability.setChecked(food.isAvailable());
        }
    }

    private void saveFood() {
        String name = etFoodName.getText().toString().trim();
        String desc = etFoodDesc.getText().toString().trim();
        String priceStr = etFoodPrice.getText().toString().trim();
        boolean isAvailable = cbFoodAvailability.isChecked();

        if (name.isEmpty() || desc.isEmpty() || priceStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid price", Toast.LENGTH_SHORT).show();
            return;
        }

        Food food = new Food();
        food.setName(name);
        food.setDescription(desc);
        food.setPrice(price);
        food.setAvailability(isAvailable);
        food.setImageUri(""); // Optional for now

        if (foodId == -1) {
            // Add new
            long result = dbHelper.addFood(food);
            if (result != -1) {
                Toast.makeText(this, "Food added successfully", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to add food", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Update
            food.setId(foodId);
            int result = dbHelper.updateFood(food);
            if (result > 0) {
                Toast.makeText(this, "Food updated successfully", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to update food", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
