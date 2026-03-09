package com.example.practice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.practice.models.Reservation;

import java.util.List;

public class StudentReservationAdapter extends RecyclerView.Adapter<StudentReservationAdapter.ReservationViewHolder> {

    private final Context context;
    private final List<Reservation> reservationList;

    public StudentReservationAdapter(Context context, List<Reservation> reservationList) {
        this.context = context;
        this.reservationList = reservationList;
    }

    @NonNull
    @Override
    public ReservationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_student_reservation, parent, false);
        return new ReservationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReservationViewHolder holder, int position) {
        Reservation reservation = reservationList.get(position);

        holder.textViewTimeSlot.setText(reservation.getTimeSlot());
        holder.textViewExpiry.setText("Expires: " + reservation.getExpiryTime());
        holder.textViewStatus.setText("Status: " + reservation.getStatus());

        // Set colors based on status
        if ("Pending".equals(reservation.getStatus())) {
            holder.textViewStatus.setTextColor(context.getResources().getColor(android.R.color.holo_orange_dark));
        } else if ("Approved".equals(reservation.getStatus())) {
            holder.textViewStatus.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
        } else if ("Declined".equals(reservation.getStatus())) {
            holder.textViewStatus.setTextColor(context.getResources().getColor(android.R.color.holo_red_dark));
        }
    }

    @Override
    public int getItemCount() {
        return reservationList.size();
    }

    public static class ReservationViewHolder extends RecyclerView.ViewHolder {
        TextView textViewTimeSlot, textViewExpiry, textViewStatus;

        public ReservationViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewTimeSlot = itemView.findViewById(R.id.textViewTimeSlot);
            textViewExpiry = itemView.findViewById(R.id.textViewExpiry);
            textViewStatus = itemView.findViewById(R.id.textViewStatus);
        }
    }
}
