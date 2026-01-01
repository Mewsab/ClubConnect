package com.example.clubconnect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class UserDashboardActivity extends AppCompatActivity {

    TextView txtWelcome;
    Button btnViewEvents, btnMyRegistrations, btnSportsNews, btnLogout, btnBookCourt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dashboard);

        txtWelcome = findViewById(R.id.txtWelcome);
        btnViewEvents = findViewById(R.id.btnViewEvents);
        btnMyRegistrations = findViewById(R.id.btnMyRegistrations);
        btnBookCourt = findViewById(R.id.btnBookCourt);
        btnSportsNews = findViewById(R.id.btnSportsNews);
        btnLogout = findViewById(R.id.btnLogout);

        txtWelcome.setText("Welcome to ClubConnect!");

        btnViewEvents.setOnClickListener(v ->
                startActivity(new Intent(this, ViewEventsActivity.class)));

        btnMyRegistrations.setOnClickListener(v ->
                startActivity(new Intent(this, MyRegistrationsActivity.class)));
        btnBookCourt.setOnClickListener(v ->
                startActivity(new Intent(this, CourtBookingActivity.class))
        );

        btnSportsNews.setOnClickListener(v ->
                startActivity(new Intent(this, MatchScoresActivity.class)));

        btnLogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            Intent intent = new Intent(UserDashboardActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }}
