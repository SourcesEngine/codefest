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

import com.example.practice.models.Food;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentFoodAdapter extends ArrayAdapter<Food> {

    private Context mContext;
    private int mResource;
    private Map<Integer, Integer> quantityMap = new HashMap<>(); // FoodID -> Quantity
    private CartUpdateListener listener;

    public interface CartUpdateListener {
        void onCartUpdated(Food food, int quantity);
    }

    public StudentFoodAdapter(@NonNull Context context, int resource, @NonNull List<Food> objects, CartUpdateListener listener) {
        super(context, resource, objects);
        mContext = context;
        mResource = resource;
        this.listener = listener;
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
            TextView tvStudentFoodName = convertView.findViewById(R.id.tvStudentFoodName);
            TextView tvStudentFoodPrice = convertView.findViewById(R.id.tvStudentFoodPrice);
            TextView tvQuantity = convertView.findViewById(R.id.tvQuantity);
            Button btnMinus = convertView.findViewById(R.id.btnMinus);
            Button btnPlus = convertView.findViewById(R.id.btnPlus);

            tvStudentFoodName.setText(food.getName());
            tvStudentFoodPrice.setText(String.format("$%.2f", food.getPrice()));

            // Restore state if scrolling
            int currentQty = quantityMap.containsKey(food.getId()) ? quantityMap.get(food.getId()) : 0;
            tvQuantity.setText(String.valueOf(currentQty));

            btnPlus.setOnClickListener(v -> {
                int qty = quantityMap.containsKey(food.getId()) ? quantityMap.get(food.getId()) : 0;
                qty++;
                quantityMap.put(food.getId(), qty);
                tvQuantity.setText(String.valueOf(qty));
                if (listener != null) listener.onCartUpdated(food, qty);
            });

            btnMinus.setOnClickListener(v -> {
                int qty = quantityMap.containsKey(food.getId()) ? quantityMap.get(food.getId()) : 0;
                if (qty > 0) {
                    qty--;
                    quantityMap.put(food.getId(), qty);
                    tvQuantity.setText(String.valueOf(qty));
                    if (listener != null) listener.onCartUpdated(food, qty);
                }
            });

            Button btnLeaveReview = convertView.findViewById(R.id.btnLeaveReview);
            if (btnLeaveReview != null) {
                btnLeaveReview.setOnClickListener(v -> {
                    android.content.Intent intent = new android.content.Intent(mContext, LeaveFeedbackActivity.class);
                    intent.putExtra("FOOD_ID", food.getId());
                    intent.putExtra("FOOD_NAME", food.getName());
                    mContext.startActivity(intent);
                });
            }
        }

        return convertView;
    }
}
