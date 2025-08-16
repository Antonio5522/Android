package com.example.my_app_project;

import static java.lang.Integer.parseInt;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Dao;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
//dodavanje novog jela u bazu sa vrijednosti
public class DodajJelo extends AppCompatActivity {
    Spinner spinner;
    ImageView imageViewOdabrana;
    List<String> listaImenaSlika;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_meal);

        spinner = findViewById(R.id.spinnerSlike);
        imageViewOdabrana = findViewById(R.id.imageViewOdabrana);

        listaImenaSlika = dohvatiSveSlikeIzAsseta();

        SlikaAdapter adapter = new SlikaAdapter(this, listaImenaSlika);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String imeSlike = listaImenaSlika.get(position);
                try {
                    InputStream is = getAssets().open(imeSlike);
                    Bitmap bitmap = BitmapFactory.decodeStream(is);
                    imageViewOdabrana.setImageBitmap(bitmap);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

//dohvacanje slika iz asset mape b
    private List<String> dohvatiSveSlikeIzAsseta() {
        List<String> lista = new ArrayList<>();
        try {
            String[] fajlovi = getAssets().list("");
            for (String ime : fajlovi) {
                if (ime.endsWith(".jpg") || ime.endsWith(".png") || ime.endsWith(".jpeg")) {
                    lista.add(ime);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lista;
    }


    //spremanje u bp
    public void dodajJelo(View v)
    {
        EditText dodajime=findViewById(R.id.ime);
        EditText vrijednost=findViewById(R.id.vrijednostN);
        //ako je broj vrijednosti veci od 1000 po obroku vrati gresku
        String unosBroja=vrijednost.getText().toString();
        String imeJela=dodajime.getText().toString();
        String imeSLike = spinner.getSelectedItem().toString();
        int br= Integer.parseInt(unosBroja);
        if(br>1000|| br==0)
        {
            Toast.makeText(this,"Unesna vrijednost kalorija nije dozovljena\n pokusajte opet\n dozvoljeno 999 i vece od 0" ,Toast.LENGTH_SHORT).show();
            return;

        }
        if(imeJela.length()<2)
        {
            Toast.makeText(this,"Unesna vrijednost za ime nije dozovljena\n pokusajte opet\n minimalno 3 slova" ,Toast.LENGTH_SHORT).show();
            return;
        }
        else
        {
            Executors.newSingleThreadExecutor().execute(new Runnable() {
                @Override
                public void run()
                {
                    //umetanje u bazu kod
                    DishDataBase dishDataBase=DishDataBase
                            .getInstance(DodajJelo.this);

                    Dish dish = new Dish(imeJela,br, imeSLike);

                    dishDataBase.dishDao().insertDish(dish);

                }
            });

            Toast.makeText(this,"User successfully added in db",Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);

        }



    }



}
