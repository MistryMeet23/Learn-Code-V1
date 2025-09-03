package com.example.program.userdatabase;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.program.R;
import com.google.android.material.textfield.TextInputLayout;

public class Signup extends AppCompatActivity {

    TextInputLayout fullname, username, email, phone, password;
    DBHelper DB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.signup);

        //getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);

        getSupportActionBar().hide();

        fullname = findViewById(R.id.fullname_input);
        email = findViewById(R.id.email_input);
        username = findViewById(R.id.username_input);
        phone = findViewById(R.id.phone_input);
        password = findViewById(R.id.password_input);
        DB = new DBHelper(this);

    }

    public void Login(View view) {
        Intent intent = new Intent(Signup.this, Login.class);
        startActivity(intent);
        finish();
    }

    public void registeronclick(View view) {
        String f_name = fullname.getEditText().getText().toString();
        String e_mail = email.getEditText().getText().toString();
        String u_name = username.getEditText().getText().toString();
        String pass = password.getEditText().getText().toString();
        String p_hone = phone.getEditText().getText().toString();

        if (!f_name.isEmpty()) {
            fullname.setError(null);
            fullname.setErrorEnabled(false);
            if (!e_mail.isEmpty()) {
                username.setError(null);
                username.setErrorEnabled(false);
                if (!u_name.isEmpty()) {
                    email.setError(null);
                    email.setErrorEnabled(false);
                    if (!pass.isEmpty()) {
                        phone.setError(null);
                        phone.setErrorEnabled(false);
                        if (!p_hone.isEmpty()) {
                            password.setError(null);
                            password.setErrorEnabled(false);
                            if (e_mail.matches("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$")) {

                                Boolean checkuser = DB.checkusername(u_name);
                                if (checkuser == false) {
                                    Boolean insert = DB.insertData(u_name, pass);
                                    Toast.makeText(this, "Registered Successfully", Toast.LENGTH_SHORT).show();
                                    Intent intent = new Intent(Signup.this, Login.class);
                                    startActivity(intent);
                                    finish();
                                } else if (checkuser == true) {
                                    Toast.makeText(this, "User Already Exists", Toast.LENGTH_SHORT).show();
                                } else {
                                    Toast.makeText(this, "Registration Failed", Toast.LENGTH_SHORT).show();
                                }

                            } else {
                                email.setError("Invalid email");
                            }
                        } else {
                            phone.setError("Please enter valid phone number");
                        }

                    } else {
                        password.setError("Please enter valid password");
                    }

                } else {
                    username.setError("Please enter valid username");
                }

            } else {
                email.setError("Please enter valid email");
            }

        } else {
            fullname.setError("Please Enter Fullname");
        }
    }
}