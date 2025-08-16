package com.example.my_app_project;


import androidx.core.location.LocationRequestCompat;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;
@Dao
public interface DishDao {
    @Query("SELECT* FROM dish")
    List<Dish> getallDish();

    @Query("SELECT*FROM dish WHERE id= :idSelect")
    public Dish getByID(int idSelect);

    @Insert
    void insertDish(Dish dish);

    @Query("DELETE FROM dish where id= :id")
    void deleteDish(int id);

    @Insert
    void insertAll(Dish... dishes);



}
