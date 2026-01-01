package com.example.clubconnect.api;

import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface SportsApi {

    @GET("eventresults.php")
    Call<JsonObject> getEventResult(@Query("id") String eventId);
}

