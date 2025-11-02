package com.example.rinso;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rinso.interfaces.HomeRecyclerViewInterface;
import com.example.rinso.model.Service;

import java.util.ArrayList;
import java.util.List;

public class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.ServiceViewHolder> {

    private final ArrayList<Service> serviceList; // now we have all of our data in our recyclerView Adapter!
    private final HomeRecyclerViewInterface homeRecyclerViewInterface;

    public ServiceAdapter(ArrayList<Service> serviceList, HomeRecyclerViewInterface homeRecyclerViewInterface) {
        this.serviceList = serviceList;
        this.homeRecyclerViewInterface = homeRecyclerViewInterface;
    }

    @NonNull
    @Override
    public ServiceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
         View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.service_list_item, parent, false);
        return new ServiceViewHolder(itemView, homeRecyclerViewInterface);
    }

    @Override
    public void onBindViewHolder(@NonNull ServiceViewHolder holder, int position) {
        Service service = serviceList.get(position);
//        holder.serviceName.setText(service.getName());
         holder.serviceName.setText(service.getName() + "\nR" + service.getPrice());
    }

    @Override
    public int getItemCount() {
        return serviceList.size();
    }

    public static class ServiceViewHolder extends RecyclerView.ViewHolder {
        public TextView serviceName;

        public ServiceViewHolder(@NonNull View view, HomeRecyclerViewInterface homeRecyclerViewInterface) {
            super(view);
            serviceName = view.findViewById(R.id.service_name);

            // here we need to attach an onClickListener to our itemView.
            view.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v) {
                    // check if recyclerViewInterface is not null
                    if( homeRecyclerViewInterface != null ) {
                        // grab the position from our adapter
                        int position = getAdapterPosition();

                        if( position != RecyclerView.NO_POSITION ) {
                            homeRecyclerViewInterface.onItemClick(position);
                        }
                    }
                }
            });
        }
    }
}
