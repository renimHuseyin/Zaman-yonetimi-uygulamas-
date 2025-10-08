package com.renim.zaman_yonetimi_uygulamasi;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {
    ImageButton btnkronometre, btnistatistik, btnyaplist;
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.toolbarMain);
        setSupportActionBar(toolbar);

        btnkronometre = findViewById(R.id.kronometre);
        btnistatistik = findViewById(R.id.istatistik);
        btnyaplist = findViewById(R.id.yapList);

        btnkronometre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(),kronometreActivity.class);
                startActivity(i);
            }
        });

        btnyaplist.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), yapListActivity.class);
                startActivity(intent);
            }
        });

        btnistatistik.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(getApplicationContext(), IstatistikActivity.class);
                startActivity(in);
            }
        });

    }
}