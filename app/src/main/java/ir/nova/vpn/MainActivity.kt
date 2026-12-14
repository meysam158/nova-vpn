package ir.nova.vpn

import android.app.Activity
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wireguard.android.backend.GoBackend
import com.wireguard.android.backend.Tunnel
import com.wireguard.config.Config
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private val Night = Color(0xFF101722)
private val Panel = Color(0xFF1B2735)
private val Mint = Color(0xFF67E6C1)
private val Muted = Color(0xFF9BAABD)

private object NovaTunnel : Tunnel {
    override fun getName(): String = "nova"
    override fun onStateChange(newState: Tunnel.State) = Unit
}

class MainActivity : ComponentActivity() {
    private val backend by lazy { GoBackend(applicationContext) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NovaTheme { NovaHome(backend = backend) } }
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
private fun NovaHome(backend: GoBackend) {
    val activity = androidx.compose.ui.platform.LocalContext.current as Activity
    val scope = rememberCoroutineScope()
    var selectedConfig by remember { mutableStateOf<Config?>(null) }
    var selectedName by remember { mutableStateOf<String?>(null) }
    var isConnected by remember { mutableStateOf(false) }
    var busy by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf("برای شروع، فایل کانفیگ WireGuard خود را وارد کنید.") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val startTunnel: () -> Unit = {
        val config = selectedConfig
        if (config != null && !busy) {
            busy = true
            errorMessage = null
            status = "در حال برقراری تونل امن…"
            scope.launch {
                try {
                    withContext(Dispatchers.IO) {
                        backend.setState(NovaTunnel, Tunnel.State.UP, config)
                    }
                    isConnected = true
                    status = "تونل WireGuard فعال است."
                } catch (e: Exception) {
                    errorMessage = e.localizedMessage ?: "اتصال برقرار نشد."
                    status = "اتصال ناموفق بود."
                } finally {
                    busy = false
                }
            }
        }
    }

    val vpnPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) startTunnel()
        else {
            status = "مجوز VPN داده نشد."
            errorMessage = "برای ایجاد تونل، اجازه اتصال VPN اندروید لازم است."
        }
    }

    val configPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            busy = true
            errorMessage = null
            scope.launch {
                try {
                    val parsed = withContext(Dispatchers.IO) {
                        activity.contentResolver.openInputStream(uri)?.use { Config.parse(it) }
                            ?: throw IllegalStateException("فایل قابل خواندن نیست.")
                    }
                    selectedConfig = parsed
                    selectedName = uri.lastPathSegment?.substringAfterLast('/') ?: "WireGuard.conf"
                    status = "کانفیگ با موفقیت بررسی شد. آماده اتصال هستید."
                } catch (e: Exception) {
                    selectedConfig = null
                    selectedName = null
                    errorMessage = e.localizedMessage ?: "فایل کانفیگ معتبر نیست."
                    status = "ورود کانفیگ انجام نشد."
                } finally {
                    busy = false
                }
            }
        }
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
            Spacer(Modifier.height(34.dp))

            Box(
                modifier = Modifier.size(150.dp).background(
                    if (isConnected) Color(0xFF174E42) else Color(0xFF183B3A),
                    CircleShape
                ),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier.size(108.dp).background(
                        if (isConnected) Color(0xFF26745F) else Color(0xFF24534E),
                        CircleShape
                    ),
                    contentAlignment = Alignment.Center
                ) {
                    if (busy) CircularProgressIndicator(color = Mint, modifier = Modifier.size(48.dp))
                    else Icon(
                        Icons.Default.Security,
                        contentDescription = null,
                        tint = Mint,
                        modifier = Modifier.size(52.dp)
                    )
                }
            }

            Spacer(Modifier.height(24.dp))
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
                        if (isConnected) "متصل از طریق WireGuard" else if (selectedConfig != null) "کانفیگ: ${selectedName ?: "انتخاب‌شده"}" else "هیچ کانفیگی وارد نشده است.",
                        color = if (isConnected) Mint else Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(status, color = Muted, fontSize = 13.sp, lineHeight = 20.sp)
                    if (errorMessage != null) {
                        Spacer(Modifier.height(8.dp))
                        Text(errorMessage!!, color = Color(0xFFFF9A8B), fontSize = 12.sp)
                    }
                }
            }

            Spacer(Modifier.height(18.dp))
            Button(
                onClick = {
                    if (isConnected) {
                        busy = true
                        scope.launch {
                            try {
                                withContext(Dispatchers.IO) {
                                    backend.setState(NovaTunnel, Tunnel.State.DOWN, null)
                                }
                                isConnected = false
                                status = "اتصال VPN قطع شد."
                            } catch (e: Exception) {
                                errorMessage = e.localizedMessage ?: "قطع اتصال ناموفق بود."
                            } finally {
                                busy = false
                            }
                        }
                    } else {
                        val intent = GoBackend.VpnService.prepare(activity)
                        if (intent != null) vpnPermission.launch(intent) else startTunnel()
                    }
                },
                enabled = !busy && (isConnected || selectedConfig != null),
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isConnected) Color(0xFFB94D4D) else Mint,
                    contentColor = if (isConnected) Color.White else Night,
                    disabledContainerColor = Color(0xFF344354)
                )
            ) {
                Text(if (busy) "لطفاً صبر کنید…" else if (isConnected) "قطع اتصال" else "اتصال امن", fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(12.dp))
            OutlinedButton(
                onClick = { configPicker.launch(arrayOf("application/octet-stream", "text/plain", "*/*")) },
                enabled = !busy && !isConnected,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.CloudDownload, contentDescription = null)
                Text("  انتخاب فایل کانفیگ WireGuard")
            }

            Spacer(Modifier.weight(1f))
            Text(
                "رایگان • بدون تبلیغات • بدون اشتراک",
                color = Mint,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                "کلید خصوصی فقط در حافظه برنامه پردازش می‌شود.",
                color = Muted,
                fontSize = 11.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}
