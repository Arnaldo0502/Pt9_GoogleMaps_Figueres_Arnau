package com.afv.pt9_googlemaps_figueres_arnau;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btn_coordinates).setOnClickListener(v -> {
            startActivity(new Intent(this, CoordinatesActivity.class));
        });

        findViewById(R.id.btn_search).setOnClickListener(v -> {
            startActivity(new Intent(this, SearchActivity.class));
        });

        findViewById(R.id.btn_current_location).setOnClickListener(v -> {
            startActivity(new Intent(this, CurrentLocationActivity.class));
        });
    }
}