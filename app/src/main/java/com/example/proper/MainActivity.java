package com.example.proper;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editName;

    private static final int REQ_NAME = 1001;
    private static final String PREFS = "prefs";
    private static final String KEY_USERNAME = "username";
    public static final String EXTRA_USERNAME = "username";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editName = findViewById(R.id.editName);
        Button btnNext = findViewById(R.id.btnNext);

        SharedPreferences sp = getSharedPreferences(PREFS, MODE_PRIVATE);
        String saved = sp.getString(KEY_USERNAME, "");
        if (saved != null && !saved.isEmpty()) {
            editName.setText(saved);
        }

        btnNext.setOnClickListener(v -> {
            String name = editName.getText().toString();
            Intent i = new Intent(MainActivity.this, NameActivity.class);
            i.putExtra(EXTRA_USERNAME, name);
            startActivityForResult(i, REQ_NAME);
        });
    }

    @Override
    protected void onPause() {
        super.onPause();
        getSharedPreferences(PREFS, MODE_PRIVATE)
                .edit()
                .putString(KEY_USERNAME, editName.getText().toString())
                .apply();
    }

    @Override @Deprecated
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQ_NAME) {
            if (resultCode == 1) {
                finish();
            }
        }
    }
}
