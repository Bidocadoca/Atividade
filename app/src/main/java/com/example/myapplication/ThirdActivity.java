package com.example.myapplication;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    private TextView textoSaudacao;
    private EditText cor;
    private Button buttonEnviarCor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        textoSaudacao = findViewById(R.id.textoSaudacao);
        cor = findViewById(R.id.cor);
        buttonEnviarCor = findViewById(R.id.buttonEnviarCor);

        // Recebe o nome enviado pela MainActivity
        String nomeRecebido = getIntent().getStringExtra("nome");

        textoSaudacao.setText(
                getString(R.string.saudacao_nome, nomeRecebido)
        );

        buttonEnviarCor.setOnClickListener(v -> {

            String corDigitada = cor.getText().toString().trim();

            if (corDigitada.isEmpty()) {
                Toast.makeText(this, R.string.erro_cor, Toast.LENGTH_SHORT).show();
                return;
            }

            // Prepara o resultado que será devolvido
            Intent resultado = new Intent();
            resultado.putExtra("cor", corDigitada);

            // Envia o resultado para a MainActivity
            setResult(RESULT_OK, resultado);

            // Fecha esta Activity e retorna à anterior
            finish();
        });
    }
}
