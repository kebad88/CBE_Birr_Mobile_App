package com.example.sqliteapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    DatabaseHelper myDB;
    EditText fname,lname,marks,id;
    Button btninsert,btnview,btnupdate,btnsearch,btndelete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        myDB =new DatabaseHelper(this);
        fname=findViewById(R.id.edfn);
        lname=findViewById(R.id.edln);
        marks=findViewById(R.id.edmark);
        btninsert=findViewById(R.id.btnadd);
        btnview=findViewById(R.id.btnview);
        btnupdate=findViewById(R.id.btnupdate);
        id=findViewById(R.id.edid);
        btndelete=findViewById(R.id.btndelete);
    }
}