package com.example.crupapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String name = "student.db";
    public static final String table = "student_table";
    public static final String col_1 = "ID";
    public static final String col_2 = "FIRST_NAME";
    public static final String col_3 = "LAST_NAME";
    public static final String col_4 = "MARK";

    public DatabaseHelper(Context context) {
        // your database will be created in stage
        super(context, name, null, 1);
        SQLiteDatabase db = this.getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table " + table + "("
                +col_1+" INTEGER PRIMARY KEY AUTOINCREMENT,"
                +col_2+" TEXT,"
                +col_3+" TEXT,"
                +col_4+" FLOAT)");



    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        db.execSQL("DROP TABLE IF EXISTS " + table);
    }
    // To insert data
    public boolean insertData(String fname, String lname, float mark) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues c = new ContentValues();
        c.put(col_2, fname);
        c.put(col_3, lname);
        c.put(col_4, mark);
        long result = db.insert(table, null, c);
        if (result == -1)
            return false;
        else
            return true;
    }
    // To update data

    public boolean updateData(String id, String fname, String lname, float mark) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues c = new ContentValues();
        c.put(col_1, id);
        c.put(col_2, fname);
        c.put(col_3, lname);
        c.put(col_4, mark);
        long result = db.update(table, c, "ID = ?", new String[]{id});
        if (result == -1)
            return false;
        else
            return true;

    }
    // To delete data
    public Integer deleteData(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(table, "ID = ?", new String[]{id});
    }
    // To view data
    public Cursor getAllData(){
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor res = db.rawQuery("select * from " + table, null);
        return res;
    }
    // To search data

    public Cursor searchData(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor res = db.rawQuery("select * from " + table + " where ID = ?", new String[]{id});
        return res;
    }
}
