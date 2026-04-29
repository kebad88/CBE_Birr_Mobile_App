package com.example.myservice;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button play, pause, stop;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        play = findViewById(R.id.bntplay);
        pause = findViewById(R.id.btnpause);
        stop = findViewById(R.id.btnstop);
        play.setOnClickListener(v ->sendAction("play"));
        pause.setOnClickListener(v ->sendAction("pause"));
        stop.setOnClickListener(v ->sendAction("stop"));


    }
    void sendAction(String action){
        Intent intent = new Intent(this, MyService.class);
        intent.putExtra("action", action);
        startService(intent);

    }
}