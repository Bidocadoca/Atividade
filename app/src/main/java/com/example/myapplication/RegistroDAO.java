package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class RegistroDAO {

    private BancoHelper bancoHelper;

    public RegistroDAO(Context context) {
        bancoHelper = new BancoHelper(context);
    }

    public void adicionar(Registro registro) {
        SQLiteDatabase db = bancoHelper.getWritableDatabase();

        try {
            ContentValues valores = new ContentValues();
            valores.put("nome", registro.getNome());
            valores.put("cidade", registro.getCidade());
            valores.put("cor", registro.getCor());

            db.insert("registros", null, valores);
        } finally {
            db.close();
        }
    }

    public List<Registro> listar() {
        List<Registro> lista = new ArrayList<>();
        SQLiteDatabase db = bancoHelper.getReadableDatabase();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(
                    "SELECT nome, cidade, cor FROM registros ORDER BY nome ASC",
                    null
            );

            while (cursor.moveToNext()) {
                String nome = cursor.getString(0);
                String cidade = cursor.getString(1);
                String cor = cursor.getString(2);

                lista.add(new Registro(nome, cidade, cor));
            }
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return lista;
    }
}