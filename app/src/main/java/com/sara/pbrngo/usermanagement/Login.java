package com.sara.pbrngo.usermanagement;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.sara.pbrngo.Dbhelper.Mydbhelper;
import com.sara.pbrngo.R;
import com.sara.pbrngo.userui.Homesaradashboard;

public class Login extends AppCompatActivity {
    EditText etEmail, etPassword;
    Button btnLogin, btnclose;
    TextView tvRegister;
    Mydbhelper dbHelper;   // our SQLite helper
    SharedPreferences sharedPreferences;

    private static final String PREF_NAME = "UserSession";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_MOBILE = "mobile";
    private static final String KEY_LOGGED_IN = "isLoggedIn";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        // Init UI
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnclose = findViewById(R.id.btnclose);
        tvRegister = findViewById(R.id.tvRegister);

        dbHelper = new Mydbhelper(this);

        sharedPreferences = getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        // Auto-login if already logged in
        if (sharedPreferences.getBoolean(KEY_LOGGED_IN, false)) {
            startActivity(new Intent(Login.this, Homesaradashboard.class));
            finish();
        }

        // LOGIN
        btnLogin.setOnClickListener(v -> {
            String userInput = etEmail.getText().toString().trim(); // can be email or mobile
            String password = etPassword.getText().toString().trim();

            if (userInput.isEmpty()) {
                showAlert("Error !!", "Please Enter Email or Mobile.", android.R.drawable.ic_dialog_alert);
                return;
            }
            if (password.isEmpty()) {
                showAlert("Error !!", "Please Enter Password.", android.R.drawable.ic_dialog_alert);
                return;
            }

            if (checkLogin(userInput, password)) {
                // Save login state
                SharedPreferences.Editor editor = sharedPreferences.edit();
                if (userInput.contains("@")) {
                    editor.putString(KEY_EMAIL, userInput);
                } else {
                    editor.putString(KEY_MOBILE, userInput);
                }
                editor.putBoolean(KEY_LOGGED_IN, true);
                editor.apply();

                Toast.makeText(Login.this, "Login Successful ✅", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(Login.this, Homesaradashboard.class));
                finish();
            } else {
                showAlert("Failed ❌", "Invalid Email/Mobile or Password", android.R.drawable.ic_delete);
            }
        });

        // CLOSE APP
        btnclose.setOnClickListener(v -> {
            finishAffinity();
            System.exit(0);
        });

        // REGISTER PAGE
        tvRegister.setOnClickListener(v -> startActivity(new Intent(Login.this, Userreg.class)));
    }

    // Check login details from DB
    private boolean checkLogin(String userInput, String password) {
        Cursor cursor = dbHelper.getUserByEmailOrMobileAndPassword(userInput, password);
        boolean result = cursor != null && cursor.moveToFirst();
        if (cursor != null) cursor.close();
        return result;
    }

    // AlertBox
    private void showAlert(String title, String message, int icon) {
        new AlertDialog.Builder(Login.this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .setIcon(icon)
                .show();
    }
}
