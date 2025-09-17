package com.mtmis.vehicleverification.islamabad.NetworkApi;

import com.google.gson.JsonElement;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;


public interface ApiInterface {
    @GET("/api/ict.php?")
    Call<JsonElement> getIslamabadDetail(@Query("registrationNo") String registrationNo, @Query("registrationDate") String registrationDate);


    @GET("/api/ict2.php?")
    Call<JsonElement> getIslamabadSmartCard(@Query("registrationNo") String registrationNo, @Query("appId") String appId);

}
