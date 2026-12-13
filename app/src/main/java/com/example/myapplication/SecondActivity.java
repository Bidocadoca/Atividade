package com.example.myapplication;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView textoSaudacao;
    private EditText cidade;
    private Button buttonEnviarCidade;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        textoSaudacao = findViewById(R.id.textoSaudacao);
        cidade = findViewById(R.id.cidade);
        buttonEnviarCidade = findViewById(R.id.buttonEnviarCidade);

        String nomeRecebido = getIntent().getStringExtra("nome");

        textoSaudacao.setText("Olá, " + nomeRecebido + "!");

        buttonEnviarCidade.setOnClickListener(v -> {

            String cidadeDigitada = cidade.getText().toString().trim();

            if (cidadeDigitada.isEmpty()) {
                Toast.makeText(this, "Digite sua cidade", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(SecondActivity.this, MainActivity.class);
            intent.putExtra("cidade", cidadeDigitada);

            startActivity(intent);
        });
    }
}
