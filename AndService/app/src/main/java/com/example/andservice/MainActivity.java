package com.example.andservice;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button play,pause,stop;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        play=findViewById(R.id.btnplay);
        pause=findViewById(R.id.btnpause);
        stop=findViewById(R.id.btnstop);

        play.setOnClickListener(view -> sendAction("play"));
        pause.setOnClickListener(view -> sendAction("pause"));
        stop.setOnClickListener(view -> sendAction("stop"));
    }
    private void sendAction(String action){
        Intent intent=new Intent(this,MyServices.class);
        intent.putExtra("action",action);
        startService(intent);
    }
}