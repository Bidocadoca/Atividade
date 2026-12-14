package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText nome;
    private Button buttonCidade, buttonCor, buttonSalvar;
    private TextView pendenteCidade, pendenteCor;

    private String cidadeSelecionada, corSelecionada;

    private ActivityResultLauncher<Intent> launcherCidade;
    private ActivityResultLauncher<Intent> launcherCor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nome = findViewById(R.id.nome);
        buttonCidade = findViewById(R.id.buttonCidade);
        buttonCor = findViewById(R.id.buttonCor);
        buttonSalvar = findViewById(R.id.buttonSalvar);
        pendenteCidade = findViewById(R.id.pendenteCidade);
        pendenteCor = findViewById(R.id.pendenteCor);

        launcherCidade = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                resultado -> {
                    if (resultado.getResultCode() == RESULT_OK
                            && resultado.getData() != null) {
                        cidadeSelecionada = resultado.getData().getStringExtra("cidade");
                        pendenteCidade.setText("Cidade escolhida: " + cidadeSelecionada);
                    }
                }
        );

        launcherCor = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                resultado -> {
                    if (resultado.getResultCode() == RESULT_OK
                            && resultado.getData() != null) {
                        corSelecionada = resultado.getData().getStringExtra("cor");
                        pendenteCor.setText("Cor escolhida: " + corSelecionada);
                    }
                }
        );

        buttonCidade.setOnClickListener(v -> {
            String nomeDigitado = nome.getText().toString().trim();

            if (nomeDigitado.isEmpty()) {
                Toast.makeText(this, "Digite seu nome", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(this, SecondActivity.class);
            intent.putExtra("nome", nomeDigitado);
            launcherCidade.launch(intent);
        });

        buttonCor.setOnClickListener(v -> {
            String nomeDigitado = nome.getText().toString().trim();

            if (nomeDigitado.isEmpty()) {
                Toast.makeText(this, "Digite seu nome", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(this, ThirdActivity.class);
            intent.putExtra("nome", nomeDigitado);
            launcherCor.launch(intent);
        });

        buttonSalvar.setOnClickListener(v -> {
            String nomeDigitado = nome.getText().toString().trim();

            if (nomeDigitado.isEmpty() || cidadeSelecionada == null || corSelecionada == null) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                return;
            }

            Registro registro = new Registro(nomeDigitado, cidadeSelecionada, corSelecionada);
            RegistroDAO dao = new RegistroDAO(this);
            dao.adicionar(registro);

            Toast.makeText(this, "Registro salvo!", Toast.LENGTH_SHORT).show();
        });

        Button buttonHistorico = findViewById(R.id.buttonHistorico);

        buttonHistorico.setOnClickListener(v -> {
            Intent intent = new Intent(this, HistoricoActivity.class);
            startActivity(intent);
        });
    }
}