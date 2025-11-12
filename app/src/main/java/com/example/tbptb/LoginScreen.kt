// com.example.tbptb.ui/LoginScreen.kt

package com.example.tbptb.ui

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.tbptb.CartViewModel
import com.example.tbptb.LoginState

@Composable
fun LoginScreen(
    viewModel: CartViewModel,
    onLoginSuccess: () -> Unit
) {
    val context = LocalContext.current

    // 1. STATE INPUT
    var email by remember { mutableStateOf("") } // Contoh default
    var password by remember { mutableStateOf("") }  // Contoh default

    // 2. STATE STATUS (Mendengarkan hasil Retrofit)
    val loginState by viewModel.loginStatus.collectAsStateWithLifecycle()

    // 3. EFEK SAMPING (Untuk Navigasi dan Toast)
    LaunchedEffect(loginState) {
        when (loginState) {
            is LoginState.Success -> {
                Toast.makeText(context, "Login Sukses! Token disimpan.", Toast.LENGTH_SHORT).show()
                viewModel.resetLoginStatus()
                onLoginSuccess() // Panggil navigasi ke HomeScreen
            }
            is LoginState.Error -> {
                val message = (loginState as LoginState.Error).message
                Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                viewModel.resetLoginStatus()
            }
            else -> { /* Idle atau Loading */ }
        }
    }

    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Halaman Login",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(32.dp))

            // Input Email
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                enabled = loginState != LoginState.Loading,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Input Password
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                enabled = loginState != LoginState.Loading,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Tombol Login
            Button(
                onClick = {
                    // 4. AKSI TOMBOL: Panggil Login di ViewModel
                    if (email.isNotBlank() && password.isNotBlank()) {
                        viewModel.login(email, password)
                    } else {
                        Toast.makeText(context, "Harap isi Email dan Password.", Toast.LENGTH_SHORT).show()
                    }
                },
                enabled = loginState != LoginState.Loading, // Non-aktifkan saat loading
                modifier = Modifier.fillMaxWidth()
            ) {
                if (loginState is LoginState.Loading) {
                    CircularProgressIndicator(
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                } else {
                    Text("LOGIN")
                }
            }
        }
    }
}