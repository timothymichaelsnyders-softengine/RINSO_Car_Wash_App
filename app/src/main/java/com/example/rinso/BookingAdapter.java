package com.example.rinso;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rinso.interfaces.BookingRecyclerViewInterface;
import com.example.rinso.interfaces.HomeRecyclerViewInterface;
import com.example.rinso.model.Booking;

import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    private final List<Booking> bookingList;
    private final BookingRecyclerViewInterface bookingRecyclerViewInterface;

    public BookingAdapter(List<Booking> bookingList, BookingRecyclerViewInterface bookingRecyclerViewInterface) {
        this.bookingList = bookingList;
        this.bookingRecyclerViewInterface = bookingRecyclerViewInterface;
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.booking_list_item, parent, false);
        return new BookingViewHolder(itemView, bookingRecyclerViewInterface);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        Booking booking = bookingList.get(position);
        holder.serviceName.setText(booking.getServiceName());
        holder.status.setText(booking.getStatus());
        holder.date.setText(booking.getDate());
    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    }

    public static class BookingViewHolder extends RecyclerView.ViewHolder {
        public TextView serviceName;
        public TextView status;
        public TextView date;

        public BookingViewHolder(View view, BookingRecyclerViewInterface bookingRecyclerViewInterface) {
            super(view);
            serviceName = view.findViewById(R.id.booking_service_name);
            status = view.findViewById(R.id.booking_status);
            date = view.findViewById(R.id.booking_date);

            // here we need to attach an onClickListener to our itemView.
            view.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v) {
                    // check if recyclerViewInterface is not null
                    if( bookingRecyclerViewInterface != null ) {
                        // grab the position from our adapter
                        int position = getAdapterPosition();

                        if( position != RecyclerView.NO_POSITION ) {
                            bookingRecyclerViewInterface.onItemClick(position);
                        }
                    }
                }
            });
        }
    }
}
