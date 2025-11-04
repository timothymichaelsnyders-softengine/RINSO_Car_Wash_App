package com.example.rinso.activities;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.example.rinso.R;
import com.example.rinso.models.Car;
import android.content.Intent;

public class AddCarActivity extends AppCompatActivity {

    private EditText carMakeInput, carModelInput, carColorInput, carPlateInput;
    private Button addCarButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_car);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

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

            if (make.isEmpty() || model.isEmpty() || plate.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            Car newCar = new Car(make, model, color, plate);
            Intent resultIntent = new Intent();
            resultIntent.putExtra("new_car", newCar);
            android.util.Log.d("AddCarActivity", "Sending new car: " + newCar.getMake() + " " + newCar.getModel());
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}