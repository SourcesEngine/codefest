package com.example.practice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.practice.models.Reservation;

import java.util.List;

public class StaffReservationAdapter extends RecyclerView.Adapter<StaffReservationAdapter.ReservationViewHolder> {

    private final Context context;
    private final List<Reservation> reservationList;
    private final OnReservationUpdateListener listener;

    public interface OnReservationUpdateListener {
        void onUpdateStatusClick(Reservation reservation);
    }

    public StaffReservationAdapter(Context context, List<Reservation> reservationList, OnReservationUpdateListener listener) {
        this.context = context;
        this.reservationList = reservationList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ReservationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_staff_reservation, parent, false);
        return new ReservationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReservationViewHolder holder, int position) {
        Reservation reservation = reservationList.get(position);

        holder.textViewTimeSlot.setText("Time: " + reservation.getTimeSlot());
        
        if (reservation.getStudentName() != null && !reservation.getStudentName().isEmpty()) {
            holder.textViewStudentName.setText("Student: " + reservation.getStudentName());
        } else {
            holder.textViewStudentName.setText("Student ID: " + reservation.getStudentId());
        }

        holder.textViewExpiry.setText(reservation.getExpiryTime());
        holder.textViewStatus.setText("Status: " + reservation.getStatus());

        if ("Pending".equals(reservation.getStatus())) {
            holder.textViewStatus.setTextColor(context.getResources().getColor(android.R.color.holo_orange_dark));
        } else if ("Approved".equals(reservation.getStatus())) {
            holder.textViewStatus.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
        } else if ("Declined".equals(reservation.getStatus())) {
            holder.textViewStatus.setTextColor(context.getResources().getColor(android.R.color.holo_red_dark));
        } else {
            holder.textViewStatus.setTextColor(context.getResources().getColor(android.R.color.darker_gray));
        }

        holder.btnUpdateStatus.setOnClickListener(v -> {
            if (listener != null) {
                listener.onUpdateStatusClick(reservation);
            }
        });
    }

    @Override
    public int getItemCount() {
        return reservationList.size();
    }

    public static class ReservationViewHolder extends RecyclerView.ViewHolder {
        TextView textViewTimeSlot, textViewStudentName, textViewExpiry;
        TextView textViewStatus;
        Button btnUpdateStatus;

        public ReservationViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewTimeSlot = itemView.findViewById(R.id.textViewTimeSlot);
            textViewStudentName = itemView.findViewById(R.id.textViewStudentName);
            textViewExpiry = itemView.findViewById(R.id.textViewExpiry);
            textViewStatus = itemView.findViewById(R.id.textViewStatus);
            btnUpdateStatus = itemView.findViewById(R.id.btnUpdateStatus);
        }
    }
}
