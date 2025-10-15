package com.example.shoppinglist.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shoppinglist.R

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Ganti dengan foto santai sendiri di drawable
        Image(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = "Foto Profil",
            modifier = Modifier
                .size(140.dp)
                .padding(8.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(4.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text("Nama: Sistri Mahira", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("NIM: 2211523006", fontSize = 16.sp)
                Text("Hobi: Badminton", fontSize = 16.sp)
                Text("Tempat, Tanggal Lahir: Padang, 14 Januari 2003", fontSize = 16.sp)
                Text("Peminatan: Mobile Programming", fontSize = 16.sp)
            }
        }
    }
}
