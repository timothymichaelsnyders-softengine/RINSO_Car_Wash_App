package com.example.rinso.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.rinso.models.Car;
import com.example.rinso.models.User;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "Rinso.db";
    public static final int DATABASE_VERSION = 2;
    public static final String USERS_TABLE_NAME = "users";
    public static final String CARS_TABLE_NAME = "cars";
    public static final String COL_1 = "ID";
    public static final String COL_2 = "FULL_NAME";
    public static final String COL_3 = "PHONE_NUMBER";
    public static final String COL_4 = "PASSWORD";

    public static final String CARS_COL_1 = "ID";
    public static final String CARS_COL_2 = "USER_PHONE";
    public static final String CARS_COL_3 = "MAKE";
    public static final String CARS_COL_4 = "MODEL";
    public static final String CARS_COL_5 = "COLOR";
    public static final String CARS_COL_6 = "NUMBER_PLATE";

    public DatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUsersTable = "CREATE TABLE " + USERS_TABLE_NAME + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                " FULL_NAME TEXT, PHONE_NUMBER TEXT UNIQUE, PASSWORD TEXT)";
        db.execSQL(createUsersTable);

        String createCarsTable = "CREATE TABLE " + CARS_TABLE_NAME + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                " USER_PHONE TEXT, MAKE TEXT, MODEL TEXT, COLOR TEXT, NUMBER_PLATE TEXT)";
        db.execSQL(createCarsTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + USERS_TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + CARS_TABLE_NAME);
        onCreate(db);
    }

    public boolean addUser(String fullName, String phone, String password) {
        if (checkUserExists(phone)) {
            return false; // User already exists
        }
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_2, fullName);
        contentValues.put(COL_3, phone);
        contentValues.put(COL_4, password);

        long result = db.insert(USERS_TABLE_NAME, null, contentValues);
        return result != -1; // Returns true if insert is successful
    }

    public boolean checkUserExists(String phone) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = { COL_1 };
        String selection = COL_3 + " = ?";
        String[] selectionArgs = { phone };
        Cursor cursor = db.query(USERS_TABLE_NAME, columns, selection, selectionArgs, null, null, null);
        int count = cursor.getCount();
        cursor.close();
        return count > 0;
    }

    public boolean checkUser(String phone, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = { COL_1 };
        String selection = COL_3 + " = ?" + " AND " + COL_4 + " = ?";
        String[] selectionArgs = { phone, password };
        Cursor cursor = db.query(USERS_TABLE_NAME, columns, selection, selectionArgs, null, null, null);
        int count = cursor.getCount();
        cursor.close();
        return count > 0;
    }

    public com.example.rinso.models.User getUser(String phone) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(USERS_TABLE_NAME, new String[]{COL_2, COL_3}, COL_3 + " = ?",
                new String[]{phone}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_2));
            String phoneNumber = cursor.getString(cursor.getColumnIndexOrThrow(COL_3));
            cursor.close();
            return new com.example.rinso.models.User(name, phoneNumber);
        }
        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    public boolean updateUser(String originalPhone, String newName, String newPhone, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_2, newName);
        contentValues.put(COL_3, newPhone);
        // Only update password if a new one is provided
        if (newPassword != null && !newPassword.isEmpty()) {
            contentValues.put(COL_4, newPassword);
        }

        int result = db.update(USERS_TABLE_NAME, contentValues, COL_3 + " = ?", new String[]{originalPhone});
        return result > 0;
    }

    public boolean addCar(String userPhone, String make, String model, String color, String numberPlate) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(CARS_COL_2, userPhone);
        contentValues.put(CARS_COL_3, make);
        contentValues.put(CARS_COL_4, model);
        contentValues.put(CARS_COL_5, color);
        contentValues.put(CARS_COL_6, numberPlate);

        long result = db.insert(CARS_TABLE_NAME, null, contentValues);
        return result != -1;
    }

    public List<Car> getCars(String userPhone) {
        List<Car> carList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        if (db == null) {
            return carList; // Return empty list if db is not available
        }
        Cursor cursor = db.query(CARS_TABLE_NAME, new String[]{CARS_COL_3, CARS_COL_4, CARS_COL_5, CARS_COL_6}, CARS_COL_2 + " = ?",
                new String[]{userPhone}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String make = cursor.getString(cursor.getColumnIndexOrThrow(CARS_COL_3));
                String model = cursor.getString(cursor.getColumnIndexOrThrow(CARS_COL_4));
                String color = cursor.getString(cursor.getColumnIndexOrThrow(CARS_COL_5));
                String numberPlate = cursor.getString(cursor.getColumnIndexOrThrow(CARS_COL_6));
                carList.add(new Car(make, model, color, numberPlate));
            } while (cursor.moveToNext());
            cursor.close();
        }

        return carList;
    }
}
