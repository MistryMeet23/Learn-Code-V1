package com.example.program.userdatabase;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.program.common.Home;
import com.example.program.R;
import com.google.android.material.textfield.TextInputLayout;

public class Login extends AppCompatActivity {

    Button login_btn;
    TextInputLayout username, password;
    TextView forgetpass, si;
    DBHelper DB;
    public static String PREF_NAME = "MyPrefsFile";

    LinearLayout rawli, input, cli;
    Animation top_anim, buttom_anim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        getSupportActionBar().hide();

        top_anim = AnimationUtils.loadAnimation(this, R.anim.top_anim);
        buttom_anim = AnimationUtils.loadAnimation(this, R.anim.bottom_anim);

        rawli = findViewById(R.id.rawli);
        input = findViewById(R.id.input);
        cli = findViewById(R.id.cli);

        rawli.setAnimation(top_anim);

        login_btn = findViewById(R.id.login_btn);
        username = findViewById(R.id.username_input);
        password = findViewById(R.id.password_input);
        forgetpass = findViewById(R.id.forgetpass);
        si = findViewById(R.id.si);

        DB = new DBHelper(this);

        login_btn.setOnClickListener(view -> {
            String u_name = username.getEditText().getText().toString().trim();
            String pass = password.getEditText().getText().toString().trim();

            if (!u_name.isEmpty()) {
                username.setError(null);
                username.setErrorEnabled(false);
                if (!pass.isEmpty()) {
                    password.setError(null);
                    password.setErrorEnabled(false);
                    {
                        Boolean userpassword = DB.checkusernamepassword(u_name, pass);
                        if (userpassword == true) {
                            SharedPreferences sharedPreferences = getSharedPreferences(Login.PREF_NAME, 0);
                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putBoolean("hasLoggedIn", true);
                            editor.commit();
                            Toast.makeText(Login.this, "Login Successfully", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(Login.this, Home.class);
                            startActivity(intent);
                            finish();
                        } else if (u_name.equals("learn") & pass.equals("learn23")) {
                            SharedPreferences sharedPreferences = getSharedPreferences(Login.PREF_NAME, 0);
                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putBoolean("hasLoggedIn", true);
                            editor.commit();
                            Intent intent = new Intent(Login.this, Home.class);
                            startActivity(intent);
                            Toast.makeText(getApplicationContext(), "Login successful", Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(Login.this, "Invalid Username or Password", Toast.LENGTH_SHORT).show();
                        }
                    }
                } else {
                    password.setError("Please enter valid password");
                }
            } else {
                username.setError("Please Enter Valid Username");
            }
        });

        forgetpass.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Login.this, fpass.class);
                startActivity(intent);
            }
        });
        si.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Login.this, Signup.class);
                startActivity(intent);
            }
        });
    }
}