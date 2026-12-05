package com.example.tp22.helper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "g1.sqlite";
    public static final int DATABASE_VERSION = 1;
    public static final String TABLE_USER = "users";
    public static final String TABLE_USER_ID = "id";
    public static final String TABLE_USER_NOMPRENOM = "nomprenom";
    public static final String TABLE_USER_EMAIL = "email";
    public static final String TABLE_USER_PASSWORD = "password";
    public static final String TABLE_USER_GENRE = "genre";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        String create_table_user = "CREATE TABLE " + TABLE_USER + " ( " +
                TABLE_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                TABLE_USER_NOMPRENOM + " TEXT NOT NULL , " +
                TABLE_USER_EMAIL + " TEXT NOT NULL , " +
                TABLE_USER_PASSWORD + " TEXT NOT NULL , " +
                TABLE_USER_GENRE + " TEXT NOT NULL ); ";

        db.execSQL(create_table_user);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
    }
    @Override
    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
