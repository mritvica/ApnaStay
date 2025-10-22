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
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class activity_register extends AppCompatActivity {

    private EditText email, password, confirmPassword;
    private Button btnRegister;
    private TextView loginLink;
    private ProgressBar progressBar;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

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
        confirmPassword = findViewById(R.id.confirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        loginLink = findViewById(R.id.loginLink);
        progressBar = findViewById(R.id.progressBar);

        // Register button
        btnRegister.setOnClickListener(v -> registerUser());

        // Navigate to Login screen
        loginLink.setOnClickListener(v ->
                startActivity(new Intent(activity_register.this, activity_login.class))
        );
    }

    private void registerUser() {
        String emailTxt = email.getText().toString().trim();
        String passwordTxt = password.getText().toString().trim();
        String confirmTxt = confirmPassword.getText().toString().trim();

        // Input validation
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

        if (!passwordTxt.equals(confirmTxt)) {
            confirmPassword.setError("Passwords do not match");
            confirmPassword.requestFocus();
            return;
        }

        // Show progress
        progressBar.setVisibility(View.VISIBLE);
        btnRegister.setEnabled(false);

        // Firebase registration
        auth.createUserWithEmailAndPassword(emailTxt, passwordTxt)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        progressBar.setVisibility(View.GONE);
                        btnRegister.setEnabled(true);

                        if (task.isSuccessful()) {
                            Toast.makeText(activity_register.this,
                                    "Registration Successful ✅", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(activity_register.this, activity_login.class));
                            finish();
                        } else {
                            String message = (task.getException() != null)
                                    ? task.getException().getMessage()
                                    : "Unknown error";
                            Toast.makeText(activity_register.this,
                                    "Registration Failed: " + message,
                                    Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }
}
