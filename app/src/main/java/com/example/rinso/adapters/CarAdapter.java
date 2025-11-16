package com.example.rinso.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rinso.R;
import com.example.rinso.models.Car;

import java.util.List;

public class CarAdapter extends RecyclerView.Adapter<CarAdapter.CarViewHolder> {

    private List<Car> carList;
    private Context context;

    public CarAdapter(Context context, List<Car> carList) {
        this.context = context;
        this.carList = carList;
    }

    @NonNull
    @Override
    public CarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.car_item, parent, false);
        return new CarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarViewHolder holder, int position) {
        Car car = carList.get(position);
        holder.carMakeModel.setText(car.getMake() + " " + car.getModel());
        holder.carNumberPlate.setText(car.getNumberPlate());

        holder.deleteCarButton.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Delete Car")
                    .setMessage("Are you sure you want to delete this car?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        carList.remove(position);
                        notifyDataSetChanged();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return carList.size();
    }

    static class CarViewHolder extends RecyclerView.ViewHolder {
        TextView carMakeModel;
        TextView carNumberPlate;
        TextView deleteCarButton;

        public CarViewHolder(@NonNull View itemView) {
            super(itemView);
            carMakeModel = itemView.findViewById(R.id.car_make_model);
            carNumberPlate = itemView.findViewById(R.id.car_number_plate);
            deleteCarButton = itemView.findViewById(R.id.delete_car_button);
        }
    }
}
