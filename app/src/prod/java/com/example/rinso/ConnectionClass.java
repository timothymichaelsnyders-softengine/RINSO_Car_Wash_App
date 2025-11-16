package com.example.rinso;

import android.annotation.SuppressLint;
import android.os.StrictMode;
import android.util.Log;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Objects;

public class ConnectionClass {
    protected static final String TAG = "Connection Class"; // Tag for logging
    protected Connection con;
    protected ResultSet rs;

    protected static String db = "rinso";
    protected static String ip = "10.0.2.2"; // for some reason this is the CORRECT IP ADDRESS for workbench!
    // protected static String ip = "127.0.0.1";
    protected  static String port = "3306";
    protected static String username = "root";
    // protected static String password = "123456";
    protected static String password = "M7$qlp455!";

    /*
        Neon.tech Credentianls
        ----------------------
        jdbc:postgresql://ep-weathered-brook-ab7em3r9-pooler.eu-west-2.aws.neon.tech/rinso?user=neondb_owner&password=npg_wQpPIuv1yDO9&sslmode=require&channelBinding=require
     */

    @SuppressLint("NewApi")
    public Connection CONN() {
        Connection conn = null;

        StrictMode.ThreadPolicy tp = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(tp);

        try {
            Class.forName("com.mysql.jdbc.Driver");
            String connectionString = "jdbc:mysql://" + ip + ":" + port + "/" + db;
            conn = DriverManager.getConnection(connectionString, username, password);
        } catch(Exception e) {
            Log.e("ERROR", Objects.requireNonNull(e.getMessage()));
        }

        return conn;
    }

    /**
     * Checks the last ID of users and... (next line)
     * @return next ID number for database use.
     */
    public int autoIncUserID() {
        int lastID = 0;
        try {
            con = CONN();
            PreparedStatement pst = con.prepareStatement("SELECT * FROM users ORDER BY ID DESC LIMIT 1");

            rs = pst.executeQuery();
            StringBuilder bStr = new StringBuilder();

            if(rs.next()) {
                while(rs.next()) {
                    bStr.append(rs.getInt("id"));
                }
                lastID = Integer.parseInt(bStr.toString()) + 1;
            }

        } catch(Exception e) {
            e.printStackTrace();
            Log.e(TAG, "handleRegister: Error inserting into users table.");
        }
        return lastID;
    }

    public int autoIncID(String tableName) {
        int lastID = 0;
        try {
            con = CONN();
            PreparedStatement pst = con.prepareStatement("SELECT * FROM " + tableName + " ORDER BY ID DESC LIMIT 1");

            rs = pst.executeQuery();
            StringBuilder bStr = new StringBuilder();

            if(rs.next()) {
                while(rs.next()) {
                    bStr.append(rs.getInt("id"));
                }
                lastID = Integer.parseInt(bStr.toString()) + 1;
            }

        } catch(Exception e) {
            e.printStackTrace();
            Log.e(TAG, "handleRegister: Error inserting into bookings table.");
        }
        return lastID;
    }

    public boolean getUser(PreparedStatement p) {
        boolean result = false;
        try {
            con = CONN();
            // PreparedStatement pst = con.prepareStatement("SELECT * FROM users WHERE contact_number LIKE \"%" + mobileNumber + "\" ORDER BY id LIMIT 1");
            PreparedStatement pst = p;
            rs = pst.executeQuery();
            StringBuilder bStr = new StringBuilder();

            return true ? rs.next() : false;

        } catch(Exception e) {
            e.printStackTrace();
            Log.e(TAG, "handleRegister: Error inserting into users table.");
        }
        return result;
    }

}
