package com.example.apnastayy;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class activity_splash extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // --- THE FIX ---
        // 1. Initialize Firebase FIRST. This is critical.
        FirebaseApp.initializeApp(this);

        // 2. Set the content view to display your XML layout.
        setContentView(R.layout.activity_splash);

        // 3. Re-add the listener for EdgeToEdge because your XML uses it.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // --- END OF FIX ---


        // Handler to delay navigation
        new Handler(Looper.getMainLooper()).postDelayed(() -> {

            FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();

            if (currentUser != null) {
                // User is already signed in, go to the homepage
                startActivity(new Intent(activity_splash.this, homepage.class));
            } else {
                // No user is signed in, go to the login screen
                startActivity(new Intent(activity_splash.this, activity_login.class));
            }

            // Finish the splash activity so the user can't go back to it
            finish();

        }, 3000); // 3-second delay to show your logo
    }
}
