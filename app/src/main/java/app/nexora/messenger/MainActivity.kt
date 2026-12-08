package app.nexora.messenger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

private val Night = Color(0xFF080D1A)
private val Panel = Color(0xFF111B30)
private val Blue = Color(0xFF5B8CFF)
private val Cyan = Color(0xFF37D6D0)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NexoraApp() }
    }
}

@Composable
fun NexoraApp() {
    var page by remember { mutableStateOf("welcome") }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    MaterialTheme(colorScheme = darkColorScheme(primary = Blue, background = Night, surface = Panel)) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            Surface(Modifier.fillMaxSize(), color = Night) {
                when (page) {
                    "welcome" -> WelcomeScreen({ page = "login" }, { page = "signup" })
                    "login" -> AuthScreen("ورود به NEXORA", "خوش برگشتی!", username, { username = it }, password, { password = it }, null, {}, "ورود", { page = "home" }, { page = "welcome" })
                    "signup" -> AuthScreen("ساخت حساب NEXORA", "حساب مستقل خودت را بساز", username, { username = it }, password, { password = it }, email, { email = it }, "ایجاد حساب", { page = "home" }, { page = "welcome" })
                    else -> HomeScreen(username.ifBlank { "کاربر NEXORA" })
                }
            }
        }
    }
}

@Composable
private fun WelcomeScreen(onLogin: () -> Unit, onSignup: () -> Unit) {
    Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF101D3A), Night, Night))).padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Box(Modifier.size(104.dp).background(Brush.linearGradient(listOf(Blue, Cyan)), RoundedCornerShape(30.dp)), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.ChatBubble, null, tint = Color.White, modifier = Modifier.size(52.dp))
        }
        Spacer(Modifier.height(24.dp))
        Text("NEXORA", fontSize = 34.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 3.sp)
        Text("ارتباطی فراتر از پیام", color = Cyan, fontSize = 15.sp)
        Spacer(Modifier.height(12.dp))
        Text("پیام‌رسان مستقل تو", color = Color.LightGray)
        Spacer(Modifier.height(42.dp))
        Button(onClick = onSignup, modifier = Modifier.fillMaxWidth().height(54.dp), shape = RoundedCornerShape(16.dp)) { Text("ساخت حساب جدید") }
        Spacer(Modifier.height(12.dp))
        OutlinedButton(onClick = onLogin, modifier = Modifier.fillMaxWidth().height(54.dp), shape = RoundedCornerShape(16.dp)) { Text("ورود به حساب") }
        Spacer(Modifier.height(28.dp))
        Text("ساخته‌شده با افتخار توسط Shayan Ramezani", color = Color.Gray, fontSize = 11.sp)
    }
}

@Composable
private fun AuthScreen(title: String, subtitle: String, username: String, onUsername: (String) -> Unit, password: String, onPassword: (String) -> Unit, email: String?, onEmail: (String) -> Unit, action: String, onDone: () -> Unit, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
        Text("NEXORA", color = Cyan, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(18.dp))
        Text(title, color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Color.LightGray)
        Spacer(Modifier.height(30.dp))
        OutlinedTextField(username, onUsername, Modifier.fillMaxWidth(), label = { Text("نام کاربری") }, singleLine = true)
        if (email != null) {
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(email, onEmail, Modifier.fillMaxWidth(), label = { Text("ایمیل (برای حساب کاربری)") }, singleLine = true)
        }
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(password, onPassword, Modifier.fillMaxWidth(), label = { Text("رمز عبور") }, singleLine = true, visualTransformation = PasswordVisualTransformation())
        Spacer(Modifier.height(24.dp))
        Button(onClick = onDone, Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(14.dp)) { Text(action) }
        TextButton(onClick = onBack, Modifier.align(Alignment.CenterHorizontally)) { Text("بازگشت") }
        Text("این نسخه نمایشی است؛ اتصال حساب و پیام‌رسانی هنوز فعال نشده.", color = Color.Gray, fontSize = 11.sp)
    }
}

@Composable
private fun HomeScreen(username: String) {
    val chats = listOf("گفتگوی جدید" to "شروع یک ارتباط تازه", "تیم NEXORA" to "به‌زودی در دسترس", "پیام‌های ذخیره‌شده" to "فضای شخصی تو")
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Column {
                Text("NEXORA", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                Text("سلام، $username", color = Cyan, fontSize = 13.sp)
            }
            Box(Modifier.size(44.dp).background(Panel, CircleShape), contentAlignment = Alignment.Center) { Icon(Icons.Default.Lock, null, tint = Cyan) }
        }
        Spacer(Modifier.height(24.dp))
        OutlinedTextField("", {}, Modifier.fillMaxWidth(), placeholder = { Text("جستجو در گفتگوها") }, leadingIcon = { Icon(Icons.Default.Search, null) }, singleLine = true)
        Spacer(Modifier.height(20.dp))
        Text("گفتگوها", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(chats) { item ->
                Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(46.dp).background(Brush.linearGradient(listOf(Blue, Cyan)), CircleShape), contentAlignment = Alignment.Center) { Icon(Icons.Default.ChatBubble, null, tint = Color.White) }
                    Spacer(Modifier.width(14.dp))
                    Column { Text(item.first, color = Color.White, fontWeight = FontWeight.Bold); Text(item.second, color = Color.Gray, fontSize = 12.sp) }
                }
            }
        }
        Spacer(Modifier.weight(1f))
        Button(onClick = {}, Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(16.dp)) {
            Icon(Icons.Default.Add, null); Spacer(Modifier.width(8.dp)); Text("شروع گفتگوی جدید")
        }
        Text("نسخهٔ اولیه • 0.1.0", Modifier.align(Alignment.CenterHorizontally).padding(top = 12.dp), color = Color.Gray, fontSize = 11.sp)
    }
}
