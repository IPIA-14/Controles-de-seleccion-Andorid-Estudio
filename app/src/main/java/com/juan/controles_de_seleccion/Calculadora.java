package com.juan.controles_de_seleccion;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.app.AppCompatActivity;

public class Calculadora extends AppCompatActivity {

    //declaramos

    EditText edPagar, edProducto, edDescuento;
    RadioGroup rgVenta;
    RadioButton rbTv, rbRad;
    CheckBox chDescuento;
    Button btnCalcular;

    double precioTelevisor = 100000.0;
    double precioRadio = 50000.0;
    int descuento = 10;
    double resultadoDescuento = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculadora);

        rgVenta = findViewById(R.id.rgVenta);
        edProducto = findViewById(R.id.edProducto);
        chDescuento = findViewById(R.id.chxDescuento);
        edDescuento = findViewById(R.id.edDescuentoo);
        edPagar = findViewById(R.id.edPagar);
        btnCalcular = findViewById(R.id.btncalcular);


        rgVenta.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                if (checkedId == R.id.rbTv){
                    edProducto.setText(String.format("%s", precioTelevisor));
                    resultadoDescuento = precioTelevisor * descuento / 100;;
                }
                else{
                    edProducto.setText(String.format("%s",precioRadio));
                    resultadoDescuento = precioTelevisor * descuento / 100;;
                }
            }
        });

        chDescuento.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (isChecked){
                    edDescuento.setText(String.format("%s", resultadoDescuento));
                }
                else{
                    edDescuento.setText("");
                }
            }
        });

        btnCalcular.setOnClickListener(view ->{
            if (chDescuento.isChecked()){
                double precio = Double.parseDouble(edProducto.getText().toString());
                double descuento = Double.parseDouble(edDescuento.getText().toString());
                double total = precio - descuento;
                Toast.makeText(this, "Descuento aplicado", Toast.LENGTH_SHORT).show();
                edPagar.setText(String.format("%s", total));
            }
            else{
                double total = Double.parseDouble(edProducto.getText().toString());
                Toast.makeText(this, "No se aplicó descuento", Toast.LENGTH_SHORT).show();
                edPagar.setText(String.format("%s", total));

            }
        });



    }
}