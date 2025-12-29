package com.example.project162.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.project162.Database.DatabaseHelper;
import com.example.project162.Model.User;
import com.example.project162.Model.UserManager;
import com.example.project162.R;

public class SignupActivity extends AppCompatActivity {
    private TextView userEdt ,passEdt;
    private AppCompatButton signupBtn;
    private DatabaseHelper dbHelper;
    public UserManager userManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);
        getWindow().setStatusBarColor(getResources().getColor(R.color.black));
        dbHelper = new DatabaseHelper(this);

        userEdt = findViewById(R.id.userEdt);
        passEdt = findViewById(R.id.passEdt);
        signupBtn = findViewById(R.id.signupBtn);
        signupBtn.setOnClickListener(v -> {
            String  username = userEdt.getText().toString();
            String  password = passEdt.getText().toString();
            if (username.isEmpty() || password.isEmpty()) {
                // Hiển thị thông báo lỗi cho người dùng
                Toast.makeText(this, "Please enter both username and password", Toast.LENGTH_SHORT).show();
            } else {
                User user = new User(username,password);
                dbHelper.insertUser(user);
                Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                startActivity(intent);
            }

        });

    }
}