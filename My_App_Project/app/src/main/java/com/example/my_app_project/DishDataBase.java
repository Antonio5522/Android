package com.example.my_app_project;


import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.Executors;

@Database(entities = {Dish.class,DailyCalories.class}, exportSchema = false, version = 2)
public abstract class DishDataBase extends RoomDatabase
{
    private static final String DATABASE_NAME = "db_Dish";
    private static DishDataBase dishDataBase;
    public static synchronized DishDataBase getInstance(final Context context) {
        if(dishDataBase == null) {
            dishDataBase = Room
                    .databaseBuilder(context.getApplicationContext(), DishDataBase.class, DATABASE_NAME)
                    .addCallback(new Callback() {
                        @Override
                        public void onCreate(@NonNull SupportSQLiteDatabase db) {
                            super.onCreate(db);
                            Executors.newSingleThreadExecutor().execute(new Runnable()
                            {
                                @Override
                                public void run() {


                                }
                            });
                        }
                    })
                    .build();
        }

        return dishDataBase;
    }

    public abstract DishDao dishDao();
    public  abstract  DailyCaloriesDao dailyCaloriesDao();
}
