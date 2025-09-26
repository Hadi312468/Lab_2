package your.package.name;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    private TextView titleText;
    private ImageButton flagButton;
    private Switch mainSwitch;
    private Button pressMeButton;
    private CheckBox mainCheckbox;
    private EditText mainEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main_contraint);

        bindViews();
        wireUpLogic();
    }

    private void bindViews() {
        titleText = findViewById(R.id.titleText);
        flagButton = findViewById(R.id.flagButton);
        mainSwitch = findViewById(R.id.mainSwitch);
        pressMeButton = findViewById(R.id.pressMeButton);
        mainCheckbox = findViewById(R.id.mainCheckbox);
        mainEditText = findViewById(R.id.mainEditText);
    }

    private void wireUpLogic() {
        pressMeButton.setOnClickListener(v -> {
            String text = mainEditText.getText().toString();
            titleText.setText(text);
            Toast.makeText(
                    this,
                    getResources().getString(R.string.toast_message),
                    Toast.LENGTH_SHORT
            ).show();
        });

        // Checkbox: Snackbar "on/off" with Undo
        mainCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override public void onCheckedChanged(CompoundButton cb, boolean isChecked) {
                String state = getString(isChecked ? R.string.on_text : R.string.off_text);
                String message = getString(R.string.snackbar_prefix) + " " + state;

                Snackbar.make(cb, message, Snackbar.LENGTH_LONG)
                        .setAction(getString(R.string.undo), click -> cb.setChecked(!isChecked))
                        .show();
            }
        });

        flagButton.setOnClickListener(v -> mainSwitch.toggle());
    }
}
