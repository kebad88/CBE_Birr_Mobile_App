package com.example.andservice;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;

public class MyServices extends Service {
    MediaPlayer player;
    public void onCreate(){
        super.onCreate();
        player=MediaPlayer.create(this,R.raw.begena1);
    }
    public int onStartCommand(Intent intent, int flags, int startId){
        String action=intent.getStringExtra("action");
        if (action != null){
            switch (action){
                case "play":
                    if (!player.isPlaying()) {
                        player.start();
                    }
                    break;
                case "pause":
                    if (player.isPlaying()){
                        player.pause();
                    }
                    break;
                case "stop":
                    if (player.isPlaying()){
                        player.pause();
                    }
                    break;
            }
        }
        return START_NOT_STICKY;
    }
    @Override
    public void onDestroy(){
        if (player!=null)
            player.release();
        super.onDestroy();
    }
    @Override
    public IBinder onBind(Intent intent){
        return null;
    }
}
