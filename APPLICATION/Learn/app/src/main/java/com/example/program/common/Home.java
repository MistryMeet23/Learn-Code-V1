package com.example.program.common;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.program.R;
import com.example.program.appdatabase.Model;
import com.example.program.appdatabase.apicontrol;
import com.example.program.appdatabase.myadapter;
import com.example.program.userdatabase.Login;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Home extends AppCompatActivity {

    RecyclerView rv;
    TextView lan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.my)));

        lan = findViewById(R.id.lan);
        rv = findViewById(R.id.rv);

        proceesdata();

        LinearLayoutManager lm = new LinearLayoutManager(Home.this, LinearLayoutManager.VERTICAL, false);
        rv.setLayoutManager(lm);
        rv.setItemAnimator(new DefaultItemAnimator());
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.menu, menu);
        return true;
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {

            case R.id.logout:

                Toast.makeText(this, "Logout successfully", Toast.LENGTH_SHORT).show();
                SharedPreferences sharedPreferences = getSharedPreferences(Login.PREF_NAME, 0);
                SharedPreferences.Editor editor = sharedPreferences.edit();

                editor.putBoolean("hasLoggedIn", false);
                editor.commit();

                Intent i = new Intent(Home.this, Login.class);
                startActivity(i);
                finish();
                return true;

            case R.id.review:
                Intent intent = new Intent(Home.this, Feedback.class);
                startActivity(intent);

            default:
                return super.onOptionsItemSelected(item);
        }
    }

    public void proceesdata() {

        Call<List<Model>> call = apicontrol
                .getInstance()
                .getapi()
                .getdata();

        call.enqueue(new Callback<List<Model>>() {
            @Override
            public void onResponse(Call<List<Model>> call, Response<List<Model>> response) {
                List<Model> data = response.body();
                myadapter myadapter = new myadapter(data, getApplicationContext());
                rv.setAdapter(myadapter);
            }

            @Override
            public void onFailure(Call<List<Model>> call, Throwable t) {
                Toast.makeText(getApplicationContext(), t.toString(), Toast.LENGTH_LONG).show();
            }
        });
    }
}