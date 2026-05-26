package com.example.pt6_http;

import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class LligaActivity extends AppCompatActivity {

    RecyclerView recyclerTeams;
    ArrayList<Team> teams;
    String league;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lliga);

        if (getSupportActionBar() != null)
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        league = getIntent().getStringExtra("league");

        recyclerTeams = findViewById(R.id.recyclerTeams);
        recyclerTeams.setLayoutManager(new LinearLayoutManager(this));

        teams = new ArrayList<>();

        if (!teInternet()) {
            Toast.makeText(this, R.string.error_no_internet, Toast.LENGTH_LONG).show();
            return;
        }

        carregaDades();
    }

    private boolean teInternet() {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(CONNECTIVITY_SERVICE);
        NetworkInfo ni = cm.getActiveNetworkInfo();
        return ni != null && ni.isConnected();
    }

    private void carregaDades() {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        String baseUrl = prefs.getString("base_url", "https://www.vidalibarraquer.net/android/sports/");
        String url = baseUrl + league + ".json";

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest req = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    try {
                        JSONArray arr = response.getJSONArray("teams");
                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject o = arr.getJSONObject(i);
                            teams.add(new Team(
                                    o.getInt("team_id"),
                                    o.getString("team_name"),
                                    o.getString("team_abbreviation")
                            ));
                        }
                        recyclerTeams.setAdapter(new TeamAdapter(this, teams, league));
                    } catch (Exception e) {
                        Toast.makeText(this, R.string.error_json, Toast.LENGTH_LONG).show();
                    }
                },
                error -> Toast.makeText(this, R.string.error_json, Toast.LENGTH_LONG).show()
        );

        queue.add(req);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
