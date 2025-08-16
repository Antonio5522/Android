package com.example.my_app_project;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListView;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class Brisanje extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.delete_dish);

        final Handler handler = new Handler();
        Executors.newSingleThreadExecutor().execute(new Runnable() {
            @Override
            public void run() {
                DishDataBase db = DishDataBase.getInstance(Brisanje.this);
                List<Dish> mylist = db.dishDao().getallDish();

                if (mylist.isEmpty()) {

                    Intent i = new Intent(Brisanje.this, Prazno.class);
                    startActivity(i);

                } else {
                    handler.post(() -> onGetMeal(mylist));
                }
            }

        });

        //vracanje na main

        ImageView btnBack = findViewById(R.id.back11);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Brisanje.this, MainActivity.class);
                startActivity(i);

            }
        });


    }

    private void onGetMeal(List<Dish> abc) {
        ArrayList<Dish> arrayList = new ArrayList<>();


        for (Dish x : abc) {
            arrayList.add(x);
        }
        ListView list=findViewById(R.id.listDish);

        ListAdapter listAdapter= new ListAdapter(this,R.layout.all_in_list,arrayList);
        list.setAdapter(listAdapter);

        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {

                Intent intent = new Intent(Brisanje.this, BrisanjeDetalji.class);
                intent.putExtra("ID", arrayList.get(position).getId());
                startActivity(intent);

            }
        });
    }
}
