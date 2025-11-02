package com.example.pe_prm_1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.example.pe_prm_1.data.FirebaseService;
import com.example.pe_prm_1.model.User;

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText edtName, edtEmail, edtPass, edtConfirm;
    private MaterialButton btnRegister;
    private TextView tvLoginLink;
    private FirebaseAuth auth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize Firebase
        auth = FirebaseService.getAuth();
        db = FirebaseService.getDb();

        // Find views - using layout IDs
        edtName = findViewById(R.id.etFullName);
        edtEmail = findViewById(R.id.etEmail);
        edtPass = findViewById(R.id.etPassword);
        edtConfirm = findViewById(R.id.etConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        tvLoginLink = findViewById(R.id.tvLoginLink);

        // Set click listeners
        btnRegister.setOnClickListener(v -> doRegister());
        
        // Navigate to login screen when login link is clicked
        if (tvLoginLink != null) {
            tvLoginLink.setOnClickListener(v -> {
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            });
        }
    }

    private void doRegister() {
        // Get input values
        String name = edtName.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();
        String pass = edtPass.getText().toString().trim();
        String cpass = edtConfirm.getText().toString().trim();

        // Validate inputs
        if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đủ", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!pass.equals(cpass)) {
            Toast.makeText(this, "Mật khẩu không khớp", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create user with Firebase Auth
        auth.createUserWithEmailAndPassword(email, pass)
            .addOnSuccessListener((AuthResult authResult) -> {
                // Get user ID from Firebase Auth
                String uid = authResult.getUser().getUid();
                
                // Create User object for Firestore
                User user = new User(name, email, ""); // Password stored in Auth, not in Firestore

                // Save user info to Firestore
                db.collection("users").document(uid)
                  .set(user)
                  .addOnSuccessListener(unused -> {
                      Toast.makeText(this, "Đăng ký thành công", Toast.LENGTH_SHORT).show();
                      finish(); // Quay về màn hình login
                  })
                  .addOnFailureListener(e -> 
                      Toast.makeText(this, "Lỗi lưu thông tin: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            })
            .addOnFailureListener(e ->
                Toast.makeText(this, "Lỗi: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}