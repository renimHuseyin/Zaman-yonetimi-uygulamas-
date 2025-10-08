package com.renim.zaman_yonetimi_uygulamasi;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.content.SharedPreferences;


import androidx.appcompat.widget.Toolbar;


public class kronometreActivity extends AppCompatActivity {
    Toolbar toolbar;
    ImageButton buttonReset, buttonStart;
    TextView txtHaour, txtMin, txtSec, txtMs;
    int ms = 0;
    int sec = 0;
    int min = 0;
    int hour = 0;
    int deger = 0;
    Runnable runnable;
    Handler handler;

    @SuppressLint("UnspecifiedRegisterReceiverFlag")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kronometre);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("");
        buttonReset = findViewById(R.id.btnReset);
        buttonStart = findViewById(R.id.btnStart);
        txtMs = findViewById(R.id.txtMs);
        txtSec = findViewById(R.id.txtSec);
        txtMin = findViewById(R.id.txtMin);
        txtHaour = findViewById(R.id.txtHour);

        buttonStart.setImageResource(R.drawable.start);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowHomeEnabled(true);

        buttonStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(deger == 0){
                    start(v);
                    buttonStart.setImageResource(R.drawable.pause);
                    deger = 1;
                }
                else{
                    durdur();
                    buttonStart.setImageResource(R.drawable.start);
                    deger = 0;
                }
            }
        });

        buttonReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                reset();
                buttonStart.setImageResource(R.drawable.start);
                deger = 0;
            }
        });

    }
    public boolean onSupportNavigateUp() {
        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
        startActivity(intent);
        return true;
    }

    public void start(View view){
        handler = new Handler();
        runnable = new Runnable() {
            @Override
            public void run() {
                ms++;
                if (ms == 100) { // 100 ms -> 1 saniye
                    ms = 0;
                    sec++;
                }
                if (sec == 60) { // 60 saniye -> 1 dakika
                    sec = 0;
                    min++;
                }
                if (min == 60) { // 60 dakika -> 1 saat
                    min = 0;
                    hour++;
                }
                updateUI();
                handler.postDelayed(runnable, 10); // 10 ms gecikme ile çalışır
            }
        };
        handler.post(runnable);

    }

    public void reset() {
        pauseChronometer(); // Kronometreyi durdurur
        ms = 0;
        sec = 0;
        min = 0;
        hour = 0;
        updateUI();
    }

    private void pauseChronometer() {
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
    }

    public void durdur() {
        pauseChronometer();
    }

    @Override
    protected void onPause() {
        super.onPause();

        // Kronometre durumunu kaydet
        SharedPreferences preferences = getSharedPreferences("KronometrePrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putInt("ms", ms);
        editor.putInt("sec", sec);
        editor.putInt("min", min);
        editor.putInt("hour", hour);
        editor.putInt("deger", deger);
        editor.putLong("exit_time", System.currentTimeMillis());
        editor.apply();
    }

    @Override
    protected void onResume() {
        super.onResume();

        // Kronometre durumunu geri yükle
        SharedPreferences preferences = getSharedPreferences("KronometrePrefs", MODE_PRIVATE);
        ms = preferences.getInt("ms", 0);
        sec = preferences.getInt("sec", 0);
        min = preferences.getInt("min", 0);
        hour = preferences.getInt("hour", 0);
        deger = preferences.getInt("deger", 0);

        long exitTime = preferences.getLong("exit_time", 0);
        long currentTime = System.currentTimeMillis();

        // Eğer çalışıyorsa kaldığı yerden devam et
        if(deger == 1){

            // Çıkış ve giriş zamanları arasındaki farkı hesapla
            long timeDifference = currentTime - exitTime;

            ms += (int) ((timeDifference % 1000) / 10);
            sec += (int) ((timeDifference / 1000) % 60);
            min += (int) ((timeDifference / (1000 * 60)) % 60);
            hour += (int) ((timeDifference / (1000 * 60 * 60)) % 24);

            normalizeTime();
            buttonStart.setImageResource(R.drawable.pause);
            start(null);
        } else {
            updateUI();
            buttonStart.setImageResource(R.drawable.start);

        }
    }

    private void normalizeTime() {
        if (ms >= 100) {
            sec += ms / 100;
            ms %= 100;
        }
        if (sec >= 60) {
            min += sec / 60;
            sec %= 60;
        }
        if (min >= 60) {
            hour += min / 60;
            min %= 60;
        }
    }

    private void updateUI() {
        txtMs.setText(String.format("%02d", ms));
        txtSec.setText(String.format("%02d", sec));
        txtMin.setText(String.format("%02d", min));
        txtHaour.setText(String.format("%02d", hour));
    }

}