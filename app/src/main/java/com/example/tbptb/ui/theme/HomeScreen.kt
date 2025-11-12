package com.example.tbptb.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tbptb.CartViewModel
import com.example.tbptb.R

@Composable
fun HomeScreen(
    cartViewModel: CartViewModel,
    onCartClick: () -> Unit
) {
    Scaffold(
        bottomBar = {
            BottomNavigationBar()
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(Color.White)
        ) {

            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFF7043))
                    .padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Halo,", color = Color.White, fontSize = 16.sp)
                        Text("Rose", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 21.sp)
                        Text("Mau pesan apa hari ini?", color = Color.White, fontSize = 14.sp)
                    }

                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                            .background(Color.LightGray)
                    )
                }
            }

            // Gambar Utama
            Image(
                painter = painterResource(id = R.drawable.layar_utama),
                contentDescription = "Menu Utama",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .padding(12.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            // Search Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFF5F5F5))
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_menu_search),
                        contentDescription = null,
                        tint = Color.Gray
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Makanan, Minuman, dan Jajanan", color = Color.Gray)
                }
            }

            // Kategori
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(onClick = {}, colors = ButtonDefaults.buttonColors(Color(0xFFFF7043))) {
                    Text("Makanan", color = Color.White)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = {}, colors = ButtonDefaults.buttonColors(Color(0xFFE0E0E0))) {
                    Text("Minuman", color = Color.Black)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = {}, colors = ButtonDefaults.buttonColors(Color(0xFFE0E0E0))) {
                    Text("Jajanan", color = Color.Black)
                }
            }

            // Daftar Menu
            Column(modifier = Modifier.padding(horizontal = 12.dp)) {
                cartViewModel.menuList.forEach { item ->
                    MenuCard(
                        image = item.image,
                        title = item.title,
                        price = "Rp ${item.price}",
                        quantity = item.quantity,
                        onIncrease = { cartViewModel.increment(item) },
                        onDecrease = { cartViewModel.decrement(item) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(90.dp)) // Supaya konten tidak ketutup navbar
        }
    }
}


// ========================= BOTTOM NAVIGATION =========================

@Composable
fun BottomNavigationBar() {
    Surface(
        tonalElevation = 6.dp,
        shadowElevation = 6.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 30.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(painter = painterResource(id = R.drawable.ic_home), contentDescription = "Home", tint = Color(0xFFFF7043), modifier = Modifier.size(28.dp))
            Icon(painter = painterResource(id = R.drawable.ic_favorite), contentDescription = "Favorite", tint = Color.Black, modifier = Modifier.size(28.dp))
            Icon(painter = painterResource(id = R.drawable.ic_chat), contentDescription = "Chat", tint = Color.Black, modifier = Modifier.size(28.dp))
            Icon(painter = painterResource(id = R.drawable.ic_account), contentDescription = "Account", tint = Color.Black, modifier = Modifier.size(28.dp))
        }
    }
}

// ========================= CARD MENU =========================

@Composable
fun MenuCard(image: Int, title: String, price: String, quantity: Int, onIncrease: () -> Unit, onDecrease: () -> Unit) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {

            Image(
                painter = painterResource(id = image),
                contentDescription = title,
                modifier = Modifier.size(90.dp).clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold)
                Text(price, color = Color.Gray, fontSize = 13.sp)
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(Color(0xFFFF7043))
            ) {
                Text("-", color = Color.White, modifier = Modifier.padding(8.dp).clickable(onClick = onDecrease))
                Text("$quantity", color = Color.White, modifier = Modifier.padding(horizontal = 6.dp))
                Text("+", color = Color.White, modifier = Modifier.padding(8.dp).clickable(onClick = onIncrease))
            }
        }
    }
}