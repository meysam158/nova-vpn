package ir.nova.vpn

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF101722)
private val Panel = Color(0xFF1B2735)
private val Mint = Color(0xFF67E6C1)
private val Muted = Color(0xFF9BAABD)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NovaTheme { NovaHome() } }
    }
}

@Composable
private fun NovaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Mint,
            background = Night,
            surface = Panel,
            onPrimary = Night,
            onBackground = Color.White,
            onSurface = Color.White
        ),
        content = content
    )
}

@Composable
private fun NovaHome() {
    val selectedConfig = remember { mutableStateOf<Uri?>(null) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        selectedConfig.value = uri
    }

    Surface(modifier = Modifier.fillMaxSize(), color = Night) {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Security, contentDescription = null, tint = Mint, modifier = Modifier.size(28.dp))
                Text(" NOVA", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Text(" VPN", color = Mint, fontSize = 25.sp, fontWeight = FontWeight.Light)
            }
            Text("حریم خصوصی، بدون هزینه", color = Muted, fontSize = 13.sp)
            Spacer(Modifier.height(42.dp))

            BoxStatus()
            Spacer(Modifier.height(28.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Panel),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Lock, contentDescription = null, tint = Mint)
                        Text("  وضعیت اتصال", fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        if (selectedConfig.value == null) "هنوز کانفیگ سرور اضافه نشده است." else "فایل کانفیگ انتخاب شد؛ موتور اتصال هنوز نصب نشده است.",
                        color = Muted,
                        fontSize = 14.sp
                    )
                    Spacer(Modifier.height(8.dp))
                    Text("برای جلوگیری از نمایش اتصال جعلی، تا آماده شدن سرور و موتور WireGuard دکمه اتصال فعال نیست.",
                        color = Muted, fontSize = 12.sp, lineHeight = 19.sp)
                }
            }

            Spacer(Modifier.height(18.dp))
            Button(
                onClick = { },
                enabled = false,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(disabledContainerColor = Color(0xFF344354))
            ) { Text("اتصال هنوز آماده نیست", fontWeight = FontWeight.Bold) }

            Spacer(Modifier.height(12.dp))
            OutlinedButton(
                onClick = { picker.launch(arrayOf("*/*")) },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.CloudDownload, contentDescription = null)
                Text("  انتخاب فایل کانفیگ WireGuard")
            }

            Spacer(Modifier.weight(1f))
            Text("رایگان • بدون تبلیغات • بدون اشتراک", color = Mint, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            Text("نسخه آزمایشی 0.1.0", color = Muted, fontSize = 11.sp)
        }
    }
}

@Composable
private fun BoxStatus() {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier.size(154.dp).background(Color(0xFF183B3A), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.foundation.layout.Box(
            modifier = Modifier.size(112.dp).background(Color(0xFF24534E), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Security, contentDescription = null, tint = Mint, modifier = Modifier.size(54.dp))
        }
    }
}
