package com.example.proper;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class NameActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_name);

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        Button btnThankYou = findViewById(R.id.btnThankYou);
        Button btnDont = findViewById(R.id.btnDont);

        String name = getIntent().getStringExtra(MainActivity.EXTRA_USERNAME);
        if (name == null) name = "";

        tvWelcome.setText(
                name.isEmpty()
                        ? getString(R.string.welcome)
                        : getString(R.string.welcome_with_name, name)
        );

        btnThankYou.setOnClickListener(v -> {
            setResult(1);
            finish();
        });
        btnDont.setOnClickListener(v -> {
            setResult(0);
            finish();
        });
    }
}
