package com.example.program.common;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.program.R;
import com.example.program.userdatabase.DBFeed;
import com.example.program.userdatabase.DBHelper;
import com.google.android.material.textfield.TextInputLayout;

public class Feedback extends AppCompatActivity {

    Button btn;
    TextInputLayout review;
    DBFeed DB1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);

        getSupportActionBar().hide();
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.my)));

        review = findViewById(R.id.review);
        btn = findViewById(R.id.btn);
        DB1 = new DBFeed(this);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String reviewd = review.getEditText().getText().toString().trim();

                Boolean insert1 = DB1.insertData(reviewd);
                Toast.makeText(Feedback.this, "Thank You ForYour feedback", Toast.LENGTH_SHORT).show();
            }
        });

    }
}