package com.example.program.userdatabase;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBFeed extends SQLiteOpenHelper {

    public static final String DBNAME = "Feedback.db";

    public DBFeed(Context context) {
        super(context, "Feedback.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase MyDb) {
        MyDb.execSQL("create table feedback(review TEXT)");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    public Boolean insertData(String review) {
        SQLiteDatabase MyDb = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("review", review);

        long result = MyDb.insert("feedback", null, cv);
        return result != -1;
    }
}
