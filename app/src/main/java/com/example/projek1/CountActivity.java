package com.example.    projek1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CountActivity extends AppCompatActivity {

    private TextView textView;
    private Button btnCount, btnToast;
    private int angka = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_count);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textView = findViewById(R.id.textView);
        btnCount = findViewById(R.id.btnCount);
        btnToast = findViewById(R.id.btnToast);

        btnCount.setOnClickListener(v -> {
            angka++;
            textView.setText(String.valueOf(angka));
        });

        btnToast.setOnClickListener(v -> {
            angka = 0;
            textView.setText(String.valueOf(angka));
            Toast.makeText(CountActivity.this, "Reset Berhasil", Toast.LENGTH_SHORT).show();
        });
    }}