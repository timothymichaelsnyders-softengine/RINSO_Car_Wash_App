package com.rinso.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rinso.app.R;
import com.rinso.app.data.Booking;

import java.util.List;

public class ActiveBookingAdapter extends RecyclerView.Adapter<ActiveBookingAdapter.ActiveBookingViewHolder> {

    private List<Booking> activeBookings;

    public ActiveBookingAdapter(List<Booking> activeBookings) {
        this.activeBookings = activeBookings;
    }

    @NonNull
    @Override
    public ActiveBookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_booking_active, parent, false);
        return new ActiveBookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ActiveBookingViewHolder holder, int position) {
        Booking booking = activeBookings.get(position);
        holder.serviceName.setText(booking.getServiceName());
        holder.status.setText("Status: " + booking.getStatus());
        // Handle update button click if needed
    }

    @Override
    public int getItemCount() {
        return activeBookings.size();
    }

    public static class ActiveBookingViewHolder extends RecyclerView.ViewHolder {
        TextView serviceName;
        TextView status;
        Button updateButton;

        public ActiveBookingViewHolder(@NonNull View itemView) {
            super(itemView);
            serviceName = itemView.findViewById(R.id.booking_service);
            status = itemView.findViewById(R.id.booking_status);
            updateButton = itemView.findViewById(R.id.update_button);
        }
    }
}