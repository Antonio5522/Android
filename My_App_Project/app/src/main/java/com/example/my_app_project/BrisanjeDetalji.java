package com.example.my_app_project;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;
import java.util.concurrent.Executors;

public class BrisanjeDetalji extends AppCompatActivity {

    int idBrisanje;
    Dialog dialog1;
    Button btnCancel;
    Button btnDelete1;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_dish);


        Intent intent= getIntent();


        idBrisanje= intent.getIntExtra("ID",0);
      //  Toast.makeText(this, "ID:"+ idBrisanje, Toast.LENGTH_SHORT).show();





        final Handler handler = new Handler();
        Executors.newSingleThreadExecutor().execute(new Runnable() {
            @Override
            public void run() {
                DishDataBase db = DishDataBase.getInstance(BrisanjeDetalji.this);

                Dish myId = db.dishDao().getByID(idBrisanje);
                if (myId != null) {
                  //  Log.d("poruka", "Naziv jela: " + myId.getByteSlika());
                } else {
                   // Log.d("poruka", "Nema jela s tim ID-em: " + idBrisanje);
                }




                handler.post(() -> onGetId(myId));
            }
        });

        Button buttonBack= findViewById(R.id.button2);

        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Intent intent1= new Intent(BrisanjeDetalji.this,Brisanje.class);
                startActivity(intent1);

            }
        });

        //tipka otvara dialog nakon tog ovisno tipki biranje ili odustajnje
        Button buttonDel= findViewById(R.id.brisanje);
        dialog1=new Dialog(BrisanjeDetalji.this);
        dialog1.setContentView(R.layout.dialog);
        dialog1.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog1.getWindow().setBackgroundDrawable(getDrawable(R.drawable.custom_bg_dialog));
        dialog1.setCancelable(false);
        btnDelete1=dialog1.findViewById(R.id.delete123);
        btnCancel=dialog1.findViewById(R.id.dontDelete);

        buttonDel.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                dialog1.show();

//zatovri dialog
                btnCancel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        dialog1.dismiss();

                    }
                });
                //brisanje
                btnDelete1.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v)
                    {
                        final Handler handler = new Handler();
                        Executors.newSingleThreadExecutor().execute(new Runnable() {
                            @Override
                            public void run() {
                                DishDataBase db = DishDataBase.getInstance(BrisanjeDetalji.this);

                                db.dishDao().deleteDish(idBrisanje);


                            }
                        });

                        Toast.makeText(BrisanjeDetalji.this,"Izbrisan id: "+ idBrisanje,Toast.LENGTH_SHORT).show();
                        Intent i= new Intent(BrisanjeDetalji.this,MainActivity.class);
                        startActivity(i);

                    }
                });


            }
        });
    }



    private void onGetId(Dish dish)
    {

        TextView dishName = findViewById(R.id.DishDetailsName);
        ImageView img = findViewById(R.id.pictureDish);
        TextView nutr = findViewById(R.id.kalorije);
        String imeSlike=dish.getByteSlika();
        Log.d("novo poruka prije uvjeta:", imeSlike);

        if(imeSlike==null)
        {

            dishName.setText(dish.getName());
            nutr.setText(String.valueOf(dish.getNutritivna_vrijednosti()));
            img.setImageResource(R.drawable.outline_add_to_queue_24);
            //Log.d("novo poruka:", dish.getName());

        }

        else
        {
            dishName.setText(dish.getName());
            nutr.setText(String.valueOf(dish.getNutritivna_vrijednosti()));
            AssetManager assetManager = getAssets();

            try {
                //Log.d("novo poruka:", imeSlike);
                InputStream istr = assetManager.open(imeSlike);
                Bitmap bitmap = BitmapFactory.decodeStream(istr);
                img.setImageBitmap(bitmap);
                istr.close();
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(BrisanjeDetalji.this, "Greška pri učitavanju slike", Toast.LENGTH_SHORT).show();
            }

        }
    }
}
