package com.example.apnastayy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast; // Import Toast

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth; // Import FirebaseAuth

public class homepage extends AppCompatActivity {

    private Button btnRooms, btnFood, btnLogout; // Renamed the button variable
    private FirebaseAuth auth; // Add FirebaseAuth instance

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.homepage);

        // Initialize Firebase Auth
        auth = FirebaseAuth.getInstance();

        // Initialize buttons
//        btnRooms = findViewById(R.id.btnRooms);
//        btnFood = findViewById(R.id.btnFood);
//        btnLogout = findViewById(R.id.btnLogout); // Find the new button ID

        // --- NEW LOGOUT BUTTON LOGIC ---
        btnLogout.setOnClickListener(v -> {
            // Sign the user out
            auth.signOut();

            // Show a confirmation message
            Toast.makeText(homepage.this, "Logged out successfully", Toast.LENGTH_SHORT).show();

            // Redirect user to the login screen
            Intent intent = new Intent(homepage.this, activity_login.class);
            // Clear the activity stack to prevent user from going back to homepage
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish(); // Close the homepage activity
        });

        btnRooms.setOnClickListener(v -> {
            Toast.makeText(homepage.this, "Rooms button clicked!", Toast.LENGTH_SHORT).show();
        });
        btnFood.setOnClickListener(v -> {
            // Your code for the food button
            Toast.makeText(homepage.this, "Food button clicked!", Toast.LENGTH_SHORT).show();
        });
    }
}
