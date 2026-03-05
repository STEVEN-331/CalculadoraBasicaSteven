package com.example.calculadorabasicasteven;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {


    EditText etNum1, etNum2;
    TextView txtResultado;
    Button btnSumar, btnRestar, btnMultiplicar, btnDividir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_main);


        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        txtResultado = findViewById(R.id.txtResultado);

        btnSumar = findViewById(R.id.btnSumar);
        btnRestar = findViewById(R.id.btnRestar);
        btnMultiplicar = findViewById(R.id.btnMultiplicar);
        btnDividir = findViewById(R.id.btnDividir);


        btnSumar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double n1 = Double.parseDouble(etNum1.getText().toString());
                double n2 = Double.parseDouble(etNum2.getText().toString());
                double resultado = n1 + n2;

                txtResultado.setText("RESULTADO: " + resultado);
            }
        });


        btnRestar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double n1 = Double.parseDouble(etNum1.getText().toString());
                double n2 = Double.parseDouble(etNum2.getText().toString());
                double resultado = n1 - n2;

                txtResultado.setText("RESULTADO: " + resultado);
            }
        });


        btnMultiplicar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double n1 = Double.parseDouble(etNum1.getText().toString());
                double n2 = Double.parseDouble(etNum2.getText().toString());
                double resultado = n1 * n2;

                txtResultado.setText("RESULTADO: " + resultado);
            }
        });


        btnDividir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double n1 = Double.parseDouble(etNum1.getText().toString());
                double n2 = Double.parseDouble(etNum2.getText().toString());
                double resultado = n1 / n2;

                txtResultado.setText("RESULTADO: " + resultado);
            }
        });
    }
}
