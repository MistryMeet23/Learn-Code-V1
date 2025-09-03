package com.example.program.common;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.example.program.R;
import com.example.program.appdatabase.Model2;
import com.example.program.appdatabase.adapter2;
import com.example.program.appdatabase.apicontrol;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity2 extends AppCompatActivity {

    TextView id;
    RecyclerView rvdata;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);


        id = findViewById(R.id.id);
        rvdata = findViewById(R.id.rvdata);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.my)));

        Intent intent = getIntent();

        String name = intent.getExtras().getString("name");
        String aid = intent.getExtras().getString("id");

        getSupportActionBar().setTitle(name);

        id.setText(aid);

        proceesdata(aid);

        LinearLayoutManager lm = new LinearLayoutManager(MainActivity2.this, LinearLayoutManager.VERTICAL, false);
        rvdata.setLayoutManager(lm);
        rvdata.setItemAnimator(new DefaultItemAnimator());
    }

    private void proceesdata(String aid) {

        Call<List<Model2>> call = apicontrol
                .getInstance()
                .getapi()
                .getlink(Integer.parseInt(aid));

        call.enqueue(new Callback<List<Model2>>() {
            @Override
            public void onResponse(@NonNull Call<List<Model2>> call, @NonNull Response<List<Model2>> response) {
                List<Model2> link = response.body();
                adapter2 adapter2 = new adapter2(link, getApplicationContext());
                rvdata.setAdapter(adapter2);
            }

            @Override
            public void onFailure(@NonNull Call<List<Model2>> call, Throwable t) {
                Toast.makeText(getApplicationContext(), t.toString(), Toast.LENGTH_LONG).show();
            }
        });
    }
}