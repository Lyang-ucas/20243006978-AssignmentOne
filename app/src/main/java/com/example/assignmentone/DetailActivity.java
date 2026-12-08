package com.example.assignmentone;

import android.os.Bundle;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {
    public static final String EXTRA_TOPIC = "topic";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets padding = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(padding.left, padding.top, padding.right, padding.bottom);
            return insets;
        });

        showTopic(getIntent().getIntExtra(EXTRA_TOPIC, 0));
    }

    private void showTopic(int index) {
        Resources resources = getResources();
        TextView name = findViewById(R.id.topic_name);
        TextView title = findViewById(R.id.topic_title);
        TextView body = findViewById(R.id.topic_body);
        ImageView image = findViewById(R.id.topic_image);

        name.setText(resources.getStringArray(R.array.topic_names)[index]);
        title.setText(resources.getStringArray(R.array.string_array_titles)[index]);
        body.setText(resources.getStringArray(R.array.string_array_content)[index]);
        String imageName = resources.getStringArray(R.array.string_array_images)[index].trim();
        image.setImageResource(resources.getIdentifier(imageName, "drawable", getPackageName()));
    }
}
