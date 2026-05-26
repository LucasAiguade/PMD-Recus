package com.example.pt5_preferencies;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.PreferenceManager;

import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private Button botonConfig, botonVerOpcions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        botonConfig = findViewById(R.id.botonConfig);
        botonVerOpcions = findViewById(R.id.botonVerOpcions);

        botonConfig.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });

        botonVerOpcions.setOnClickListener(v -> mostrarOpcions());
    }

    private void mostrarOpcions() {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);

        String nom = prefs.getString("nom", "No definit");
        Set<String> races = prefs.getStringSet("races", null);
        boolean noticies = prefs.getBoolean("noticies", false);
        String pelicula = prefs.getString("pelicula", "Cap");

        String racesText = (races == null || races.isEmpty()) ? "Cap" : races.toString();

        String msg = "Nom: " + nom +
                "\nRaces: " + racesText +
                "\nNotícies: " + noticies +
                "\nPel·lícula: " + pelicula;

        Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
    }
}
