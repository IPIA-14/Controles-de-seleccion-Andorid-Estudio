package com.juan.controles_de_seleccion;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    //declaramos todos los componentes
    EditText edNombre, edApellido;
    Spinner spColegios;
    RadioGroup rgGenero;
    RadioButton rbFemenino, rbMasculino;
    CheckBox chLeer, chSeries, chEscribir, chDormir;
    Button btnVerResultados;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edNombre = findViewById(R.id.edNombre);
        edApellido = findViewById(R.id.edApellido);
        spColegios = findViewById(R.id.spColegios);
        rgGenero = findViewById(R.id.rgGenero);
        rbFemenino = findViewById(R.id.rbFemenino);
        rbMasculino = findViewById(R.id.rbMasculino);
        chLeer = findViewById(R.id.chxLeer);
        chEscribir = findViewById(R.id.chxEscribir);
        chDormir = findViewById(R.id.chxDormir);
        chSeries = findViewById(R.id.Series);
        btnVerResultados = findViewById(R.id.btnVerResultados);

        btnVerResultados.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Presonaste el boton", Toast.LENGTH_SHORT).show();
            }
        });

        spColegios.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(MainActivity.this, "selecciono" + position, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        rgGenero.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                if(checkedId == R.id.rbFemenino){
                    Toast.makeText(MainActivity.this, "Usted es Mujer", Toast.LENGTH_SHORT).show();
                }
                else {
                    Toast.makeText(MainActivity.this, "USted es Hombre", Toast.LENGTH_SHORT).show();
                }
            }
        });

        chDormir.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if(isChecked){
                    Toast.makeText(MainActivity.this, "Usted esta durmiendo", Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(MainActivity.this, "Usted no esta durmiendo, esta trabajando", Toast.LENGTH_SHORT).show();
                }
            }
        });
        chLeer.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if(isChecked){
                    Toast.makeText(MainActivity.this, "Usted esta eeyendo", Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(MainActivity.this, "Usted no esta leyendo", Toast.LENGTH_SHORT).show();
                }
            }
        });
        chSeries.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if(isChecked){
                    Toast.makeText(MainActivity.this, "Usted esta viendo series, parchadit0", Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(MainActivity.this, "Usted no esta viendo series, esta trabajando", Toast.LENGTH_SHORT).show();
                }
            }
        });
        chEscribir.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if(isChecked){
                    Toast.makeText(MainActivity.this, "Usted esta Escribiendo", Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(MainActivity.this, "Usted no esta escribiendo, esta jugando", Toast.LENGTH_SHORT).show();
                }
            }
        });


    }
    public void calculadora(View view){
        Intent MoverActivity = new Intent(MainActivity.this, Calculadora.class);
        startActivity(MoverActivity);
    }
    public void listen(View view){
        Intent MoverActivity = new Intent(MainActivity.this, Ejemplo_Listenview.class);
        startActivity(MoverActivity);
    }
}