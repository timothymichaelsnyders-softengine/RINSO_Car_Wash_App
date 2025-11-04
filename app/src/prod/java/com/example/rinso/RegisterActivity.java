package com.example.rinso;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Html;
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
import androidx.core.content.ContextCompat;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class RegisterActivity extends AppCompatActivity {

    private static final String TAG = "RegisterActivity"; // Tag for logging

    private EditText fullNameInput, phoneInput, passwordInput;
    private Button registerButton;
    private TextView loginPrompt;

    // Declare some variables:
    private ConnectionClass connectionClass;
    private Connection con;
    private ResultSet rs;
    private String name, str;
    private Statement stmt;
    private PreparedStatement pst;
    // change 1 - GIT
    // change 2

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        connectionClass = new ConnectionClass();
        connect();

        fullNameInput = findViewById(R.id.full_name_input);
        phoneInput = findViewById(R.id.phone_number_input);
        passwordInput = findViewById(R.id.password_input);
        registerButton = findViewById(R.id.register_button);
        loginPrompt = findViewById(R.id.login_prompt_text);

        registerButton.setOnClickListener(v -> handleRegister());

        // Make "Login!!" clickable
        String promptText = getString(R.string.already_have_an_account_login);
        SpannableString spannableString = new SpannableString(promptText);
        ClickableSpan clickableSpan = new ClickableSpan() {
            @Override
            public void onClick(@NonNull View widget) {
                // Finish current activity and go back to LoginActivity
                finish();
            }

            @Override
            public void updateDrawState(@NonNull TextPaint ds) {
                super.updateDrawState(ds);
                ds.setUnderlineText(false); // No underline
                ds.setColor(ContextCompat.getColor(RegisterActivity.this, R.color.yellow)); // Set color to yellow
            }
        };

        int startIndex = promptText.indexOf("Login!!");
        int endIndex = startIndex + "Login!!".length();
        spannableString.setSpan(clickableSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        loginPrompt.setText(spannableString);
        loginPrompt.setMovementMethod(LinkMovementMethod.getInstance());

    }

    private void handleRegister() {
        Log.d(TAG, "handleRegister: Register button clicked.");

        String fullName = fullNameInput.getText().toString().trim();
        String phone = phoneInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();

        if (fullName.isEmpty() || phone.isEmpty() || password.isEmpty()) {
            Log.w(TAG, "handleRegister: Validation failed. Fields are empty.");
            Toast.makeText(this, "Please fill in all fields.", Toast.LENGTH_SHORT).show();
            return;
        }

        if( !Utilities.isValidSouthAfricanPhoneNumber(phone) ) {
            Log.w(TAG, "handleRegister: Invalid phone number.");
            Toast.makeText(this, "Please enter a valid South African mobile number.", Toast.LENGTH_SHORT).show();
            return;
        }

        // TODO: Replace with API call to the backend for user registration
        // boolean isAdded = connectionClass.addNewUser("users", fullName, phone, password);
        boolean isAdded = registerUser(fullName, phone, password); // Placeholder for API response

        if (isAdded) {
            Log.i(TAG, "handleRegister: User added successfully.");
            // Registration successful
            Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show();

            // Before moving to the MainActivity view, send the Whatsapp:
            boolean is_installed = Utilities.isAppInstalled(this, "com.whatsapp");
            if( is_installed ) {
                Intent i = new Intent(Intent.ACTION_VIEW);
                i.setData(Uri.parse("http://api.whatsapp.com/send?phone=" + Utilities.editMobileNumber(phone) + "&text=Welcome to Rinso on Whatsapp. Your account has been successfully registered."));
                startActivity(i);
            } else {
                Toast.makeText(this, "Whatsapp is not installed on this device.", Toast.LENGTH_LONG).show();
                return;
            }

            Intent intent = new Intent(RegisterActivity.this, MainActivity.class);
            // Clear the task stack and start MainActivity as the new root
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        } else {
            Log.e(TAG, "handleRegister: Failed to add user. Phone number might already exist.");
            // Registration failed (e.g., phone number might already exist)
            Toast.makeText(this, "Registration failed. Phone number may already be registered.", Toast.LENGTH_LONG).show();
        }

    }

    /**
     * Method to register a user
     * @param name
     * @param mobileNumber
     * @param password
     * @return
     */
    public boolean registerUser(String name, String mobileNumber, String password) {
        Log.i(TAG,"handleRegister: Writing to the users table in Database...");
        try {
            con = connectionClass.CONN();
            pst = con.prepareStatement("INSERT INTO users (name, contact_number, loyalty_points, total_bookings, password) values(?,?,?,?,?)");
            pst.setString(1, name);
            pst.setString(2, mobileNumber);
            pst.setInt(3, 0);
            pst.setInt(4, 0);
            pst.setString(5, Utilities.hashPassword(password));

            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("User inserted successfully.");
                Log.i(TAG, "User inserted successfully.");
                return true;
            } else {
                System.err.println("Error inserting user.");
                Log.e(TAG, "Error inserting user.");
                return false;
            }
        } catch(Exception e) {
            e.printStackTrace();
            Log.e(TAG, "handleRegister: Error inserting into users table.");
        }
        return false;
    }

    /**
     * Initial connection when screen loads
     */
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



}