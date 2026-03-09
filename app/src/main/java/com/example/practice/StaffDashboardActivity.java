package com.example.practice;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.practice.database.DatabaseHelper;
import com.example.practice.models.Order;

import java.util.List;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import com.example.practice.models.Reservation;
import java.util.ArrayList;

public class StaffDashboardActivity extends AppCompatActivity {

    private RecyclerView recyclerViewOrders;
    private RecyclerView recyclerViewReservations;
    private Button btnViewOrders, btnViewReservations;
    private Spinner spinnerOrderFilter, spinnerReservationFilter;

    private StaffOrderAdapter orderAdapter;
    private StaffReservationAdapter reservationAdapter;

    private List<Order> orderList;
    private List<Reservation> reservationList;
    private List<Order> filteredOrderList = new ArrayList<>();
    private List<Reservation> filteredReservationList = new ArrayList<>();
    
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_staff_dashboard);

        dbHelper = new DatabaseHelper(this);

        recyclerViewOrders = findViewById(R.id.recyclerViewOrders);
        recyclerViewOrders.setLayoutManager(new LinearLayoutManager(this));

        recyclerViewReservations = findViewById(R.id.recyclerViewReservations);
        recyclerViewReservations.setLayoutManager(new LinearLayoutManager(this));

        btnViewOrders = findViewById(R.id.btnViewOrders);
        btnViewReservations = findViewById(R.id.btnViewReservations);
        spinnerOrderFilter = findViewById(R.id.spinnerOrderFilter);
        spinnerReservationFilter = findViewById(R.id.spinnerReservationFilter);

        setupFilters();

        btnViewOrders.setOnClickListener(v -> {
            recyclerViewOrders.setVisibility(View.VISIBLE);
            recyclerViewReservations.setVisibility(View.GONE);
            spinnerOrderFilter.setVisibility(View.VISIBLE);
            spinnerReservationFilter.setVisibility(View.GONE);
            btnViewOrders.setBackgroundTintList(getResources().getColorStateList(android.R.color.holo_purple));
            btnViewReservations.setBackgroundTintList(getResources().getColorStateList(android.R.color.darker_gray));
            loadOrders();
        });

        btnViewReservations.setOnClickListener(v -> {
            recyclerViewOrders.setVisibility(View.GONE);
            recyclerViewReservations.setVisibility(View.VISIBLE);
            spinnerOrderFilter.setVisibility(View.GONE);
            spinnerReservationFilter.setVisibility(View.VISIBLE);
            btnViewReservations.setBackgroundTintList(getResources().getColorStateList(android.R.color.holo_purple));
            btnViewOrders.setBackgroundTintList(getResources().getColorStateList(android.R.color.darker_gray));
            loadReservations();
        });

        // Load initially
        loadOrders();
    }

    private void setupFilters() {
        // Order Filter
        String[] orderFilters = {"All Statuses", "Processing", "Ready for Pickup", "Completed"};
        ArrayAdapter<String> orderSpinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, orderFilters);
        orderSpinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerOrderFilter.setAdapter(orderSpinnerAdapter);

        spinnerOrderFilter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filterOrders();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Reservation Filter
        String[] resFilters = {"All Statuses", "Pending", "Approved", "Declined"};
        ArrayAdapter<String> resSpinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, resFilters);
        resSpinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerReservationFilter.setAdapter(resSpinnerAdapter);

        spinnerReservationFilter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filterReservations();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void loadOrders() {
        orderList = dbHelper.getAllOrders();
        filteredOrderList.clear();
        filteredOrderList.addAll(orderList);
        
        orderAdapter = new StaffOrderAdapter(this, filteredOrderList, order -> {
            showUpdateStatusDialog(order);
        });
        recyclerViewOrders.setAdapter(orderAdapter);
        filterOrders();
    }

    private void loadReservations() {
        reservationList = dbHelper.getAllReservations();
        filteredReservationList.clear();
        filteredReservationList.addAll(reservationList);
        
        reservationAdapter = new StaffReservationAdapter(this, filteredReservationList, reservation -> {
            showUpdateReservationDialog(reservation);
        });
        recyclerViewReservations.setAdapter(reservationAdapter);
        filterReservations();
    }

    private void filterOrders() {
        if (orderList == null) return;
        
        String selectedStatus = spinnerOrderFilter.getSelectedItem().toString();
        filteredOrderList.clear();
        
        if (selectedStatus.equals("All Statuses")) {
            filteredOrderList.addAll(orderList);
        } else {
            for (Order order : orderList) {
                if (order.getStatus().equals(selectedStatus)) {
                    filteredOrderList.add(order);
                }
            }
        }
        
        if (orderAdapter != null) {
            orderAdapter.notifyDataSetChanged();
        }
    }

    private void filterReservations() {
        if (reservationList == null) return;
        
        String selectedStatus = spinnerReservationFilter.getSelectedItem().toString();
        filteredReservationList.clear();
        
        if (selectedStatus.equals("All Statuses")) {
            filteredReservationList.addAll(reservationList);
        } else {
            for (Reservation res : reservationList) {
                if (res.getStatus().equals(selectedStatus)) {
                    filteredReservationList.add(res);
                }
            }
        }
        
        if (reservationAdapter != null) {
            reservationAdapter.notifyDataSetChanged();
        }
    }

    private void showUpdateStatusDialog(Order order) {
        String[] statuses = {"Processing", "Ready for Pickup", "Completed"};
        
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Update Order Status");
        
        builder.setItems(statuses, (dialog, which) -> {
            String newStatus = statuses[which];
            if (!newStatus.equals(order.getStatus())) {
                dbHelper.updateOrderStatus(order.getId(), newStatus);
                Toast.makeText(StaffDashboardActivity.this, "Status updated to " + newStatus, Toast.LENGTH_SHORT).show();
                loadOrders(); // Refresh list
            }
        });
        
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showUpdateReservationDialog(Reservation reservation) {
        String[] statuses = {"Approved", "Declined"};
        
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Update Reservation Status");
        
        builder.setItems(statuses, (dialog, which) -> {
            String newStatus = statuses[which];
            if (!newStatus.equals(reservation.getStatus())) {
                dbHelper.updateReservationStatus(reservation.getId(), newStatus);
                Toast.makeText(StaffDashboardActivity.this, "Reservation updated to " + newStatus, Toast.LENGTH_SHORT).show();
                loadReservations(); // Refresh list
            }
        });
        
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}
