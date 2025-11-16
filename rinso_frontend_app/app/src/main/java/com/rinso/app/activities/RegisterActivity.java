package com.rinso.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.rinso.app.R;
import com.rinso.app.repositories.UserRepository;

public class RegisterActivity extends AppCompatActivity {

    private EditText fullNameEditText;
    private EditText phoneEditText;
    private EditText passwordEditText;
    private Button registerButton;
    private UserRepository userRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        userRepository = new UserRepository(this);

        fullNameEditText = findViewById(R.id.full_name_input);
        phoneEditText = findViewById(R.id.phone_number_input);
        passwordEditText = findViewById(R.id.password_input);
        registerButton = findViewById(R.id.register_button);

        registerButton.setOnClickListener(v -> {
            String fullName = fullNameEditText.getText().toString();
            String phone = phoneEditText.getText().toString();
            String password = passwordEditText.getText().toString();

            if (userRepository.addUser(fullName, phone, password)) {
                Toast.makeText(RegisterActivity.this, "Registration successful", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(RegisterActivity.this, "User already exists", Toast.LENGTH_SHORT).show();
            }
        });

        TextView loginPrompt = findViewById(R.id.login_prompt);
        String text = "Already have an account?? <font color='#FFEB3B'>Login!!</font>";
        loginPrompt.setText(android.text.Html.fromHtml(text));
        loginPrompt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });
    }
}