package com.example.myservice;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;

public class MyService extends Service {
    MediaPlayer player;

    @Override
    public void onCreate() {
        super.onCreate();
        player = MediaPlayer.create(this, R.raw.begena);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent.getStringExtra("action");
        if (action!=null){
            switch (action){
                case "play":
                    if(!player.isPlaying())
                    {
                        player.start();
                    }
                    break;
                case "pause":
                    if(player.isPlaying())
                    {
                        player.pause();
                    }
                    break;
                case "stop":
                    if(player.isPlaying())
                    {
                        player.stop();
                        player.release();
                    }
                    break;
            }
        }
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        player.stop();
        player.release();
    }

    public IBinder onBind(Intent intent) {
        return null;
    }
}
