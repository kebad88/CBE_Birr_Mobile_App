package com.example.databaseapplication;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class MydbHelper extends SQLiteOpenHelper {
    public static final String dbname = "student.db";
    public MydbHelper( Context c) {
        super(c, dbname, null, 1);
        //the above code is to create your database
        SQLiteDatabase db = this.getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("Create table student(id int primary key, fname varchar(20), lname varchar(20), mark floar)");
        //the above code is to create your table
        //SQLiteDatabase db = this.getWritableDatabase();
    }


    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        db.execSQL("drop table if exists student");
        onCreate(db);

    }
    public boolean InsertData(int id,String fname,String lname,float mark){
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(" insert into student values('"+id+"','"+fname+"','"+lname+"','"+mark+"')");
        return true;
        /*long res=db.insert("student",null,null);
        if(res==-1)
            return false;
        else
            return true;
         */
        //db.execSQL(" insert into student values('"+id+"','"+fname+"','"+lname+"','"+mark+"')");
    }
    public boolean UpdateData(int d,String fname,String lname,float mark){
        SQLiteDatabase db = this.getWritableDatabase();
        long res=db.update("student",null,"id='"+d+"'",null);
        if(res==-1)
            return false;
        else
            return  true;
    }
    public boolean DeleteData(int id){
        SQLiteDatabase db = this.getWritableDatabase();
        long res=db.delete("student","id='"+id+"'",null);
        if(res==-1)
            return false;
        else
            return true;
    }
    public Cursor getData() {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor res = db.rawQuery("select * from student", null);
        return res;
    }
}
