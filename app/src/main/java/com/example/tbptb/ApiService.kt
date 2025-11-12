package com.example.tbptb

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

// Di ApiService.kt
interface ApiService {
    @POST("api/login") // <--- Pastikan endpoint-nya "api/login"
    fun loginUser(
        @Body request: LoginRequest
    ): Call<LoginResponse>
}