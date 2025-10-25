package com.rinso.app.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.rinso.app.R;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView servicesRecyclerView;
    private ServicesAdapter adapter;
    private List<String> servicesList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        servicesRecyclerView = view.findViewById(R.id.services_recycler_view);
        servicesRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        servicesList = new ArrayList<>();
        servicesList.add("Minute Man");
        servicesList.add("Splash Savvy");
        servicesList.add("Date Night");
        servicesList.add("D.N With Flowers");

        adapter = new ServicesAdapter(servicesList);
        servicesRecyclerView.setAdapter(adapter);

        return view;
    }

    private class ServicesAdapter extends RecyclerView.Adapter<ServicesAdapter.ViewHolder> {

        private List<String> services;

        public ServicesAdapter(List<String> services) {
            this.services = services;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.service_list_item, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            String service = services.get(position);
            holder.serviceName.setText(service);
        }

        @Override
        public int getItemCount() {
            return services.size();
        }

        public class ViewHolder extends RecyclerView.ViewHolder {
            public android.widget.TextView serviceName;

            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                serviceName = itemView.findViewById(R.id.service_name);
            }
        }
    }
}