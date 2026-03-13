package com.example.contador;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {

    //Define as variaveis globais (obj e tela)
    private int contador = 0;
    private TextView tvContador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vincula os componentes XML com Java
        tvContador = findViewById(R.id.tvContador);
        Button btnInc = findViewById(R.id.btnIncrementar);
        Button btnDec = findViewById(R.id.btnDecrementar);

        //Eventos de click para Incrementar
        btnInc.setOnClickListener( v -> {
            contador++;
            atualizarInterface();

        });

        //Evento de click para decrementar
        btnDec.setOnClickListener( v -> {
            if(contador >0) {
                contador--;
                atualizarInterface();
            }

        });

    }

    //Metodo para centralizar e atualizar a UI

    private void atualizarInterface(){
        tvContador.setText(String.valueOf(contador));

        //regra de mudança de cor ao atingir limite de 10
        if(contador >=10 && contador <20){
            tvContador.setTextColor(Color.RED);
        } else if(contador >=20){
            tvContador.setTextColor(Color.BLUE);
        } else{
            tvContador.setTextColor(Color.BLACK);
        }
    }
}