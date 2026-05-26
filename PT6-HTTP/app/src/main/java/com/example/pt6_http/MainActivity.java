package com.example.pt6_http;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView imageView1, imageView2, imageView3, imageView4, imageView5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView1 = findViewById(R.id.imageView1); // MLB
        imageView2 = findViewById(R.id.imageView2); // MLS
        imageView3 = findViewById(R.id.imageView3); // NBA
        imageView4 = findViewById(R.id.imageView4); // NFL
        imageView5 = findViewById(R.id.imageView5); // NHL

        imageView1.setOnClickListener(v -> obreLliga("mlb"));
        imageView2.setOnClickListener(v -> obreLliga("mls"));
        imageView3.setOnClickListener(v -> obreLliga("nba"));
        imageView4.setOnClickListener(v -> obreLliga("nfl"));
        imageView5.setOnClickListener(v -> obreLliga("nhl"));
    }

    private void obreLliga(String league) {
        Intent i = new Intent(this, LligaActivity.class);
        i.putExtra("league", league);
        startActivity(i);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
