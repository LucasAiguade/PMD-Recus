package net.vidalibarraquer.exemplehttpjson;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.ImageRequest;
import com.android.volley.toolbox.Volley;

public class MostraPersonatge extends AppCompatActivity {

    private ImageView im1;
    private TextView tv1;
    private TextView tv2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mostra_personatge);

        // Flecha de volver
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Recuperem les dades del personatge
        Intent intent = getIntent();
        final String imatge = intent.getStringExtra("image");
        final String planeta = intent.getStringExtra("planet");
        final String nom = intent.getStringExtra("name");

        // Creem la URL de la imatge
        String URL = "https://www.vidalibarraquer.net/android/" + imatge;

        // Referències UI
        im1 = findViewById(R.id.imageView);
        tv1 = findViewById(R.id.textView);
        tv2 = findViewById(R.id.textView2);

        // Carreguem la imatge amb Volley
        ImageRequest imageRequest = new ImageRequest(
                URL,
                response -> {
                    im1.setImageBitmap(response);

                    tv1.setText(getString(R.string.nom) + nom);
                    tv2.setText(getString(R.string.planeta) + planeta);
                },
                0,
                0,
                ImageView.ScaleType.CENTER_INSIDE,
                null,
                error -> Toast.makeText(
                        MostraPersonatge.this,
                        "Error carregant imatge",
                        Toast.LENGTH_LONG
                ).show()
        );

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(imageRequest);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Botó enrere
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
