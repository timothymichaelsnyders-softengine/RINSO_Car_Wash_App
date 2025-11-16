package com.example.rinso.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import com.example.rinso.R;
import com.example.rinso.models.Car;

public class AddCarFragment extends DialogFragment {

    private EditText carMakeInput, carModelInput, carColorInput, carPlateInput;
    private Button addCarButton;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_add_car, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        carMakeInput = view.findViewById(R.id.car_make_input);
        carModelInput = view.findViewById(R.id.car_model_input);
        carColorInput = view.findViewById(R.id.car_color_input);
        carPlateInput = view.findViewById(R.id.car_plate_input);
        addCarButton = view.findViewById(R.id.add_car_button);

        addCarButton.setOnClickListener(v -> {
            String make = carMakeInput.getText().toString().trim();
            String model = carModelInput.getText().toString().trim();
            String color = carColorInput.getText().toString().trim();
            String plate = carPlateInput.getText().toString().trim();

            if (make.isEmpty() || model.isEmpty() || plate.isEmpty()) {
                Toast.makeText(getContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            Car newCar = new Car(make, model, color, plate);

            Bundle result = new Bundle();
            result.putSerializable("new_car", newCar);
            getParentFragmentManager().setFragmentResult("addCarRequest", result);

            getParentFragmentManager().popBackStack();
        });
    }
}
