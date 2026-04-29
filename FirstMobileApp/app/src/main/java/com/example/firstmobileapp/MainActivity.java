package com.example.firstmobileapp;

import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.MediaController;
import android.widget.VideoView;
import android.widget.ViewFlipper;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private FrameLayout container;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawer_layout);
        container = findViewById(R.id.fragment_container);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Setup Navigation Menu Listeners
        findViewById(R.id.nav_home).setOnClickListener(v -> {
            loadHomeLayout();
            drawerLayout.closeDrawers();
        });

        findViewById(R.id.nav_about).setOnClickListener(v -> {
            loadLayout(R.layout.layout_about);
            drawerLayout.closeDrawers();
        });

        findViewById(R.id.nav_contact).setOnClickListener(v -> {
            loadLayout(R.layout.layout_contact);
            drawerLayout.closeDrawers();
        });

        findViewById(R.id.nav_service).setOnClickListener(v -> {
            loadServiceLayout();
            drawerLayout.closeDrawers();
        });

        findViewById(R.id.nav_logout).setOnClickListener(v -> {
            stopMedia();
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });

        // Handle Back Press
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    MainActivity.super.onBackPressed();
                }
            }
        });

        // Check for specific layout request from other activities
        String target = getIntent().getStringExtra("TARGET_LAYOUT");
        if ("ABOUT".equals(target)) {
            loadLayout(R.layout.layout_about);
        } else if ("CONTACT".equals(target)) {
            loadLayout(R.layout.layout_contact);
        } else if ("SERVICE".equals(target)) {
            loadServiceLayout();
        } else {
            loadHomeLayout();
        }
    }

    private void loadLayout(int layoutId) {
        stopMedia();
        container.removeAllViews();
        LayoutInflater.from(this).inflate(layoutId, container, true);
    }

    private void loadHomeLayout() {
        loadLayout(R.layout.layout_home);
        ViewFlipper flipper = findViewById(R.id.viewFlipper);
        if (flipper != null) {
            flipper.startFlipping();
        }
    }

    private void loadServiceLayout() {
        loadLayout(R.layout.layout_service);
        
        VideoView videoView = findViewById(R.id.videoView);
        if (videoView != null) {
            MediaController mediaController = new MediaController(this);
            mediaController.setAnchorView(videoView);
            videoView.setMediaController(mediaController);
            String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.birthdate;
            videoView.setVideoURI(Uri.parse(videoPath));
            videoView.start();
        }

        Button btnPlay = findViewById(R.id.btnPlayAudio);
        Button btnStop = findViewById(R.id.btnStopAudio);

        if (btnPlay != null && btnStop != null) {
            btnPlay.setOnClickListener(v -> {
                // Audio placeholder logic
            });

            btnStop.setOnClickListener(v -> stopMedia());
        }
    }

    private void stopMedia() {
        if (mediaPlayer != null) {
            try {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            mediaPlayer = null;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopMedia();
    }
}