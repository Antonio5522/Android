package com.example.my_app_project;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "daily_calories")
public class DailyCalories {

    @PrimaryKey
    @NonNull
    public String date; // npr. "2024-08-01"

    public int totalCalories;

    public DailyCalories()
    {

    }

    public DailyCalories(String datum, int kalorije)
    {
        this.date=datum;
        this.totalCalories=kalorije;
    }


}
