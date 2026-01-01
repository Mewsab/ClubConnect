package com.example.clubconnect;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.clubconnect.api.ApiClient;
import com.example.clubconnect.api.SportsApi;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MatchScoresActivity extends AppCompatActivity {

    TextView txtLeague, txtMatch, txtScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_match_scores);

        txtLeague = findViewById(R.id.txtLeague);
        txtMatch = findViewById(R.id.txtMatch);
        txtScore = findViewById(R.id.txtScore);

        loadMatch();
    }
    private void loadMatch() {

        SportsApi api = ApiClient.getClient().create(SportsApi.class);

        api.getEventResult("652890").enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {

                if (!response.isSuccessful() || response.body() == null) {
                    txtScore.setText("Failed to load data");
                    return;
                }

                JsonArray results = response.body().getAsJsonArray("results");

                if (results == null || results.size() == 0) {
                    txtScore.setText("No match data");
                    return;
                }

                JsonObject match = results.get(0).getAsJsonObject();

                // SAFE FIELD ACCESS
                String league = match.has("strLeague") && !match.get("strLeague").isJsonNull()
                        ? match.get("strLeague").getAsString()
                        : "Unknown League";

                String event = match.has("strEvent") && !match.get("strEvent").isJsonNull()
                        ? match.get("strEvent").getAsString()
                        : "Match";

                String home = match.has("intHomeScore") && !match.get("intHomeScore").isJsonNull()
                        ? match.get("intHomeScore").getAsString()
                        : "-";

                String away = match.has("intAwayScore") && !match.get("intAwayScore").isJsonNull()
                        ? match.get("intAwayScore").getAsString()
                        : "-";

                txtLeague.setText(league);
                txtMatch.setText(event);
                txtScore.setText(home + " - " + away);
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                txtScore.setText("Failed to load data");
            }
        });}}


