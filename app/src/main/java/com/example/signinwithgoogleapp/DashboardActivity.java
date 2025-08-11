package com.example.signinwithgoogleapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvName, tvEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvName = findViewById(R.id.tvName);
        tvEmail = findViewById(R.id.tvEmail);

        String name = getIntent().getStringExtra("name");
        String email = getIntent().getStringExtra("email");

        tvName.setText("Welcome, " + name);
        tvEmail.setText(email);
    }
}
