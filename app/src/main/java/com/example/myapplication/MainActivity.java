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
    private Button buttonCidade, buttonCor;
    private TextView pendenteCidade, pendenteCor;

    private ActivityResultLauncher<Intent> launcherCor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nome = findViewById(R.id.nome);
        buttonCidade = findViewById(R.id.buttonCidade);
        buttonCor = findViewById(R.id.buttonCor);
        pendenteCidade = findViewById(R.id.pendenteCidade);
        pendenteCor = findViewById(R.id.pendenteCor);


        launcherCor = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                resultado -> {

                    if (resultado.getResultCode() == RESULT_OK
                            && resultado.getData() != null) {

                        String cor = resultado.getData().getStringExtra("cor");
                        pendenteCor.setText("Cor escolhida: " + cor);

                    } else if (resultado.getResultCode() == RESULT_CANCELED) {

                        pendenteCor.setText("Nenhuma cor escolhida");
                    }
                }
        );


        String cidadeRecebida = getIntent().getStringExtra("cidade");

        if (cidadeRecebida != null) {
            pendenteCidade.setText("Cidade escolhida: " + cidadeRecebida);
        }


        buttonCidade.setOnClickListener(v -> {

            String nomeDigitado = nome.getText().toString().trim();

            if (nomeDigitado.isEmpty()) {
                Toast.makeText(this, "Digite seu nome", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("nome", nomeDigitado);
            startActivity(intent);
        });

        buttonCor.setOnClickListener(v -> {

            String nomeDigitado = nome.getText().toString().trim();

            if (nomeDigitado.isEmpty()) {
                Toast.makeText(this, "Digite seu nome", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(MainActivity.this, ThirdActivity.class);
            intent.putExtra("nome", nomeDigitado);
            launcherCor.launch(intent);
        });
    }
}
