package com.example.pt6_http;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.PreferenceManager;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.ImageRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

public class DetallEquipActivity extends AppCompatActivity {

    ImageView imgEscut;
    TextView txtTitles, txtStadium;
    String league, abbr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detall_equip);

        if (getSupportActionBar() != null)
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        imgEscut = findViewById(R.id.imgEscut);
        txtTitles = findViewById(R.id.txtTitles);
        txtStadium = findViewById(R.id.txtStadium);

        league = getIntent().getStringExtra("league");
        abbr = getIntent().getStringExtra("abbr");

        if (!teInternet()) {
            Toast.makeText(this, R.string.error_no_internet, Toast.LENGTH_LONG).show();
            return;
        }

        carregaDetall();
        carregaImatge();
    }

    private boolean teInternet() {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(CONNECTIVITY_SERVICE);
        NetworkInfo ni = cm.getActiveNetworkInfo();
        return ni != null && ni.isConnected();
    }

    private void carregaDetall() {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        String baseUrl = prefs.getString("base_url", "https://www.vidalibarraquer.net/android/sports/");
        String url = baseUrl + league + "/" + abbr + ".json";

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest req = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    try {
                        JSONArray arr = response.getJSONArray("data");
                        JSONObject o = arr.getJSONObject(0);

                        txtTitles.setText("Títols: " + o.getString("titles"));
                        txtStadium.setText("Estadi: " + o.getString("team_stadium"));

                    } catch (Exception e) {
                        Toast.makeText(this, R.string.error_json, Toast.LENGTH_LONG).show();
                    }
                },
                error -> Toast.makeText(this, R.string.error_json, Toast.LENGTH_LONG).show()
        );

        queue.add(req);
    }

    private void carregaImatge() {
        String urlImg = "https://www.vidalibarraquer.net/android/sports/" + league + "/" + abbr + ".png";

        RequestQueue queue = Volley.newRequestQueue(this);

        ImageRequest imgReq = new ImageRequest(
                urlImg,
                (Bitmap response) -> imgEscut.setImageBitmap(response),
                0,
                0,
                ImageView.ScaleType.CENTER_INSIDE,
                null,
                error -> {}
        );

        queue.add(imgReq);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
