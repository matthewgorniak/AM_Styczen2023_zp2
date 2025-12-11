package com.example.notatnik;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.divider.MaterialDivider;

public class MainActivity extends AppCompatActivity {
    private void CreateTextEntry(String t)
    {
        LinearLayout layout = findViewById(R.id.MainLayout);

        TextView textview = new TextView(this);
        textview.setTextSize(20);
        textview.setPadding(0, 30, 0, 30);
        textview.setText(t);

        MaterialDivider divider = new MaterialDivider(this);
        divider.setDividerColor(Color.parseColor("#DC143C"));
        divider.setMinimumHeight(5);

        layout.addView(textview);
        layout.addView(divider);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
         Button button = findViewById(R.id.sendButton);
         EditText editText = findViewById(R.id.editText);

        CreateTextEntry("Zakupy: chleb, masło, ser");
        CreateTextEntry("Do zrobienia: obiad, umyć podłogi");
        CreateTextEntry("weekend: kino, spacer z psem");

        button.setOnClickListener(_v -> {
            CreateTextEntry(editText.getText().toString());
        });
    }
}
