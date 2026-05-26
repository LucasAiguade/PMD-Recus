package com.example.pt2_conversor;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pt2_conversor.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btn_temp = findViewById(R.id.btn_temperatura);
        btn_temp.setOnClickListener(view -> { //Buscar que es funció anònima landa
            Intent i = new Intent(this, TemperaturaActivity.class);
            startActivity(i);
        });

        Button btn_mas = findViewById(R.id.btn_massa);
        btn_mas.setOnClickListener(v -> {
            Intent i = new Intent(this, MassaActivity.class);
            startActivity(i);

        });

        Button btn_lon = findViewById(R.id.btn_longitud);
        btn_lon.setOnClickListener(v -> {
            Intent i = new Intent(this, LongitudActivity.class);
            startActivity(i);

        });
    }
}