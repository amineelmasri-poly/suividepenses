package com.example.tp22.manager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.widget.Toast;

import com.example.tp22.helper.DatabaseHelper;
import static com.example.tp22.helper.DatabaseHelper.TABLE_USER;
import static com.example.tp22.helper.DatabaseHelper.TABLE_USER_EMAIL;
import static com.example.tp22.helper.DatabaseHelper.TABLE_USER_GENRE;
import static com.example.tp22.helper.DatabaseHelper.TABLE_USER_ID;
import static com.example.tp22.helper.DatabaseHelper.TABLE_USER_NOMPRENOM;
import static com.example.tp22.helper.DatabaseHelper.TABLE_USER_PASSWORD;
import com.example.tp22.model.User;

import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private DatabaseHelper dbh;
    private SQLiteDatabase db;

    public UserManager(Context context) {
        dbh = new DatabaseHelper(context);
    }

    private SQLiteDatabase getWritableDb() {
        if (db == null || !db.isOpen() || db.isReadOnly()) {
            db = dbh.getWritableDatabase();
        }
        return db;
    }

    private SQLiteDatabase getReadableDb() {
        if (db == null || !db.isOpen()) {
            db = dbh.getReadableDatabase();
        }
        return db;
    }

    public void openDatabase(Context context) {
        try {
            getWritableDb();
        } catch (SQLiteException e) {
            Toast.makeText(context, "Erreur de connexion", Toast.LENGTH_SHORT).show();
            throw new RuntimeException(e);
        }
    }

    public void closeDatabase() {
        if (db != null && db.isOpen()) {
            db.close();
        }
        if (dbh != null) {
            dbh.close();
        }
    }

    public long add(User user) {
        SQLiteDatabase database = getWritableDb();
        ContentValues values = new ContentValues();
        values.put(TABLE_USER_NOMPRENOM, user.getNomprenom());
        values.put(TABLE_USER_EMAIL, user.getEmail());
        values.put(TABLE_USER_PASSWORD, user.getPassword());
        values.put(TABLE_USER_GENRE, user.getGenre());
        return database.insert(TABLE_USER, null, values);
    }

    public User VerifyLogin(String email, String password) {
        SQLiteDatabase database = getReadableDb();
        User user = null;
        Cursor cursor = null;
        try {
            cursor = database.query(
                    TABLE_USER,
                    null,
                    TABLE_USER_EMAIL + " = ? AND " + TABLE_USER_PASSWORD + " = ?",
                    new String[]{email, password},
                    null,
                    null,
                    null
            );
            if (cursor != null && cursor.moveToFirst()) {
                user = new User();
                int idIndex = cursor.getColumnIndex(TABLE_USER_ID);
                int nomprenomIndex = cursor.getColumnIndex(TABLE_USER_NOMPRENOM);
                int emailIndex = cursor.getColumnIndex(TABLE_USER_EMAIL);
                int passwordIndex = cursor.getColumnIndex(TABLE_USER_PASSWORD);
                int genreIndex = cursor.getColumnIndex(TABLE_USER_GENRE);

                if (idIndex != -1) user.setId(String.valueOf(cursor.getInt(idIndex)));
                if (nomprenomIndex != -1) user.setNomprenom(cursor.getString(nomprenomIndex));
                if (emailIndex != -1) user.setEmail(cursor.getString(emailIndex));
                if (passwordIndex != -1) user.setPassword(cursor.getString(passwordIndex));
                if (genreIndex != -1) user.setGenre(cursor.getString(genreIndex));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return user;
    }

    public List<User> getAllUsers() {
        List<User> userList = new ArrayList<>();
        SQLiteDatabase database = getReadableDb();
        Cursor cursor = null;
        try {
            cursor = database.query(TABLE_USER, null, null, null, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                int idIndex = cursor.getColumnIndex(TABLE_USER_ID);
                int nomprenomIndex = cursor.getColumnIndex(TABLE_USER_NOMPRENOM);
                int emailIndex = cursor.getColumnIndex(TABLE_USER_EMAIL);
                int passwordIndex = cursor.getColumnIndex(TABLE_USER_PASSWORD);
                int genreIndex = cursor.getColumnIndex(TABLE_USER_GENRE);

                do {
                    User user = new User();
                    if (idIndex != -1) user.setId(String.valueOf(cursor.getInt(idIndex)));
                    if (nomprenomIndex != -1) user.setNomprenom(cursor.getString(nomprenomIndex));
                    if (emailIndex != -1) user.setEmail(cursor.getString(emailIndex));
                    if (passwordIndex != -1) user.setPassword(cursor.getString(passwordIndex));
                    if (genreIndex != -1) user.setGenre(cursor.getString(genreIndex));
                    userList.add(user);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return userList;
    }

    public int deleteUser(int id) {
        SQLiteDatabase database = getWritableDb();
        return database.delete(TABLE_USER, TABLE_USER_ID + " = ?", new String[]{String.valueOf(id)});
    }
}
