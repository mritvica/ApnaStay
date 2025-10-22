package com.example.apnastayy;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;

public class activity_login extends AppCompatActivity {

    private EditText email, password;
    private Button btnLogin;
    private TextView signupLink;
    private ProgressBar progressBar;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Firebase
        auth = FirebaseAuth.getInstance();

        // Initialize UI elements
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        btnLogin = findViewById(R.id.btnLogin);
        signupLink = findViewById(R.id.signupLink);
        progressBar = findViewById(R.id.progressBar);

        // Login button action
        btnLogin.setOnClickListener(v -> loginUser());

        // Signup text click → go to Register screen
        signupLink.setOnClickListener(v -> {
            Intent intent = new Intent(activity_login.this, activity_register.class);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });
    }

    private void loginUser() {
        String emailTxt = email.getText().toString().trim();
        String passwordTxt = password.getText().toString().trim();

        // Validate inputs
        if (TextUtils.isEmpty(emailTxt)) {
            email.setError("Enter email");
            email.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(passwordTxt)) {
            password.setError("Enter password");
            password.requestFocus();
            return;
        }

        if (passwordTxt.length() < 6) {
            password.setError("Password must be at least 6 characters");
            password.requestFocus();
            return;
        }

        // Show loading
        progressBar.setVisibility(View.VISIBLE);
        btnLogin.setEnabled(false);

        // Firebase login
        // Firebase login
        auth.signInWithEmailAndPassword(emailTxt, passwordTxt)
                .addOnCompleteListener(this, task -> { // 'this' is good practice for clarity
                    progressBar.setVisibility(View.GONE);
                    btnLogin.setEnabled(true);

                    if (task.isSuccessful()) {
                        Toast.makeText(activity_login.this, "Login Successful ✅", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(activity_login.this, homepage.class));
                        finish();
                    } else {
                        // Get the specific exception message
                        String errorMessage = "Authentication failed.";
                        if (task.getException() != null) {
                            errorMessage = task.getException().getMessage();
                        }

                        // Show a more informative error message
                        Toast.makeText(activity_login.this, "Login Failed: " + errorMessage, Toast.LENGTH_LONG).show();
                    }
                });

    }
    }
