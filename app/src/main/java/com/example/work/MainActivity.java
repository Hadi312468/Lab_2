package com.example.work;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // try one layout at a time:
        setContentView(R.layout.activity_main_linear);
        // setContentView(R.layout.activity_main_grid);
        // setContentView(R.layout.activity_main_constraint);

        TextView titleText = findViewById(R.id.titleText);
        ImageButton flagButton = findViewById(R.id.flagButton);
        Switch mainSwitch = findViewById(R.id.mainSwitch);
        Button pressMeButton = findViewById(R.id.pressMeButton);
        CheckBox checkBox = findViewById(R.id.checkBox);
        EditText editField = findViewById(R.id.editField);

        pressMeButton.setOnClickListener(v -> {
            titleText.setText(editField.getText().toString());
            Toast.makeText(this, getString(R.string.toast_message), Toast.LENGTH_SHORT).show();
        });

        checkBox.setOnCheckedChangeListener((cb, isChecked) -> {
            String state = getString(isChecked ? R.string.on : R.string.off);
            Snackbar.make(cb, getString(R.string.snackbar_prefix) + " " + state, Snackbar.LENGTH_LONG)
                    .setAction(getString(R.string.undo), v2 -> cb.setChecked(!isChecked))
                    .show();
        });

        flagButton.setOnClickListener(v ->
                Toast.makeText(this, getString(R.string.app_name), Toast.LENGTH_SHORT).show()
        );
    }
}
