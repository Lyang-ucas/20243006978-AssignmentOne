package com.example.assignmentone;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets padding = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(padding.left, padding.top, padding.right, padding.bottom);
            return insets;
        });

        findViewById(R.id.facilities).setOnClickListener(v -> showClick(R.string.facilities));
        findViewById(R.id.events).setOnClickListener(v -> showClick(R.string.events));
        findViewById(R.id.clubs).setOnClickListener(v -> showClick(R.string.clubs));
        findViewById(R.id.support).setOnClickListener(v -> showClick(R.string.support));
    }
    private void showClick(int label) {
        Toast.makeText(this, getString(R.string.clicked, getString(label)), Toast.LENGTH_SHORT).show();
    }
}
