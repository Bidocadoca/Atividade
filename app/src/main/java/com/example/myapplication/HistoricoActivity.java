package com.example.myapplication;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class HistoricoActivity extends AppCompatActivity {

    private ListView listaHistorico;
    private RegistroDAO dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historico);

        listaHistorico = findViewById(R.id.listaHistorico);
        dao = new RegistroDAO(this);
    }

    @Override
    protected void onResume() {
        super.onResume();

        RegistroAdapter adapter = new RegistroAdapter(this, dao.listar());
        listaHistorico.setAdapter(adapter);
    }
}