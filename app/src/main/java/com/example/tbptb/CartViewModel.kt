// com.example.tbptb/CartViewModel.kt

package com.example.tbptb

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tbptb.LoginRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class CartViewModel : ViewModel() {

    // --- State Login ---
    private val _loginStatus = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginStatus: StateFlow<LoginState> = _loginStatus

    // --- State Keranjang (untuk HomeScreen) ---
    private val _menuList = mutableStateListOf(
        MenuItem(id = 1, image = R.drawable.layar_utama, title = "Nasi Goreng", price = 15000),
        MenuItem(id = 2, image = R.drawable.layar_utama, title = "Es Jeruk", price = 7000),
    )
    val menuList: List<MenuItem> get() = _menuList

    // ------------------------------------------------------------------

    fun login(email: String, password: String) {
        _loginStatus.value = LoginState.Loading
        val request = LoginRequest(email, password)

        viewModelScope.launch {
            try {
                // Panggil Retrofit secara synchronous di background thread
                val response = RetrofitClient.instance.loginUser(request).execute()

                if (response.isSuccessful && response.body() != null) {
                    val body = response.body()!!
                    _loginStatus.value = LoginState.Success(body.token)
                } else {
                    val errorMsg = response.errorBody()?.string() ?: "Kredensial salah atau gagal."
                    _loginStatus.value = LoginState.Error(errorMsg)
                }
            } catch (e: IOException) {
                _loginStatus.value = LoginState.Error("Gagal terhubung ke server. Cek koneksi API.")
            } catch (e: HttpException) {
                _loginStatus.value = LoginState.Error("Terjadi kesalahan pada server. (${e.code()})")
            } catch (e: Exception) {
                _loginStatus.value = LoginState.Error("Terjadi kesalahan tidak terduga: ${e.message}")
            }
        }
    }

    fun resetLoginStatus() {
        _loginStatus.value = LoginState.Idle
    }

    // Fungsi Keranjang (untuk HomeScreen)
    fun increment(item: MenuItem) {
        val index = _menuList.indexOfFirst { it.id == item.id }
        if (index != -1) {
            _menuList[index] = item.copy(quantity = item.quantity + 1)
        }
    }
    fun decrement(item: MenuItem) {
        val index = _menuList.indexOfFirst { it.id == item.id }
        if (index != -1 && item.quantity > 0) {
            _menuList[index] = item.copy(quantity = item.quantity - 1)
        }
    }
}

// State Class Login
sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Success(val token: String) : LoginState()
    data class Error(val message: String) : LoginState()
}