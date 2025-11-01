package com.example.rinso.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.example.rinso.R;

public class AddCarActivity extends AppCompatActivity {

    private EditText carMakeInput, carModelInput, carColorInput, carPlateInput;
    private Button addCarButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_car);

        carMakeInput = findViewById(R.id.car_make_input);
        carModelInput = findViewById(R.id.car_model_input);
        carColorInput = findViewById(R.id.car_color_input);
        carPlateInput = findViewById(R.id.car_plate_input);
        addCarButton = findViewById(R.id.add_car_button);

        addCarButton.setOnClickListener(v -> {
            String make = carMakeInput.getText().toString().trim();
            String model = carModelInput.getText().toString().trim();
            String color = carColorInput.getText().toString().trim();
            String plate = carPlateInput.getText().toString().trim();

            if (make.isEmpty() || model.isEmpty() || color.isEmpty() || plate.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // Since we are using a mock backend, we will just show a toast message.
            Toast.makeText(this, "Car added successfully!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}