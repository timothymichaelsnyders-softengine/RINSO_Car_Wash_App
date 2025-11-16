package com.example.rinso.data;

import android.content.Context;

import com.example.rinso.db.DatabaseHelper;
import com.example.rinso.models.Car;

import java.util.List;

public class CarRepository {

    private static CarRepository instance;
    private DatabaseHelper db;

    private CarRepository(Context context) {
        db = new DatabaseHelper(context);
    }

    public static synchronized CarRepository getInstance(Context context) {
        if (instance == null) {
            instance = new CarRepository(context.getApplicationContext());
        }
        return instance;
    }

    public boolean addCar(String userPhone, String make, String model, String color, String numberPlate) {
        return db.addCar(userPhone, make, model, color, numberPlate);
    }

    public List<Car> getCars(String userPhone) {
        return db.getCars(userPhone);
    }
}