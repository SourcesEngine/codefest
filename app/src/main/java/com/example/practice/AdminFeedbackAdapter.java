package com.example.practice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.practice.models.Feedback;

import java.util.List;

public class AdminFeedbackAdapter extends RecyclerView.Adapter<AdminFeedbackAdapter.FeedbackViewHolder> {

    private final Context context;
    private final List<Feedback> feedbackList;
    private final OnFeedbackModerateListener listener;

    public interface OnFeedbackModerateListener {
        void onModerateClick(Feedback feedback);
    }

    public AdminFeedbackAdapter(Context context, List<Feedback> feedbackList, OnFeedbackModerateListener listener) {
        this.context = context;
        this.feedbackList = feedbackList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public FeedbackViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_admin_feedback, parent, false);
        return new FeedbackViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FeedbackViewHolder holder, int position) {
        Feedback feedback = feedbackList.get(position);

        holder.textViewFoodName.setText("Food: " + (feedback.getFoodName() != null ? feedback.getFoodName() : "Unknown"));
        holder.textViewStudentName.setText("Student: " + (feedback.getStudentName() != null ? feedback.getStudentName() : "ID " + feedback.getStudentId()));
        
        holder.ratingBarReview.setRating(feedback.getRating());
        
        if (feedback.getComment() != null && !feedback.getComment().trim().isEmpty()) {
            holder.textViewComment.setText(feedback.getComment());
            holder.textViewComment.setVisibility(View.VISIBLE);
        } else {
            holder.textViewComment.setVisibility(View.GONE);
        }

        holder.textViewStatus.setText("Status: " + feedback.getModerationStatus());

        if ("Pending".equals(feedback.getModerationStatus())) {
            holder.textViewStatus.setTextColor(context.getResources().getColor(android.R.color.holo_orange_dark));
        } else if ("Approved".equals(feedback.getModerationStatus())) {
            holder.textViewStatus.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
        } else if ("Flagged".equals(feedback.getModerationStatus())) {
            holder.textViewStatus.setTextColor(context.getResources().getColor(android.R.color.holo_red_dark));
        } else if ("Deleted".equals(feedback.getModerationStatus())) {
            holder.textViewStatus.setTextColor(context.getResources().getColor(android.R.color.darker_gray));
        }

        holder.btnModerate.setOnClickListener(v -> {
            if (listener != null) {
                listener.onModerateClick(feedback);
            }
        });
    }

    @Override
    public int getItemCount() {
        return feedbackList.size();
    }

    public static class FeedbackViewHolder extends RecyclerView.ViewHolder {
        TextView textViewFoodName, textViewStudentName, textViewComment, textViewStatus;
        RatingBar ratingBarReview;
        Button btnModerate;

        public FeedbackViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewFoodName = itemView.findViewById(R.id.textViewFoodName);
            textViewStudentName = itemView.findViewById(R.id.textViewStudentName);
            textViewComment = itemView.findViewById(R.id.textViewComment);
            textViewStatus = itemView.findViewById(R.id.textViewStatus);
            ratingBarReview = itemView.findViewById(R.id.ratingBarReview);
            btnModerate = itemView.findViewById(R.id.btnModerate);
        }
    }
}
