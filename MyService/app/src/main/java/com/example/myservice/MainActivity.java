package com.example.myservice;
import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
public class MainActivity extends AppCompatActivity {
    private Button playButton;
    private Button prevButton;
    private Button nextButton;
    private boolean isPlaying = false;
    private static final int NOTIFICATION_PERMISSION_CODE = 100;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        playButton = findViewById(R.id.play);
        prevButton = findViewById(R.id.previous);
        nextButton = findViewById(R.id.next);
        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (checkNotificationPermission()) {
                    togglePlay();
                }
            }
        });
        prevButton.setOnClickListener(v -> Toast.makeText(this, "Previous", Toast.LENGTH_SHORT).show());
        nextButton.setOnClickListener(v -> Toast.makeText(this, "Next", Toast.LENGTH_SHORT).show());
    }
    private void togglePlay() {
        if (isPlaying) {
            stopMyService();
        } else {
            startMyService();
        }
        isPlaying = !isPlaying;
        updatePlayButton();
    }
    private void startMyService() {
        Intent intent = new Intent(this, MyService.class);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(intent);
        } else {
            startService(intent);
        }
    }
    private void stopMyService() {
        Intent intent = new Intent(this, MyService.class);
        stopService(intent);
    }
    private void updatePlayButton() {
        if (isPlaying) {
            playButton.setText(R.string.pause);
        } else {
            playButton.setText(R.string.play);
        }
    }
    private boolean checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, NOTIFICATION_PERMISSION_CODE);
                return false;
            }
        }
        return true;
    }
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == NOTIFICATION_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                togglePlay();
            } else {
                Toast.makeText(this, "Notification permission is required for the music service", Toast.LENGTH_SHORT).show();
            }
        }
    }
}