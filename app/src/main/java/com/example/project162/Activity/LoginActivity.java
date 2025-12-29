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
import com.example.project162.Model.*;
import com.example.project162.Database.DatabaseHelper;
import com.example.project162.Model.CartManager;
import com.example.project162.Model.User;
import com.example.project162.R;

public class LoginActivity extends AppCompatActivity {
    private TextView userEdt ,passEdt;
    private AppCompatButton loginBtn;
    private DatabaseHelper dbHelper;
    public UserManager userManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        getWindow().setStatusBarColor(getResources().getColor(R.color.black));
        dbHelper = new DatabaseHelper(this);

        userEdt = findViewById(R.id.userEdt);
        passEdt = findViewById(R.id.passEdt);
        loginBtn = findViewById(R.id.loginBtn);
        loginBtn.setOnClickListener(v ->{
            String  username = userEdt.getText().toString();
            String  password = passEdt.getText().toString();
            if (username.isEmpty() || password.isEmpty()) {
                // Hiển thị thông báo lỗi cho người dùng
                Toast.makeText(this, "Please enter both username and password", Toast.LENGTH_SHORT).show();
            } else {
                User user =dbHelper.getCheckUser(username,password);
            if((user != null)){
                userManager = UserManager.getInstance();
                userManager.setCurrentUser(user);
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
            }else {
                Toast.makeText(LoginActivity.this,"User name or password is incorrect", Toast.LENGTH_LONG ).show();
            }
            }
        } );

    }
}