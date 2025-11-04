package com.example.rinso.data;

import android.content.Context;

import com.example.rinso.db.DatabaseHelper;
import com.example.rinso.models.User;

public class UserRepository {

    private static UserRepository instance;
    private DatabaseHelper db;

    private UserRepository(Context context) {
        db = new DatabaseHelper(context);
    }

    public static synchronized UserRepository getInstance(Context context) {
        if (instance == null) {
            instance = new UserRepository(context.getApplicationContext());
        }
        return instance;
    }

    public boolean addUser(String fullName, String phone, String password) {
        return db.addUser(fullName, phone, password);
    }

    public boolean checkUserExists(String phone) {
        return db.checkUserExists(phone);
    }

    public User getUser(String phone) {
        return db.getUser(phone);
    }
}