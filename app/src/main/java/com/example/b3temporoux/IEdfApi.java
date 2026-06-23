package com.example.b3temporoux;


import com.example.b3temporoux.model.TempoDate;
import com.example.b3temporoux.model.TempoDaysLeft;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface IEdfApi {
    //https://api-commerce.edf.fr/commerce/activet/v1/saisons/search?option=TEMPO&dateReference=2026-06-23
    @GET("commerce/activet/v1/saisons/search")
    Call<TempoDaysLeft> getTempoDaysLeft(
            @Query("option") String option,
            @Query("dateReference") String dateReference
    );
}
