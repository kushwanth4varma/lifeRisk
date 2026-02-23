package com.simats.liferisk;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Bottom Navigation Logic
        findViewById(R.id.btn_history).setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(this, HistoryActivity.class);
            startActivity(intent);
            overridePendingTransition(0, 0);
            finish();
        });

        // Other tabs placeholders
        findViewById(R.id.btn_profile_nav).setOnClickListener(v -> {});
        findViewById(R.id.btn_settings_nav).setOnClickListener(v -> {});
    }
}
