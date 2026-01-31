package com.example.logintest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView tvResult;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvResult = findViewById(R.id.tvResult);
        btnBack = findViewById(R.id.btnBack);


        Intent intent = getIntent();
        boolean isAuthenticated = intent.getBooleanExtra("AUTH_RESULT", false);


        if (isAuthenticated) {
            tvResult.setText(getString(R.string.welcome_message));
        } else {
            tvResult.setText(getString(R.string.auth_error));
        }


        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                finish();
            }
        });
    }
}