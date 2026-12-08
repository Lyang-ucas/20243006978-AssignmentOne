package com.example.assignmentone;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    // These positions match the topic order in arrays.xml.
    private static final int TOPIC_FACILITIES = 0;
    private static final int TOPIC_EVENTS = 1;
    private static final int TOPIC_CLUBS = 2;
    private static final int TOPIC_SUPPORT = 3;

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

        findViewById(R.id.facilities).setOnClickListener(v -> openTopic(TOPIC_FACILITIES, R.string.facilities));
        findViewById(R.id.events).setOnClickListener(v -> openTopic(TOPIC_EVENTS, R.string.events));
        findViewById(R.id.clubs).setOnClickListener(v -> openTopic(TOPIC_CLUBS, R.string.clubs));
        findViewById(R.id.support).setOnClickListener(v -> openTopic(TOPIC_SUPPORT, R.string.support));
    }

    private void openTopic(int index, int label) {
        Toast.makeText(this, getString(R.string.clicked, getString(label)), Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_TOPIC, index);
        startActivity(intent);
    }
}
