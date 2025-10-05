package com.example.textmetricsapp;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {

    private EditText txtInput;
    private Spinner spinnerMetric;
    private Button btnCalculate;
    private TextView txtResult;
    private TextMetricsCalculator calculator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtInput = findViewById(R.id.txtInput);
        spinnerMetric = findViewById(R.id.spinnerMetric);
        btnCalculate = findViewById(R.id.btnCalculate);
        txtResult = findViewById(R.id.txtResult);
        calculator = new TextMetricsCalculator();

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.metric_options, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMetric.setAdapter(adapter);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String inputText = txtInput.getText().toString();
                if (inputText.trim().isEmpty()) {
                    Toast.makeText(MainActivity.this, getString(R.string.toast_empty_input), Toast.LENGTH_SHORT).show();
                    return;
                }

                String selectedMetric = spinnerMetric.getSelectedItem().toString();
                int result = 0;

                switch (selectedMetric) {
                    case "Sentences":
                        result = calculator.countSentences(inputText);
                        break;
                    case "Words":
                        result = calculator.countWords(inputText);
                        break;
                    case "Punctuation":
                        result = calculator.countPunctuation(inputText);
                        break;
                    case "Numbers":
                        result = calculator.countNumbers(inputText);
                        break;
                }

                txtResult.setText(getString(R.string.result_text, result));
            }
        });
    }
}