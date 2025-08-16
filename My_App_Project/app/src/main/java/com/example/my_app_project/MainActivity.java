package com.example.my_app_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void dodajJelo(View v){

        Intent intent = new Intent(this, DodajJelo.class);
        startActivity(intent);
    }

    public void popisJela(View v){
        Intent intent = new Intent(this, PopisJela.class);
        startActivity(intent);
    }

    public void statstika(View v){
        Intent intent= new Intent(this, Statistika.class);
        startActivity(intent);
    }
    public void brisanje(View v){
        Intent intent= new Intent(this, Brisanje.class);
        startActivity(intent);
    }

    public  void dodajNoveKalorije(View v){
        Intent intent= new Intent(this, DodajNoveKalorije.class);
        startActivity(intent);

    }
}