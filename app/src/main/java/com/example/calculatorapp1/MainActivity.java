package com.example.calculatorapp1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvResult;
    double firstValue = 0;
    String operator = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvResult = findViewById(R.id.tvResult);

        int[] numberButtons = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        View.OnClickListener numberClick = v -> {
            Button b = (Button) v;
            if (tvResult.getText().toString().equals("0")) {
                tvResult.setText(b.getText().toString());
            } else {
                tvResult.append(b.getText().toString());
            }
        };

        for (int id : numberButtons) {
            findViewById(id).setOnClickListener(numberClick);
        }

        findViewById(R.id.btnAdd).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btnSub).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.btnMul).setOnClickListener(v -> setOperator("*"));
        findViewById(R.id.btnDiv).setOnClickListener(v -> setOperator("/"));

        findViewById(R.id.btnEqual).setOnClickListener(v -> calculate());
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            tvResult.setText("0");
            firstValue = 0;
            operator = "";
        });
    }

    void setOperator(String op) {
        firstValue = Double.parseDouble(tvResult.getText().toString());
        operator = op;
        tvResult.setText("0");
    }

    void calculate() {
        double secondValue = Double.parseDouble(tvResult.getText().toString());
        double result = 0;

        switch (operator) {
            case "+": result = firstValue + secondValue; break;
            case "-": result = firstValue - secondValue; break;
            case "*": result = firstValue * secondValue; break;
            case "/":
                if (secondValue != 0)
                    result = firstValue / secondValue;
                else {
                    tvResult.setText("Error");
                    return;
                }
                break;
        }
        tvResult.setText(String.valueOf(result));
    }
}
