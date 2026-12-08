package app.nexora.messenger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.providers.Email
import io.github.jan.supabase.auth.signInWith
import io.github.jan.supabase.auth.signUpWith

private val supabase by lazy {
    createSupabaseClient(
        supabaseUrl = BuildConfig.SUPABASE_URL,
        supabaseKey = BuildConfig.SUPABASE_PUBLISHABLE_KEY
    ) { install(Auth) }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NexoraApp() }
    }
}

@Composable
private fun NexoraApp() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("به NEXORA خوش آمدی") }
    var isSignedIn by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    MaterialTheme(colorScheme = darkColorScheme()) {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("NEXORA", style = MaterialTheme.typography.headlineLarge, color = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(8.dp))
                Text("پیام‌رسان مستقل تو", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(28.dp))
                if (isSignedIn) {
                    Text("ورود موفق بود", style = MaterialTheme.typography.headlineSmall)
                    Text(email, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = { isSignedIn = false; message = "از حساب خارج شدی" }) { Text("خروج") }
                } else {
                    OutlinedTextField(
                        value = email, onValueChange = { email = it }, label = { Text("ایمیل") },
                        singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(
                        value = password, onValueChange = { password = it }, label = { Text("رمز عبور") },
                        singleLine = true, visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(18.dp))
                    Button(
                        onClick = {
                            if (BuildConfig.SUPABASE_URL.isBlank() || BuildConfig.SUPABASE_PUBLISHABLE_KEY.isBlank()) {
                                message = "تنظیمات اتصال سرور کامل نیست. راهنمای SETUP-FA را ببین."
                            } else if (email.isBlank() || password.length < 6) {
                                message = "ایمیل معتبر و رمز حداقل ۶ کاراکتری وارد کن."
                            } else {
                                busy = true
                                message = "در حال ورود..."
                                scope.launch {
                                    try {
                                        supabase.auth.signInWith(Email) { this.email = email.trim(); this.password = password }
                                        isSignedIn = true
                                        message = "ورود موفق بود"
                                    } catch (e: Exception) {
                                        message = e.message?.take(180) ?: "ورود ناموفق بود. اطلاعات را بررسی کن."
                                    } finally { busy = false }
                                }
                            }
                        }, enabled = !busy, modifier = Modifier.fillMaxWidth()
                    ) { Text(if (busy) "لطفاً صبر کن..." else "ورود") }
                    OutlinedButton(
                        onClick = {
                            if (BuildConfig.SUPABASE_URL.isBlank() || BuildConfig.SUPABASE_PUBLISHABLE_KEY.isBlank()) {
                                message = "تنظیمات اتصال سرور کامل نیست. راهنمای SETUP-FA را ببین."
                            } else if (email.isBlank() || password.length < 6) {
                                message = "ایمیل معتبر و رمز حداقل ۶ کاراکتری وارد کن."
                            } else {
                                busy = true
                                message = "در حال ساخت حساب..."
                                scope.launch {
                                    try {
                                        supabase.auth.signUpWith(Email) { this.email = email.trim(); this.password = password }
                                        message = "درخواست ثبت‌نام انجام شد. اگر تأیید ایمیل فعاله، صندوق ایمیلت رو بررسی کن."
                                    } catch (e: Exception) {
                                        message = e.message?.take(180) ?: "ثبت‌نام ناموفق بود."
                                    } finally { busy = false }
                                }
                            }
                        }, enabled = !busy, modifier = Modifier.fillMaxWidth()
                    ) { Text("ساخت حساب جدید") }
                }
                Spacer(Modifier.height(16.dp))
                Text(message, textAlign = TextAlign.Center, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(28.dp))
                Text("ساخته‌شده توسط Shayan Ramezani", style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}
