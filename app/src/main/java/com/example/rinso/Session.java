package com.example.rinso;

import android.content.Context;
import android.content.SharedPreferences;

public class Session {

    SharedPreferences prefs;
    SharedPreferences.Editor editor;
    Context ctx;

    public Session(Context ctx) {
        this.ctx = ctx;
        prefs = ctx.getSharedPreferences("myapp", Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    /**
     * Method to set 'login status' as a session variable throughout project - helps for continuous sessions if app closes.
     * @param loggedin
     */
    public void setLoggedIn(boolean loggedin) {
        editor.putBoolean("loggedInmode", loggedin);
        editor.commit();
    }

    /**
     * Get the login status from session variable/sharedPreferences
     * @return loginStatus
     */
    public boolean loggedin() {
        return prefs.getBoolean("loggedInmode", false);
    }

    /**
     * Method to set UserName as a session variable throughout project
     * @param name
     */
    public void setUsername(String name) {
        editor.putString("userName", name);
        editor.commit();
    }

    /**
     * Get the user's name from session variable/sharedPreferences
     * @return name
     */
    public String getUserName() {
        return prefs.getString("userName", "");
    }


    public void setPassword(String password) {
        editor.putString("password", password);
        editor.commit();
    }

    public String getPassword() {
        return prefs.getString("password", "");
    }

    public void setPhoneNumber(String phone) {
        editor.putString("phone", phone);
        editor.commit();
    }

    public String getPhoneNumber() {
        return prefs.getString("phone", "");
    }

    public void setUserId(int id) {
        editor.putInt("id", id);
        editor.commit();
    }

    public int getUserId() {
        return prefs.getInt("id", 0);
    }

    public void setAdminStatus(int adminStatus) {
        editor.putInt("adminStatus", adminStatus);
        editor.commit();
    }

    public int getAdminStatus() {
        return prefs.getInt("adminStatus", 0);
    }


}
