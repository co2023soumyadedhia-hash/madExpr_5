package com.example.mad_5;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.ToggleButton;
import android.widget.CompoundButton;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {

    TextView textView;
    ToggleButton toggleButton;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textView);
        toggleButton = findViewById(R.id.toggleButton);

        toggleButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

                if (isChecked) {
                    textView.setText("Toggle is ON");
                    textView.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
                    textView.setTextSize(26); // change size
                } else {
                    textView.setText("Toggle is OFF");
                    textView.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                    textView.setTextSize(22);
                }
            }
        });
    }
}