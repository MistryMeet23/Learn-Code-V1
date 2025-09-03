package com.example.program.userdatabase;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.program.common.Home;
import com.example.program.R;
import com.google.android.material.textfield.TextInputLayout;

public class fpass extends AppCompatActivity {
    TextInputLayout username, password, password1;
    DBHelper DB;
    Button rstpass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fpass);
        username = findViewById(R.id.ffusername_input);
        password = findViewById(R.id.fpassword_input);
        password1 = findViewById(R.id.fpassword_input1);
        rstpass = findViewById(R.id.rsrt_btn);
        DB = new DBHelper(this);

        getSupportActionBar().hide();

        rstpass.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String pass = password.getEditText().getText().toString();
                String pass1 = password1.getEditText().getText().toString();
                String u_name = username.getEditText().getText().toString();

                if (!u_name.isEmpty()) {
                    username.setError(null);
                    username.setErrorEnabled(false);
                    if (!pass.isEmpty()) {
                        password.setError(null);
                        password.setErrorEnabled(false);
                        if (pass.equals(pass1)) {
                            password1.setError(null);
                            password1.setErrorEnabled(false);
                            {
                                Boolean uname = DB.checkusername(u_name);
                                if (uname) {
                                    Boolean upass = DB.upassword(u_name, pass);
                                    if (upass) {
                                        Toast.makeText(fpass.this, "Password reset successfully", Toast.LENGTH_SHORT).show();
                                        Intent intent = new Intent(fpass.this, Home.class);
                                        startActivity(intent);
                                    } else {
                                        Toast.makeText(fpass.this, "Something went wrong", Toast.LENGTH_SHORT).show();
                                        Intent intent = new Intent(fpass.this, Home.class);
                                        startActivity(intent);
                                    }
                                } else {
                                    Toast.makeText(fpass.this, "Username not exists! Please sign up", Toast.LENGTH_LONG).show();
                                }
                            }
                        } else {
                            password1.setError("Passwords not matched");
                        }
                    } else {
                        password.setError("Please enter password");
                    }

                } else {
                    username.setError("Plase enter username");
                }
            }
        });
    }
}