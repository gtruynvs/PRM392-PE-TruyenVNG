package com.example.pe_prm_1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.example.pe_prm_1.data.FirebaseService;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText edtEmail, edtPass;
    private MaterialCheckBox cbRemember;
    private MaterialButton btnLogin;
    private TextView tvRegisterLink;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Initialize Firebase Auth
        auth = FirebaseService.getAuth();

        // Find views - using layout IDs
        edtEmail = findViewById(R.id.etEmail);
        edtPass = findViewById(R.id.etPassword);
        cbRemember = findViewById(R.id.cbRememberPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegisterLink = findViewById(R.id.tvRegisterLink);

        // Set click listeners
        btnLogin.setOnClickListener(v -> doLogin());

        // Navigate to register screen when register link is clicked
        if (tvRegisterLink != null) {
            tvRegisterLink.setOnClickListener(v -> {
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            });
        }

        // Load saved credentials if remember me was checked
        loadSavedCredentials();
    }

    private void doLogin() {
        // Get input values
        String email = edtEmail.getText().toString().trim();
        String pass = edtPass.getText().toString().trim();

        // Validate inputs
        if (email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập email và mật khẩu", Toast.LENGTH_SHORT).show();
            return;
        }

        // Sign in with Firebase Auth
        auth.signInWithEmailAndPassword(email, pass)
            .addOnSuccessListener(authResult -> {
                // Login successful
                Toast.makeText(this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();

                // Save credentials if remember me is checked
                if (cbRemember.isChecked()) {
                    SharedPreferences sp = getSharedPreferences("login", MODE_PRIVATE);
                    sp.edit()
                      .putString("email", email)
                      .putString("pass", pass)
                      .putBoolean("remember", true)
                      .apply();
                } else {
                    // Clear saved credentials
                    SharedPreferences sp = getSharedPreferences("login", MODE_PRIVATE);
                    sp.edit().clear().apply();
                }

                // Navigate to ProductListActivity
                Intent intent = new Intent(this, ProductListActivity.class);
                startActivity(intent);
                finish(); // Close login activity
            })
            .addOnFailureListener(e -> {
                // Login failed
                Toast.makeText(this, "Sai tài khoản hoặc mật khẩu", Toast.LENGTH_SHORT).show();
            });
    }

    private void loadSavedCredentials() {
        SharedPreferences sp = getSharedPreferences("login", MODE_PRIVATE);
        boolean remember = sp.getBoolean("remember", false);
        
        if (remember) {
            String email = sp.getString("email", "");
            String pass = sp.getString("pass", "");
            
            if (!email.isEmpty()) {
                edtEmail.setText(email);
            }
            if (!pass.isEmpty()) {
                edtPass.setText(pass);
            }
            cbRemember.setChecked(true);
        }
    }
}
