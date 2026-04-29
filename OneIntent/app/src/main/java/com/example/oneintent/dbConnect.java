package com.example.oneintent;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class dbConnect extends SQLiteOpenHelper {
    private static String dbname="FindFriendManager";
    private static String dbTable="users";
    private static int dbVersion=1;
    private static String ID="id";
    private static String fullname="fullname";
    private static String emailAddress="EmailAddress";
    private static String password= "password";
    private static String dob="dob";
    private static String phonenumber="phonenumber";
    private static String bio="bio";
    public dbConnect(@Nullable Context context){
        super(context,dbname,null,dbVersion);
    }
    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase){
        String query=" Create table "+dbTable+"("+ID+" INTEGER PRIMARY KEY AUTOINCREMENT, "+fullname+" Text, "+emailAddress+" VARCHAR(100),"
                +password+" VARCHAR(100),"+dob+" DateTime, "+phonenumber+" VARCHAR(100), "+bio+" Text)";
        sqLiteDatabase.execSQL(query);
    }
    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1){
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS "+dbTable);
        onCreate(sqLiteDatabase);

    }
}
