package com.sara.pbrngo.usermanagement;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.sara.pbrngo.Dbhelper.Mydbhelper;
import com.sara.pbrngo.R;

public class Userreg extends AppCompatActivity {
    EditText etName, etEmail, etMobile, etPassword, etConfirmPassword;
    Spinner spinnerRole;
    Button btnRegister, btnclose;
    Mydbhelper dbHelper;   // ✅ Database helper

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_userreg);

        // Init views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etRegEmail);
        etMobile = findViewById(R.id.etMobile);
        etPassword = findViewById(R.id.etRegPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        spinnerRole = findViewById(R.id.spinnerRegRole);
        btnRegister = findViewById(R.id.btnRegister);
        btnclose = findViewById(R.id.btnclose);

        // ✅ Initialize DB Helper
        dbHelper = new Mydbhelper(this);

        btnRegister.setOnClickListener(v -> {
            try {
                String name = etName.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String mobile = etMobile.getText().toString().trim();
                String pass = etPassword.getText().toString().trim();
                String confirm = etConfirmPassword.getText().toString().trim();
                String role = spinnerRole.getSelectedItem().toString();

                if (name.isEmpty() || email.isEmpty() || mobile.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
                    showAlert("Error!!", "Please fill all fields before registering.", android.R.drawable.ic_dialog_alert);
                } else if (!pass.equals(confirm)) {
                    showAlert("Password Error", "Passwords do not match. Please re-enter.", android.R.drawable.ic_delete);
                } else {
                    // ✅ Save to SQLite
                    long result = dbHelper.insertRegistration(name, mobile, email,
                            "", "", "", "", "", "",
                            "", pass);

                    if (result != -1) {
                        showAlert("Success !!", "Registered as " + role, android.R.drawable.ic_dialog_info);
                        finish(); // back to login
                    } else {
                        showAlert("DB Error", "Registration failed. Try again.", android.R.drawable.ic_delete);
                    }
                }
            } catch (Exception e) {
                showAlert("Error !!", "Something went wrong: " + e.getMessage(), android.R.drawable.ic_delete);
            }
        });

        btnclose.setOnClickListener(v ->
                startActivity(new Intent(Userreg.this, Login.class))
        );
    }

    private void showAlert(String title, String message, int icon) {
        new AlertDialog.Builder(Userreg.this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .setIcon(icon)
                .show();
    }
}
