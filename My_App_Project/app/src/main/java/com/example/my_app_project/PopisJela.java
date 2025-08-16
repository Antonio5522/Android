package com.example.my_app_project;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class PopisJela extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_dish);


        final Handler handler = new Handler();
        Executors.newSingleThreadExecutor().execute(new Runnable() {
            @Override
            public void run() {
                DishDataBase db = DishDataBase.getInstance(PopisJela.this);
                List<Dish> mylist = db.dishDao().getallDish();
             //hardkodirano podatci od liste
                Dish myDish=new Dish("jelo1",322,"hrana4.png");
               mylist.add(myDish);
                if (mylist.isEmpty()) {

                    Intent i = new Intent(PopisJela.this, Prazno.class);
                    startActivity(i);

                } else {
                    handler.post(() -> onGetMeal(mylist));
                }
            }
        });

        ImageView btnBack = findViewById(R.id.back11);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(PopisJela.this, MainActivity.class);
                startActivity(i);

            }
        });
    }

    private void onGetMeal(List<Dish> abc) {
        ArrayList<Dish> arrayList = new ArrayList<>();


        for (Dish x : abc) {
            arrayList.add(x);
        }
        ListView list = findViewById(R.id.listDish);

        ListAdapter listAdapter = new ListAdapter(this, R.layout.all_in_list, arrayList);
        list.setAdapter(listAdapter);

        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {


                Intent intent = new Intent(PopisJela.this, DetailsPlace.class);
                intent.putExtra("ID", arrayList.get(position).getId());
                startActivity(intent);

            }
        });


    }
}