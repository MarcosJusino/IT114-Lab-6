package com.example.lab6;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText originalPrincipal;
    private EditText years;
    private EditText interestRate;
    private TextView results;
    private Button calculateButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        originalPrincipal = findViewById(R.id.originalPrincipal);
        years = findViewById(R.id.years);
        interestRate = findViewById(R.id.interestRate);
        results = findViewById(R.id.results);
        calculateButton = findViewById(R.id.calculateButton);

        calculateButton.setOnClickListener(v -> calculate());
    }

    private void calculate() {

        try {
            double p_orig = Double.parseDouble(
                    originalPrincipal.getText().toString());

            int y = Integer.parseInt(
                    years.getText().toString());

            double i_rate = Double.parseDouble(
                    interestRate.getText().toString()) / 100.0;

            if (p_orig < 0 || y < 0 || i_rate < 0) {
                results.setText("Please enter non-negative values.");
                return;
            }

            if (y > 1000) {
                results.setText("Please enter 1000 years or fewer.");
                return;
            }

            double finalPrincipal = principal(y, p_orig, i_rate);

            double accruedInterest = finalPrincipal - p_orig;

            results.setText(String.format(
                    Locale.US,
                    "Principal after %d years is $%.2f\nAccrued interest: $%.2f",
                    y, finalPrincipal, accruedInterest));

        } catch (NumberFormatException e) {
            results.setText("Please enter valid values in all fields.");
        }
    }

    // recursion method
    public double principal(int y, double p_orig, double i_rate) {

        if (y == 0) {
            return p_orig;
        }

        return principal(y - 1, p_orig, i_rate) * (1.0 + i_rate);
    }
}