package com.example.rinso;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;



public class EditProfileActivity extends AppCompatActivity {

    private EditText editFullName, editPhoneNumber, editPassword;
    private Button saveButton;

    private String originalPhone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);



        editFullName = findViewById(R.id.edit_full_name);
        editPhoneNumber = findViewById(R.id.edit_phone_number);
        editPassword = findViewById(R.id.edit_password);
        saveButton = findViewById(R.id.save_button);

        // Get data from the intent
        originalPhone = getIntent().getStringExtra("USER_PHONE");
        String currentName = getIntent().getStringExtra("USER_NAME");

        // Populate the fields
        editFullName.setText(currentName);
        editPhoneNumber.setText(originalPhone);

        saveButton.setOnClickListener(v -> handleSave());
    }

    private void handleSave() {
        String newName = editFullName.getText().toString().trim();
        String newPhone = editPhoneNumber.getText().toString().trim();
        String newPassword = editPassword.getText().toString().trim();

        if (newName.isEmpty() || newPhone.isEmpty()) {
            Toast.makeText(this, "Name and Phone cannot be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        // TODO: Replace with API call to the backend to update user profile
        boolean isUpdated = true; // Placeholder for API response

        if (isUpdated) {
            Toast.makeText(this, "Profile Updated Successfully", Toast.LENGTH_SHORT).show();
            // TODO: You might want to pass the updated data back to the ProfileFragment
            finish(); // Go back to the profile screen
        } else {
            Toast.makeText(this, "Update Failed", Toast.LENGTH_SHORT).show();
        }
    }
}
