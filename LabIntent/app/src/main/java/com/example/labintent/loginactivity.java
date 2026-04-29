package com.example.labintent;

import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class loginactivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        AlertDialog dialog=new AlertDialog.Builder(this).create();
        dialog.setTitle("Login");
        dialog.setMessage("Login Successful");
        dialog.setButton(AlertDialog.BUTTON_NEUTRAL,"OK",
                (dialog1, which) -> dialog1.dismiss());
        dialog.show();

    }
}
