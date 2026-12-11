package com.example.myapplication3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Ejercicio5Activity extends AppCompatActivity implements View.OnClickListener {

    private TextView tvCalcDisplay;
    private StringBuilder inputExpression = new StringBuilder();
    private double firstOperand = 0;
    private String currentOperator = "";
    private boolean isNewOp = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ejercicio5_gridlayout);

        tvCalcDisplay = findViewById(R.id.tvCalcDisplay);

        int[] buttonIds = {
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
            R.id.btnDot, R.id.btnPlus, R.id.btnMinus, R.id.btnMultiply,
            R.id.btnDivide, R.id.btnClear, R.id.btnEquals,
            R.id.btnOpenParen, R.id.btnCloseParen
        };

        for (int id : buttonIds) {
            Button btn = findViewById(id);
            if (btn != null) {
                btn.setOnClickListener(this);
            }
        }

        Button btnRegresar = findViewById(R.id.btnRegresar);
        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btn0 || id == R.id.btn1 || id == R.id.btn2 || id == R.id.btn3 ||
            id == R.id.btn4 || id == R.id.btn5 || id == R.id.btn6 || id == R.id.btn7 ||
            id == R.id.btn8 || id == R.id.btn9) {
            Button b = (Button) v;
            if (isNewOp) {
                inputExpression.setLength(0);
                isNewOp = false;
            }
            inputExpression.append(b.getText().toString());
            tvCalcDisplay.setText(inputExpression.toString());

        } else if (id == R.id.btnDot) {
            if (isNewOp) {
                inputExpression.setLength(0);
                inputExpression.append("0");
                isNewOp = false;
            }
            if (!inputExpression.toString().contains(".")) {
                inputExpression.append(".");
                tvCalcDisplay.setText(inputExpression.toString());
            }

        } else if (id == R.id.btnClear) {
            inputExpression.setLength(0);
            firstOperand = 0;
            currentOperator = "";
            isNewOp = true;
            tvCalcDisplay.setText("0");

        } else if (id == R.id.btnPlus || id == R.id.btnMinus || id == R.id.btnMultiply || id == R.id.btnDivide) {
            Button b = (Button) v;
            if (inputExpression.length() > 0) {
                try {
                    firstOperand = Double.parseDouble(inputExpression.toString());
                } catch (NumberFormatException e) {
                    firstOperand = 0;
                }
            }
            currentOperator = b.getText().toString();
            isNewOp = true;

        } else if (id == R.id.btnEquals) {
            if (!currentOperator.isEmpty() && inputExpression.length() > 0) {
                try {
                    double secondOperand = Double.parseDouble(inputExpression.toString());
                    double result = 0;
                    boolean error = false;

                    switch (currentOperator) {
                        case "+":
                            result = firstOperand + secondOperand;
                            break;
                        case "-":
                            result = firstOperand - secondOperand;
                            break;
                        case "*":
                            result = firstOperand * secondOperand;
                            break;
                        case "/":
                            if (secondOperand != 0) {
                                result = firstOperand / secondOperand;
                            } else {
                                error = true;
                            }
                            break;
                    }

                    if (error) {
                        tvCalcDisplay.setText("Error: Div 0");
                        Toast.makeText(this, "No se puede dividir entre cero", Toast.LENGTH_SHORT).show();
                    } else {
                        String resultStr = (result == (long) result) ?
                                String.format("%d", (long) result) : String.format("%s", result);
                        tvCalcDisplay.setText(resultStr);
                        inputExpression.setLength(0);
                        inputExpression.append(resultStr);
                    }
                } catch (Exception e) {
                    tvCalcDisplay.setText("Error");
                }
                currentOperator = "";
                isNewOp = true;
            }
        }
    }
}