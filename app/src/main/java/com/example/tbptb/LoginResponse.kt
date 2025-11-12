package com.example.tbptb

data class LoginResponse(
    val token: String, // Misal, API mengembalikan token
    val user_id: Int,
    val message: String
    // Tambahkan field lain yang relevan dari respons API
)