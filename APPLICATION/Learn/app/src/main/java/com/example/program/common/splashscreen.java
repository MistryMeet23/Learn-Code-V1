package com.example.program.common;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;

import androidx.appcompat.app.AppCompatActivity;

import com.example.program.R;
import com.example.program.userdatabase.Login;

@SuppressLint("CustomSplashScreen")
public class splashscreen extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.splash_screen);
        getSupportActionBar().hide();

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                SharedPreferences sharedPreferences = getSharedPreferences(Login.PREF_NAME, 0);
                boolean hasLogin = sharedPreferences.getBoolean("hasLoggedIn", false);

                if (hasLogin) {
                    Intent intent = new Intent(splashscreen.this, Home.class);
                    startActivity(intent);
                    finish();
                } else {
                    Intent intent = new Intent(splashscreen.this, Login.class);
                    startActivity(intent);
                    finish();
                }
            }
        }, 4000);
    }
}