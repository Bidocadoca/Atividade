package com.example.myapplication;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class RegistroAdapter extends ArrayAdapter<Registro> {

    public RegistroAdapter(Context context, List<Registro> registros) {
        super(context, android.R.layout.simple_list_item_1, registros);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        TextView texto = (TextView) super.getView(position, convertView, parent);

        Registro registro = getItem(position);

        texto.setText(
                "Nome: " + registro.getNome() +
                        "\nCidade: " + registro.getCidade() +
                        "\nCor: " + registro.getCor()
        );

        return texto;
    }
}