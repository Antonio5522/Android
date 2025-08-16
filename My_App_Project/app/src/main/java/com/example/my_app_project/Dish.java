package com.example.my_app_project;
import androidx.room.Entity;

import androidx.room.PrimaryKey;
@Entity(tableName = "dish")
public class Dish {

    @PrimaryKey(autoGenerate = true)
    private  int id;
    private String name;
    private int nutritivna_vrijednosti;
    private String byteSlika;


        public Dish(String name, int vrijednost, String picture)
        {

            this.name=name;
            this.nutritivna_vrijednosti=vrijednost;
            this.byteSlika=picture;

        }
        public Dish()
        {

        }


        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getNutritivna_vrijednosti()
        {
            return nutritivna_vrijednosti;
        }
        public void setNutritivna_vrijednosti(int vrijednost)
        {
            this.nutritivna_vrijednosti=vrijednost;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getByteSlika() {
            return byteSlika;
        }

        public void setByteSlika(String byteSlika) {
            this.byteSlika = byteSlika;
        }
    }

