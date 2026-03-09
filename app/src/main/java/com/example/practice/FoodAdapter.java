package com.example.practice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.practice.database.DatabaseHelper;
import com.example.practice.models.Food;

import java.util.List;

public class FoodAdapter extends ArrayAdapter<Food> {

    private Context mContext;
    private int mResource;
    private DatabaseHelper dbHelper;

    public FoodAdapter(@NonNull Context context, int resource, @NonNull List<Food> objects) {
        super(context, resource, objects);
        mContext = context;
        mResource = resource;
        dbHelper = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(mContext);
            convertView = inflater.inflate(mResource, parent, false);
        }

        Food food = getItem(position);

        if (food != null) {
            TextView tvFoodName = convertView.findViewById(R.id.tvFoodName);
            TextView tvFoodPrice = convertView.findViewById(R.id.tvFoodPrice);
            TextView tvFoodAvail = convertView.findViewById(R.id.tvFoodAvail);
            Button btnEdit = convertView.findViewById(R.id.btnEditFood);
            Button btnDelete = convertView.findViewById(R.id.btnDeleteFood);

            tvFoodName.setText(food.getName());
            tvFoodPrice.setText(String.format("$%.2f", food.getPrice()));
            tvFoodAvail.setText(food.isAvailable() ? "Available" : "Not Available");

            btnDelete.setOnClickListener(v -> {
                dbHelper.deleteFood(food.getId());
                remove(food);
                notifyDataSetChanged();
            });

            // Pass the ID to edit safely
            btnEdit.setOnClickListener(v -> {
                android.content.Intent intent = new android.content.Intent(mContext, AddEditFoodActivity.class);
                intent.putExtra("FOOD_ID", food.getId());
                mContext.startActivity(intent);
            });
        }

        return convertView;
    }
}
