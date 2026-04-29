package com.example.exintent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Logout extends AppCompatActivity {
    private Button btn2;
    @Override
    protected void onCreate(Bundle k) {
        super.onCreate(k);
        setContentView(R.layout.activity_logout);
        Toast.makeText(getApplicationContext(),"This is the second Activity",Toast.LENGTH_LONG).show();
        btn2=findViewById(R.id.btngo);
        btn2.setOnClickListener(v->{
            Intent a2=new Intent(Logout.this,MainActivity.class);
            startActivity(a2);
        });

    }
}
