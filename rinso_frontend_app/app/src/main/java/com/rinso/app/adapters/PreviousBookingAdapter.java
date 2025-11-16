package com.rinso.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rinso.app.R;
import com.rinso.app.data.Booking;

import java.util.List;

public class PreviousBookingAdapter extends RecyclerView.Adapter<PreviousBookingAdapter.PreviousBookingViewHolder> {

    private List<Booking> previousBookings;

    public PreviousBookingAdapter(List<Booking> previousBookings) {
        this.previousBookings = previousBookings;
    }

    @NonNull
    @Override
    public PreviousBookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_booking_previous, parent, false);
        return new PreviousBookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PreviousBookingViewHolder holder, int position) {
        Booking booking = previousBookings.get(position);
        holder.serviceName.setText(booking.getServiceName());
    }

    @Override
    public int getItemCount() {
        return previousBookings.size();
    }

    public static class PreviousBookingViewHolder extends RecyclerView.ViewHolder {
        TextView serviceName;

        public PreviousBookingViewHolder(@NonNull View itemView) {
            super(itemView);
            serviceName = itemView.findViewById(R.id.booking_service);
        }
    }
}