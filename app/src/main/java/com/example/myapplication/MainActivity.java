
package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private int counter = 0;
    private TextView counterText;

    private static final String COUNTER_KEY = "counter_value";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        counterText = findViewById(R.id.counterText);
        Button incrementButton = findViewById(R.id.incrementButton);

        // Restore saved counter value
        if (savedInstanceState != null) {
            counter = savedInstanceState.getInt(COUNTER_KEY, 0);
        }

        counterText.setText(String.valueOf(counter));

        incrementButton.setOnClickListener(v -> {
            incrementCounter();
        });
    }

    private void incrementCounter() {
        counter += 1;
        counterText.setText(String.valueOf(counter));
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);

        // Save current counter value
        outState.putInt(COUNTER_KEY, counter);
    }
}
