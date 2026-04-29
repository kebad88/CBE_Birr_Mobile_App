package com.example.androidwithdatabase;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {


    public DatabaseHelper(Context c){
    super(c, "crime.db", null, 1);
    SQLiteDatabase db = this.getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("Create table presion(PID int primary key, Name Varchar(30) not null, witness text)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        db.execSQL("Drop table if exists presion");
        onCreate(db);
    }
    public boolean insertData(int id, String name, String witness){
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("Insert into presion values("+id+",'"+name+"','"+witness+"')");

        return true;
    }
    public boolean updateData(int id, String name, String witness){
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("Update presion set Name='"+name+"',witness='"+witness+"' where PID="+id);
        return true;
    }
    public Cursor getData(){
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("Select * from presion",null);
        return cursor;
    }
}
