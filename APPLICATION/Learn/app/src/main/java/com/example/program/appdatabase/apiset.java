package com.example.program.appdatabase;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface apiset {

    @GET("homeapi.php")
    Call<List<Model>> getdata();

    @GET("subapi.php")
    Call<List<Model2>> getlink(@Query("lid") int lid);
}
