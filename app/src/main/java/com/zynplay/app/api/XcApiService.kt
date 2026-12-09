package com.zynplay.app.api

import retrofit2.http.GET
import retrofit2.http.Query

interface XcApiService {
    @GET("player_api.php")
    fun getLiveStreams(@Query("username") user: String, @Query("password") pass: String, @Query("action") action: String): retrofit2.Call<List<Map<String, Any>>>

    @GET("player_api.php")
    fun getVodStreams(@Query("username") user: String, @Query("password") pass: String, @Query("action") action: String): retrofit2.Call<List<Map<String, Any>>>
}
