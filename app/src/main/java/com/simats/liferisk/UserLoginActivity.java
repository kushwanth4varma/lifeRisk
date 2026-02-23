package com.simats.liferisk;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UserLoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_login);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Back navigation
        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        // Forgot password navigation
        findViewById(R.id.tv_forgot_password).setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(this, ForgotPasswordActivity.class);
            startActivity(intent);
        });

        // Sign In logic
        findViewById(R.id.btn_sign_in).setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(this, HomeActivity.class);
            startActivity(intent);
            finish();
        });

        // Create account logic
        findViewById(R.id.tv_create_account).setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(this, RegisterActivity.class);
            startActivity(intent);
        });
    }
}
