package com.example.my_app_project;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
@Dao
public interface DailyCaloriesDao {
    @Insert
    void insert(DailyCalories dailyCalories);

    @Update
    void update(DailyCalories dailyCalories);

    @Query("SELECT * FROM daily_calories WHERE date = :date LIMIT 1")
    DailyCalories getByDate(String date);
}
