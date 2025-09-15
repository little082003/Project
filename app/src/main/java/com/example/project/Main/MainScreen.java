package com.example.project.Main;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.project.R;

public class MainScreen extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_screen);

        //txtWelcome = findViewById(R.id.txtWelcome);
//        btnLogout = findViewById(R.id.btnLogout);

        // รับค่า username จาก LoginActivity
        String username = getIntent().getStringExtra("username");
        //if (username != null) {
           // txtWelcome.setText("Welcome, " + username + "!");
        //}

        // ปุ่ม Logout → กลับไปหน้า Login
        /*btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });*/
    }
}