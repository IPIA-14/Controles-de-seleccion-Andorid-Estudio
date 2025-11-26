package com.juan.controles_de_seleccion;   // Cambia esto si tu package es diferente

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Ejemplo_Listenview extends AppCompatActivity  {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ejemplo_listenview);

        // 1. Enlazar el ListView del XML
        ListView listaEquipos = findViewById(R.id.listaEquipos);

        // 2. Crear el adaptador usando el string-array que ya tienes
        ArrayAdapter<CharSequence> adaptador = ArrayAdapter.createFromResource(
                this,
                R.array.equipos_futbol,
                android.R.layout.simple_list_item_1   // diseño simple y bonito
        );

        // 3. Asignar el adaptador al ListView
        listaEquipos.setAdapter(adaptador);

        // 4. (Opcional pero chulo) Cuando toques un equipo sale mensaje
        listaEquipos.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String equipo = parent.getItemAtPosition(position).toString();
                Toast.makeText(Ejemplo_Listenview.this, "¡Vamos " + equipo + "!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}