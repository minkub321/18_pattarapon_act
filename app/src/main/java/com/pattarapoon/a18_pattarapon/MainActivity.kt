package com.pattarapoon.a18_pattarapon
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 1. Data Model
data class ProductItem(
    val id: Int,
    val name: String,
    val description: String,
    val price: String,
    val color: Color,
    val icon: ImageVector
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF6200EE),
                    onPrimary = Color.White
                )
            ) {
                MainAppScreen()
            }
        }
    }
}

@Composable
fun MainAppScreen() {
    val context = LocalContext.current

    // State จำหน้า: 0=หน้าแรก(Home), 1=สินค้า, 2=เพิ่มสินค้า
    var currentScreen by remember { mutableIntStateOf(0) }

    // ข้อมูลสินค้า
    val products = listOf(
        ProductItem(1, "หูฟังแมวเหมียว", "เสียงดี เบสแน่น", "1,290 ฿", Color(0xFFFFCDD2), Icons.Default.Star),
        ProductItem(2, "คีย์บอร์ดสายรุ้ง", "ไฟ RGB จัดเต็ม", "2,500 ฿", Color(0xFFE1BEE7), Icons.Default.Email),
        ProductItem(3, "เมาส์ไร้สาย", "ลื่นไหล ไม่มีสะดุด", "890 ฿", Color(0xFFBBDEFB), Icons.Default.ThumbUp),
        ProductItem(4, "จอยเกม", "จับถนัดมือ สั่นแรง", "1,500 ฿", Color(0xFFC8E6C9), Icons.Default.PlayArrow),
        ProductItem(5, "ลำโพงบลูทูธ", "พกพาสะดวก เสียงใส", "990 ฿", Color(0xFFFFF9C4), Icons.Default.Notifications)
    )

    Scaffold(
        containerColor = Color(0xFFFAFAFA),
        bottomBar = {
            NavigationBar(containerColor = Color.White, tonalElevation = 10.dp) {

                // เมนู 1: หน้าแรก (Home) - ค่าเริ่มต้น
                NavigationBarItem(
                    selected = currentScreen == 0,
                    onClick = { currentScreen = 0 },
                    icon = { Icon(Icons.Default.Home, contentDescription = null, tint = if(currentScreen==0) Color(0xFF6200EE) else Color.Gray) },
                    label = { Text("หน้าแรก", color = if(currentScreen==0) Color(0xFF6200EE) else Color.Gray) }
                )

                // เมนู 2: สินค้า
                NavigationBarItem(
                    selected = currentScreen == 1,
                    onClick = { currentScreen = 1 },
                    icon = { Icon(Icons.Outlined.ShoppingCart, contentDescription = null, tint = if(currentScreen==1) Color(0xFF6200EE) else Color.Gray) },
                    label = { Text("สินค้า", color = if(currentScreen==1) Color(0xFF6200EE) else Color.Gray) }
                )

                // เมนู 3: เพิ่มสินค้า
                NavigationBarItem(
                    selected = currentScreen == 2,
                    onClick = {
                        currentScreen = 2
                        Toast.makeText(context, "เพิ่มสินค้า", Toast.LENGTH_SHORT).show()
                    },
                    icon = { Icon(Icons.Default.AddCircle, contentDescription = null, tint = if(currentScreen==2) Color(0xFF6200EE) else Color.Gray) },
                    label = { Text("เพิ่ม", color = if(currentScreen==2) Color(0xFF6200EE) else Color.Gray) }
                )

                // เมนู 4: ออกจากโปรแกรม
                NavigationBarItem(
                    selected = false,
                    onClick = { context.findActivity()?.finish() },
                    icon = { Icon(Icons.Default.Close, contentDescription = null, tint = Color.Red) },
                    label = { Text("ออก", color = Color.Red) }
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            when (currentScreen) {
                0 -> {
                    // --- ส่วนหน้าแรก (Home Screen) ---
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Default.Home, contentDescription = null, modifier = Modifier.size(100.dp), tint = Color(0xFF6200EE))
                        Spacer(modifier = Modifier.height(24.dp))
                        Text("ยินดีต้อนรับ", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                        Text("นี่คือหน้าแรกของแอปพลิเคชัน", fontSize = 18.sp, color = Color.Gray)
                        Spacer(modifier = Modifier.height(32.dp))

                        // ปุ่มลัดไปดูสินค้า
                        Button(
                            onClick = { currentScreen = 1 },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6200EE))
                        ) {
                            Text("ไปเลือกซื้อสินค้าเลย!")
                        }
                    }
                }
                1 -> {
                    // --- หน้าสินค้า ---
                    Text("สินค้าแนะนำ \uD83D\uDED2", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(16.dp))
                    ProductList(products)
                }
                2 -> {
                    // --- หน้าเพิ่มสินค้า ---
                    Text("เพิ่มสินค้าใหม่ ✨", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(32.dp))
                    AddProductPlaceholder()
                }
            }
        }
    }
}

// Composable: รายการสินค้า
@Composable
fun ProductList(products: List<ProductItem>) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        items(products) { product ->
            StickerProductCard(product)
        }
    }
}

// Composable: การ์ดสินค้า (Design)
@Composable
fun StickerProductCard(product: ProductItem) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = product.color),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .shadow(6.dp, RoundedCornerShape(24.dp))
            .border(2.dp, Color.White, RoundedCornerShape(24.dp))
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.6f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(product.icon, contentDescription = null, tint = Color.DarkGray, modifier = Modifier.size(32.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(product.name, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black.copy(alpha = 0.8f))
                Text(product.description, fontSize = 12.sp, color = Color.DarkGray, maxLines = 1)
            }
            Surface(
                color = Color.White,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text(product.price, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFFE91E63), modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
            }
        }
    }
}

// Composable: หน้า Add Product
@Composable
fun AddProductPlaceholder() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(20.dp))
            .padding(40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Default.AddCircle, contentDescription = null, modifier = Modifier.size(80.dp), tint = Color(0xFFE0E0E0))
        Spacer(modifier = Modifier.height(16.dp))
        Text("รอการกรอกข้อมูล...", color = Color.Gray, fontSize = 16.sp)
        Text("(Toast แจ้งเตือนแสดงแล้ว)", color = Color(0xFF6200EE), fontSize = 14.sp)
    }
}

// Helper Function
fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}