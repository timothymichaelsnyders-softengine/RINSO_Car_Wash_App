package com.example.rinso.activities;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentResultListener;
import com.example.rinso.R;
import com.example.rinso.data.BookingRepository;
import com.example.rinso.data.RepositoryProvider;
import com.example.rinso.fragments.AddCarFragment;
import com.example.rinso.models.Booking;
import com.example.rinso.models.Car;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class NewBookingActivity extends AppCompatActivity {

    private TextView timeDateInput, carInput, serviceInput;
    private EditText addonsInput;
    private List<Car> carList;
    private BookingRepository bookingRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_booking);

        bookingRepository = RepositoryProvider.getBookingRepository();

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        timeDateInput = findViewById(R.id.time_date_input);
        serviceInput = findViewById(R.id.service_input);
        carInput = findViewById(R.id.car_input);
        addonsInput = findViewById(R.id.addons_input);
        Button bookButton = findViewById(R.id.book_now_button_2);

        carList = (List<Car>) getIntent().getSerializableExtra("car_list");
        if (carList == null) {
            carList = new ArrayList<>();
        }

        getSupportFragmentManager().setFragmentResultListener("addCarRequest", this, new FragmentResultListener() {
            @Override
            public void onFragmentResult(@NonNull String requestKey, @NonNull Bundle bundle) {
                Car newCar = (Car) bundle.getSerializable("new_car");
                if (newCar != null) {
                    if (carList == null) {
                        carList = new ArrayList<>();
                    }
                    carList.add(newCar);
                    carInput.setText(newCar.getMake() + " " + newCar.getModel() + " (" + newCar.getNumberPlate() + ")");
                }
            }
        });

        carInput.setOnClickListener(v -> {
            showCarSelectionDialog();
        });

        serviceInput.setOnClickListener(v -> {
            showServiceSelectionDialog();
        });

        // Setup date and time picker
        timeDateInput.setOnClickListener(v -> {
            final Calendar c = Calendar.getInstance();
            int year = c.get(Calendar.YEAR);
            int month = c.get(Calendar.MONTH);
            int day = c.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                    (view, year1, monthOfYear, dayOfMonth) -> {
                        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                                (view1, hourOfDay, minute) -> {
                                    timeDateInput.setText(dayOfMonth + "-" + (monthOfYear + 1) + "-" + year1 + " " + hourOfDay + ":" + minute);
                                },
                                c.get(Calendar.HOUR_OF_DAY),
                                c.get(Calendar.MINUTE),
                                false);
                        timePickerDialog.show();
                    },
                    year, month, day);
            datePickerDialog.show();
        });

        bookButton.setOnClickListener(v -> {
            if (timeDateInput.getText().toString().isEmpty() || timeDateInput.getText().toString().equals("Select Date and Time")) {
                Toast.makeText(this, "Please select a date and time", Toast.LENGTH_SHORT).show();
                return;
            }
            if (serviceInput.getText().toString().isEmpty() || serviceInput.getText().toString().equals("Select a Service")) {
                Toast.makeText(this, "Please select a service", Toast.LENGTH_SHORT).show();
                return;
            }
            if (carInput.getText().toString().isEmpty() || carInput.getText().toString().equals("Select a Car")) {
                Toast.makeText(this, "Please select a car", Toast.LENGTH_SHORT).show();
                return;
            }

            // Create new Booking object
            Booking newBooking = new Booking(
                    carInput.getText().toString(),
                    serviceInput.getText().toString(),
                    addonsInput.getText().toString(),
                    timeDateInput.getText().toString()
            );

            // Add booking to repository
            bookingRepository.addBooking(newBooking);

            // Proceed with booking
            Toast.makeText(this, "Booking successful!", Toast.LENGTH_SHORT).show();
            setResult(RESULT_OK);
            finish();
        });
    }

    private void showServiceSelectionDialog() {
        String[] services = {"Minute Man", "Splash Savvy", "Date Night", "D.N With Flowers"};

        new AlertDialog.Builder(this)
                .setTitle("Choose a Service")
                .setItems(services, (dialog, which) -> {
                    serviceInput.setText(services[which]);
                })
                .show();
    }

    private void showCarSelectionDialog() {
        if (carList.isEmpty()) {
            new AlertDialog.Builder(this)
                    .setTitle("No Cars Found")
                    .setMessage("You have not added any cars yet. Please add a car to continue.")
                    .setPositiveButton("Add a Car", (dialog, which) -> {
                        AddCarFragment addCarFragment = new AddCarFragment();
                        addCarFragment.show(getSupportFragmentManager(), "add_car_fragment");
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        } else {
            String[] carItems = new String[carList.size()];
            for (int i = 0; i < carList.size(); i++) {
                Car car = carList.get(i);
                carItems[i] = car.getMake() + " " + car.getModel() + " (" + car.getNumberPlate() + ")";
            }

            new AlertDialog.Builder(this)
                    .setTitle("Choose a Car")
                    .setItems(carItems, (dialog, which) -> {
                        carInput.setText(carItems[which]);
                    })
                    .show();
        }
    }
}