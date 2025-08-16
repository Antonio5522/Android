package com.example.my_app_project;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class ListAdapter extends ArrayAdapter<Dish>
{
    private  Context mycontext;

    private int mResl;

    public  ListAdapter(@NonNull Context context, int res, @NonNull ArrayList<Dish>dishs)
    {
        super(context,res,dishs);
        this.mycontext=context;
        this.mResl=res;


    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater layoutInflater=LayoutInflater.from(mycontext);

        convertView=layoutInflater.inflate(mResl,parent,false);
        TextView dish= convertView.findViewById(R.id.dishName);

        TextView description =convertView.findViewById(R.id.vrijednosti);

        dish.setText(getItem(position).getName());


        return convertView;
    }
}
