package com.example.practice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.practice.models.Order;

import java.util.List;

public class StaffOrderAdapter extends RecyclerView.Adapter<StaffOrderAdapter.OrderViewHolder> {

    private final Context context;
    private final List<Order> orderList;
    private final OnOrderUpdateListener listener;

    public interface OnOrderUpdateListener {
        void onUpdateStatusClick(Order order);
    }

    public StaffOrderAdapter(Context context, List<Order> orderList, OnOrderUpdateListener listener) {
        this.context = context;
        this.orderList = orderList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_staff_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orderList.get(position);

        holder.textViewOrderId.setText("Order #" + order.getId());
        
        // Display student name if available, else just student ID
        if (order.getStudentName() != null && !order.getStudentName().isEmpty()) {
            holder.textViewStudentName.setText("Student: " + order.getStudentName());
        } else {
            holder.textViewStudentName.setText("Student ID: " + order.getStudentId());
        }

        holder.textViewTimestamp.setText(order.getTimestamp());
        holder.textViewTotalCost.setText(String.format("₱ %.2f", order.getTotalCost()));
        holder.textViewPaymentMethod.setText(order.getPaymentMethod());
        
        holder.textViewStatus.setText("Status: " + order.getStatus());

        // Change text color based on status
        if ("Processing".equals(order.getStatus())) {
            holder.textViewStatus.setTextColor(context.getResources().getColor(android.R.color.holo_orange_dark));
        } else if ("Ready for Pickup".equals(order.getStatus())) {
            holder.textViewStatus.setTextColor(context.getResources().getColor(android.R.color.holo_blue_dark));
        } else if ("Completed".equals(order.getStatus())) {
            holder.textViewStatus.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
        } else {
            holder.textViewStatus.setTextColor(context.getResources().getColor(android.R.color.darker_gray));
        }

        holder.btnUpdateStatus.setOnClickListener(v -> {
            if (listener != null) {
                listener.onUpdateStatusClick(order);
            }
        });
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView textViewOrderId, textViewStudentName, textViewTimestamp;
        TextView textViewTotalCost, textViewPaymentMethod, textViewStatus;
        Button btnUpdateStatus;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewOrderId = itemView.findViewById(R.id.textViewOrderId);
            textViewStudentName = itemView.findViewById(R.id.textViewStudentName);
            textViewTimestamp = itemView.findViewById(R.id.textViewTimestamp);
            textViewTotalCost = itemView.findViewById(R.id.textViewTotalCost);
            textViewPaymentMethod = itemView.findViewById(R.id.textViewPaymentMethod);
            textViewStatus = itemView.findViewById(R.id.textViewStatus);
            btnUpdateStatus = itemView.findViewById(R.id.btnUpdateStatus);
        }
    }
}
