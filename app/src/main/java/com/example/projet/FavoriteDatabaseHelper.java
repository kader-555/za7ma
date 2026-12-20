package com.example.projet;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class FavoriteDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "favorites.db";
    private static final int  DATABASE_VERSION= 1;


    private static final String TABLE_NAME = "favorite";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME ="name"; //nom du café ou resto...etc

    public FavoriteDatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null,DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTable = "CREATE TABLE " + TABLE_NAME + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_NAME + " TEXT UNIQUE)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    db.execSQL("DROP TABLE IF EXISTS "+TABLE_NAME);
    onCreate(db);
    }
    //ajouter un favori
    public void addFavorite(String name){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME,name);
        db.insert(TABLE_NAME,null,values);
        db.close();
    }
    //Supprimeer un favori
    public void deleteFavorite(String name){
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME,COLUMN_NAME+"=?",new String[]{name});
        db.close();

    }
    //Verifier si un café est deja en favori
    public boolean isFavorite(String name){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_NAME,null,COLUMN_NAME+"=?",new String[]{name},null,null,null);
        boolean exists = cursor.getCount()>0;
        cursor.close();
        db.close();
        return exists;
    }
    public List<String> getAllFavorites(){
        List<String> favorites = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM "+TABLE_NAME,null);
        if (cursor.moveToFirst()){
            do {
                favorites.add(cursor.getString(1));
            }while (cursor.moveToNext());
        }
        cursor.close();
        return favorites;
    }
}
