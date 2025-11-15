package com.example.rinso;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class LoginActivity extends AppCompatActivity {
    private static final String TAG = "LoginActivity"; // Tag for logging

    private EditText phoneInput, passwordInput;

    // Declare some variables:
    private ConnectionClass connectionClass;
    private Connection con;
    private ResultSet rs;
    private String name, str;
    private Session session;
    private PreparedStatement pst;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        connectionClass = new ConnectionClass();
        connect();
        session = new Session(this); // create a session

        phoneInput = findViewById(R.id.phone_number_input);
        passwordInput = findViewById(R.id.password_input);
        Button loginButton = findViewById(R.id.login_button);
        TextView registerPrompt = findViewById(R.id.register_prompt_text);

        loginButton.setOnClickListener(v -> handleLogin());

        // Make "Register Now!!" clickable
        String promptText = getString(R.string.don_t_have_an_account_register_now);
        SpannableString spannableString = new SpannableString(promptText);
        ClickableSpan clickableSpan = new ClickableSpan() {
            @Override
            public void onClick(@NonNull View widget) {
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
            }

            @Override
            public void updateDrawState(@NonNull TextPaint ds) {
                super.updateDrawState(ds);
                ds.setUnderlineText(false); // No underline
                ds.setColor(getResources().getColor(R.color.yellow)); // Set color to yellow
            }
        };

        int startIndex = promptText.indexOf("Register Now!!");
        int endIndex = startIndex + "Register Now!!".length();
        spannableString.setSpan(clickableSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        registerPrompt.setText(spannableString);
        registerPrompt.setMovementMethod(LinkMovementMethod.getInstance());

        // Session handling
        if( session.loggedin() ) {
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
            finish();
        }
    }

    private void handleLogin() {
        String phone = phoneInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();

        if (phone.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if( !Utilities.isValidSouthAfricanPhoneNumber(phone) ) {
            Log.w(TAG, "handleRegister: Invalid phone number.");
            Toast.makeText(this, "Please enter a valid South African mobile number.", Toast.LENGTH_SHORT).show();
            return;
        }

        // TODO: Replace with API call to the backend for user authentication
        boolean isValid = login(phone, password);

        if (isValid) {
            // Set session
            session.setLoggedIn(true);

            session.setPhoneNumber(phone);
            session.setPassword(password);

            // Login successful
            Toast.makeText(this, "Welcome!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(intent);
            finish(); // Finish LoginActivity so user can't go back
        } else {
            // Login failed
            Toast.makeText(this, "Invalid credentials. Please try again.", Toast.LENGTH_SHORT).show();
        }
    }

    public void connect() {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        executorService.execute(() -> {
            try {
                con = connectionClass.CONN();
                if( con == null ) {
                    str = "Error in connection with MySQL Server!";
                } else {
                    str = "Connected with MySQL Server!";
                }
            } catch(Exception e) {
                throw new RuntimeException();
            }

            runOnUiThread(() -> {
                try{
                    Thread.sleep(1000);
                } catch(InterruptedException e) {
                    e.printStackTrace();
                }
                Toast.makeText(this, str, Toast.LENGTH_SHORT).show();

            });
        });
    }


    /*
    private boolean login(String mobileNumber) {
        boolean result = false;
        try {
            con = connectionClass.CONN();
            PreparedStatement pst = con.prepareStatement("SELECT * FROM users WHERE contact_number LIKE \"%" + mobileNumber.substring(mobileNumber.length() - 5) + "\" ORDER BY id LIMIT 1");
            result = connectionClass.getUser(pst);

            rs = pst.executeQuery();
            StringBuilder bStr = new StringBuilder("");

//            return true ? rs.next() : false;
            if(rs.next()) {
                while(rs.next()) {
                    bStr.append(rs.getString("name"));
                }
                Log.e("~~~~~~~~~~ Variable -> name: ", bStr.toString());
                session.setUsername(bStr.toString()); // set userName as a session variable
                return true;
            } else {
                return false;
            }
        } catch(Exception e) {
            e.printStackTrace();
            Log.e(TAG, "handleRegister: Error inserting into users table.");
        }
        return result;
    }
    */

    private boolean login(String mobileNumber, String password) {
        boolean result = false;
        StringBuilder bStr = new StringBuilder();
        String hashedPassword = Utilities.hashPassword(password);

        con = connectionClass.CONN();
        Statement stmt = null;
        String query = "SELECT * FROM users WHERE contact_number LIKE \"%"
                + mobileNumber.substring(mobileNumber.length() - 5) + "\" " +
                "AND password = '" + hashedPassword + "' ORDER BY id LIMIT 1";

        try {
            stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                String name= rs.getString("name");
                int user_id = rs.getInt("id");
                int is_admin = rs.getInt("is_admin");
                // String hashedPassword = rs.getString("password");
                Log.e("~~~~~~~~~~ Variable -> user_id: ", String.valueOf(user_id));
                Log.e("~~~~~~~~~~ Variable -> name: ", name);
                session.setUserId(user_id);
                session.setUsername(name); // set userName as a session variable
                session.setAdminStatus(is_admin);
                return true;
            }
        } catch (Exception e ) {
            e.printStackTrace();
        } finally {
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        return result;
    }
}