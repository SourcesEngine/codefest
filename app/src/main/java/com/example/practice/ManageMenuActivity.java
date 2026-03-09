package com.example.practice;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ManageMenuActivity extends AppCompatActivity {

    private Button btnAddFood, btnBack;
    private android.widget.ListView lvFoods;
    private com.example.practice.database.DatabaseHelper dbHelper;
    private FoodAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_menu);

        dbHelper = new com.example.practice.database.DatabaseHelper(this);
        lvFoods = findViewById(R.id.lvFoods);
        btnAddFood = findViewById(R.id.btnAddFood);
        btnBack = findViewById(R.id.btnBack);

        btnAddFood.setOnClickListener(v -> {
            startActivity(new Intent(ManageMenuActivity.this, AddEditFoodActivity.class));
        });

        btnBack.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFoods();
    }

    private void loadFoods() {
        java.util.List<com.example.practice.models.Food> foods = dbHelper.getAllFoods();
        adapter = new FoodAdapter(this, R.layout.item_food, foods);
        lvFoods.setAdapter(adapter);
    }
}
