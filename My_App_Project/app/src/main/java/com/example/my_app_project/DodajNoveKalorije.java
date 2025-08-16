package com.example.my_app_project;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;

import java.io.ByteArrayOutputStream;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;


public class DodajNoveKalorije extends AppCompatActivity {

    private Spinner spinnerJela;
    private TextView tvImeJela, tvKalorije, textDatum;

    private List<Dish> listaJela;
    private DishDataBase db;
    Button spinnerDatum;

    String date;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dodaj_nove_kalorije);

        spinnerDatum=findViewById(R.id.spinnerDatum);
        spinnerJela = findViewById(R.id.spinnerJela);
        tvImeJela = findViewById(R.id.tvImeJela);
        tvKalorije = findViewById(R.id.tvKalorije);
        textDatum=findViewById(R.id.textDatum);
        Button buttonBack= findViewById(R.id.button2);
//otvori Datum picker
        spinnerDatum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MaterialDatePicker<Long> materialDatePicker=MaterialDatePicker.Builder.datePicker()
                        .setTitleText("Select Date").setSelection(MaterialDatePicker.todayInUtcMilliseconds()).build();
                materialDatePicker.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener<Long>() {
                    @Override
                    public void onPositiveButtonClick(Long selection) {
                        date = new SimpleDateFormat("dd-MM-yyyy", Locale.GERMAN)
                                .format(new Date(selection));
                        textDatum.setText(date);

                    }
                });

                materialDatePicker.show(getSupportFragmentManager(), "tag");

            }
        });


        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Intent intent1= new Intent(DodajNoveKalorije.this,MainActivity.class);
                startActivity(intent1);

            }
        });

        db = DishDataBase.getInstance(this);

        // Učitavanje jela iz baze u pozadinskoj niti
        Executors.newSingleThreadExecutor().execute(() -> {
            listaJela = db.dishDao().getallDish(); // dohvati sve podateke za jela getallDish() u dishDao

            // Puni spinner na glavnoj niti
            runOnUiThread(() -> {
                List<String> imenaJela = new ArrayList<>();
                for (Dish d : listaJela) {
                    imenaJela.add(d.getName()); // prilagodeno ime
                }
                ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, imenaJela);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinnerJela.setAdapter(adapter);

                // Postavi listener za odabir
                spinnerJela.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                        Dish odabranoJelo = listaJela.get(position);
                        tvImeJela.setText("Ime jela: " + odabranoJelo.getName());
                        String tt= String.valueOf(odabranoJelo.getNutritivna_vrijednosti());
                        tvKalorije.setText(tt);
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                        tvImeJela.setText("");
                        tvKalorije.setText("");
                    }
                });
            });
        });
    }

    public void dodajKalorije(View v)
    {

        String kalorijeString = tvKalorije.getText().toString();
        int kalorije = Integer.parseInt(kalorijeString);
        DailyCalories dailyCalories= new DailyCalories(date, kalorije);
        Executors.newSingleThreadExecutor().execute(new Runnable() {
            @Override
            public void run()
            {
                //dohvacanje podataka po datumu
                DishDataBase dishDataBase=DishDataBase
                        .getInstance(DodajNoveKalorije.this);

                DailyCalories zapis = dishDataBase.dailyCaloriesDao().getByDate(date);

                if (zapis == null) {
                    // Nema unosa za taj datum - napravi novi

                    dishDataBase.dailyCaloriesDao().insert(dailyCalories);
                     // Toast i Intent moraš na UI threadu:
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(DodajNoveKalorije.this, "Uspjesno dodano u bp", Toast.LENGTH_SHORT).show();

                            Intent intent = new Intent(DodajNoveKalorije.this, MainActivity.class);
                            startActivity(intent);
                        }
                    });


                } else {
                        int x=dailyCalories.totalCalories;
                        int y= zapis.totalCalories;
                    int ukupno = x + y;
                    Log.d("prijasnji unos: " , String.valueOf(x));
                    Log.d("sadasnji unos: " , String.valueOf(y));
                    Log.d("ukupan unos: " , String.valueOf(ukupno));



                    //kontrola kalorija
                    if (ukupno>400)
                    {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(DodajNoveKalorije.this, "Nedozvoljen unos", Toast.LENGTH_SHORT).show();

                            }
                        });
                    }
                    else {
                        zapis.totalCalories = ukupno;

                        dishDataBase.dailyCaloriesDao().update(zapis);
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(DodajNoveKalorije.this, "Uspjesna izmjena u bp", Toast.LENGTH_SHORT).show();

                                Intent intent = new Intent(DodajNoveKalorije.this, MainActivity.class);
                                startActivity(intent);
                            }
                        });
                    }
                }
            }
        });


    }
}


