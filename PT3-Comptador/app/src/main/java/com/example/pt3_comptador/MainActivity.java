package com.example.pt3_comptador;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "CicloVidaPrefs";

    private int onCreateCounter = 0;
    private int onStartCounter = 0;
    private int onRestartCounter = 0;
    private int onResumeCounter = 0;
    private int onPauseCounter = 0;
    private int onStopCounter = 0;
    private int onDestroyCounter = 0;

    private TextView textView_onCreateCounter;
    private TextView textView_onStartCounter;
    private TextView textView_onRestartCounter;
    private TextView textView_onResumeCounter;
    private TextView textView_onPauseCounter;
    private TextView textView_onStopCounter;
    private TextView textView_onDestroyCounter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referències UI
        textView_onCreateCounter = findViewById(R.id.textView_onCreateCounter);
        textView_onStartCounter = findViewById(R.id.textView_onStartCounter);
        textView_onRestartCounter = findViewById(R.id.textView_onRestartCounter);
        textView_onResumeCounter = findViewById(R.id.textView_onResumeCounter);
        textView_onPauseCounter = findViewById(R.id.textView_onPauseCounter);
        textView_onStopCounter = findViewById(R.id.textView_onStopCounter);
        textView_onDestroyCounter = findViewById(R.id.textView_onDestroyCounter);

        // Recuperar contadors
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        onCreateCounter = prefs.getInt("onCreateCounter", 0);
        onStartCounter = prefs.getInt("onStartCounter", 0);
        onRestartCounter = prefs.getInt("onRestartCounter", 0);
        onResumeCounter = prefs.getInt("onResumeCounter", 0);
        onPauseCounter = prefs.getInt("onPauseCounter", 0);
        onStopCounter = prefs.getInt("onStopCounter", 0);
        onDestroyCounter = prefs.getInt("onDestroyCounter", 0);

        // Incrementar onCreate i actualitzar UI
        onCreateCounter++;
        updateUI();
    }

    @Override
    protected void onStart() {
        super.onStart();
        onStartCounter++;
        updateUI();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        onRestartCounter++;
        updateUI();
    }

    @Override
    protected void onResume() {
        super.onResume();
        onResumeCounter++;
        updateUI();
    }

    @Override
    protected void onPause() {
        super.onPause();
        onPauseCounter++;
        updateUI();
        saveCounters(); // Guardem aquí per assegurar persistència
    }

    @Override
    protected void onStop() {
        super.onStop();
        onStopCounter++;
        updateUI();
        saveCounters(); // També aquí per seguretat
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        onDestroyCounter++;
        // No toquem la UI aquí: pot estar ja destruïda
        saveCounters();
    }

    // --- Mètodes auxiliars ---

    private void updateUI() {
        if (textView_onCreateCounter != null)
            textView_onCreateCounter.setText(String.valueOf(onCreateCounter));
        if (textView_onStartCounter != null)
            textView_onStartCounter.setText(String.valueOf(onStartCounter));
        if (textView_onRestartCounter != null)
            textView_onRestartCounter.setText(String.valueOf(onRestartCounter));
        if (textView_onResumeCounter != null)
            textView_onResumeCounter.setText(String.valueOf(onResumeCounter));
        if (textView_onPauseCounter != null)
            textView_onPauseCounter.setText(String.valueOf(onPauseCounter));
        if (textView_onStopCounter != null)
            textView_onStopCounter.setText(String.valueOf(onStopCounter));
        if (textView_onDestroyCounter != null)
            textView_onDestroyCounter.setText(String.valueOf(onDestroyCounter));
    }

    private void saveCounters() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt("onCreateCounter", onCreateCounter);
        editor.putInt("onStartCounter", onStartCounter);
        editor.putInt("onRestartCounter", onRestartCounter);
        editor.putInt("onResumeCounter", onResumeCounter);
        editor.putInt("onPauseCounter", onPauseCounter);
        editor.putInt("onStopCounter", onStopCounter);
        editor.putInt("onDestroyCounter", onDestroyCounter);
        editor.apply();
    }
}
