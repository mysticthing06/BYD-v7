package com.sealu.companion

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF10151D)
private val Panel = Color(0xFF1B2430)
private val Accent = Color(0xFF42C6B5)
private val Muted = Color(0xFF9AA9B8)

class MainActivity : ComponentActivity() {
    private var locationText by mutableStateOf("Konum izni bekleniyor")
    private var locationManager: LocationManager? = null
    private val locationPermission = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        if (result[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            result[Manifest.permission.ACCESS_COARSE_LOCATION] == true) startLocationUpdates()
        else locationText = "Konum izni verilmedi"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        locationManager = getSystemService(Context.LOCATION_SERVICE) as LocationManager
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Accent, background = Navy, surface = Panel,
                onBackground = Color.White, onSurface = Color.White
            )) {
                SealUApp(
                    locationText = locationText,
                    onRequestLocation = { requestLocationPermission() }
                )
            }
        }
    }

    private fun requestLocationPermission() {
        val fine = checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
        val coarse = checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
        if (fine || coarse) startLocationUpdates()
        else locationPermission.launch(arrayOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ))
    }

    @Suppress("MissingPermission")
    private fun startLocationUpdates() {
        val manager = locationManager ?: return
        val provider = when {
            manager.isProviderEnabled(LocationManager.GPS_PROVIDER) -> LocationManager.GPS_PROVIDER
            manager.isProviderEnabled(LocationManager.NETWORK_PROVIDER) -> LocationManager.NETWORK_PROVIDER
            else -> {
                locationText = "Konum servisleri kapalı"
                return
            }
        }
        try {
            manager.requestLocationUpdates(provider, 3000L, 5f, object : LocationListener {
                override fun onLocationChanged(location: Location) {
                    locationText = "Enlem %.5f • Boylam %.5f • ±%d m".format(
                        location.latitude, location.longitude, location.accuracy.toInt()
                    )
                }
            }, mainLooper)
            manager.getLastKnownLocation(provider)?.let {
                locationText = "Enlem %.5f • Boylam %.5f • ±%d m".format(
                    it.latitude, it.longitude, it.accuracy.toInt()
                )
            }
        } catch (_: SecurityException) {
            locationText = "Konum izni alınamadı"
        }
    }
}

private enum class Page(val label: String) {
    Home("Genel Bakış"), Apps("Uygulamalarım"), Split("Bölünmüş Ekran"), Vehicle("Araç"), Settings("Ayarlar")
}

private data class AppTile(val name: String, val symbol: String, val packageName: String = "")

@Composable
private fun SealUApp(locationText: String, onRequestLocation: () -> Unit) {
    var page by remember { mutableStateOf(Page.Home) }
    var columns by remember { mutableIntStateOf(5) }
    var cellCount by remember { mutableIntStateOf(40) }
    var selectedApp by remember { mutableStateOf("Spotify") }
    val appTiles = remember {
        mutableStateListOf(
            AppTile("Spotify", "♫"), AppTile("YouTube", "▶"),
            AppTile("Radyo", "◉"), AppTile("Canlı TV", "TV"),
            AppTile("YouTube Music", "♪"), AppTile("Podcast", "P")
        )
    }

    Row(Modifier.fillMaxSize().background(Navy)) {
        Column(
            Modifier.width(190.dp).fillMaxHeight().padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("SEAL U", color = Accent, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("COMPANION 0.7", color = Muted, fontSize = 11.sp)
            Spacer(Modifier.height(12.dp))
            Page.values().forEach { item ->
                NavigationRailItem(
                    selected = page == item,
                    onClick = { page = item },
                    icon = {
                        Icon(
                            when (item) {
                                Page.Home -> Icons.Default.Dashboard
                                Page.Apps -> Icons.Default.Apps
                                Page.Split -> Icons.Default.ViewColumn
                                Page.Vehicle -> Icons.Default.DirectionsCar
                                Page.Settings -> Icons.Default.Settings
                            }, contentDescription = null
                        )
                    },
                    label = { Text(item.label, fontSize = 11.sp) },
                    alwaysShowLabel = true
                )
            }
            Spacer(Modifier.weight(1f))
            Text("DEMO / ARAÇ BAĞLANTISI YOK", color = Color(0xFFFFC36B), fontSize = 10.sp)
        }
        Column(Modifier.fillMaxSize().padding(18.dp)) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(page.label, color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                    Text("BYD Seal U EV • Tablet arayüzü", color = Muted, fontSize = 12.sp)
                }
                Surface(color = Panel, shape = RoundedCornerShape(50)) {
                    Text("● DEMO VERİ", color = Color(0xFFFFC36B), modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp), fontSize = 11.sp)
                }
            }
            Spacer(Modifier.height(18.dp))
            when (page) {
                Page.Home -> HomePage(locationText, onRequestLocation)
                Page.Apps -> AppsPage(appTiles, columns, { columns = it }, selectedApp, { selectedApp = it })
                Page.Split -> SplitPage(selectedApp, appTiles)
                Page.Vehicle -> VehiclePage()
                Page.Settings -> SettingsPage(cellCount, { cellCount = it }, columns, { columns = it })
            }
        }
    }
}

@Composable
private fun HomePage(locationText: String, onRequestLocation: () -> Unit) {
    Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
        Column(Modifier.weight(1.2f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MetricCard("Batarya", "%78", "ÖRNEK VERİ", Modifier.weight(1f))
                MetricCard("Tahmini menzil", "342 km", "ÖRNEK VERİ", Modifier.weight(1f))
                MetricCard("Hız", "0 km/sa", "ARAÇTAN OKUNMUYOR", Modifier.weight(1f))
            }
            Surface(Modifier.fillMaxWidth().weight(1f), color = Panel, shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Navigasyon / Konum", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text(locationText, color = Muted)
                    Button(onClick = onRequestLocation) { Icon(Icons.Default.MyLocation, null); Spacer(Modifier.width(8.dp)); Text("GPS konumunu al") }
                    Text("Bu sürüm GPS koordinatını alır; harita, rota ve sesli yönlendirme henüz entegre değildir.", color = Muted, fontSize = 12.sp)
                }
            }
        }
        Column(Modifier.weight(0.8f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Surface(Modifier.fillMaxWidth().weight(1f), color = Panel, shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Şarj takibi", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("%80 hedef bildirimi", color = Accent)
                    LinearProgressIndicator(progress = { 0.78f }, modifier = Modifier.fillMaxWidth())
                    Text("Gösterilen seviye örnek veridir. Gerçek batarya bağlantısı yok.", color = Muted, fontSize = 12.sp)
                }
            }
            Surface(Modifier.fillMaxWidth().weight(1f), color = Panel, shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Medya", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("Uygulamalarım menüsünden medya uygulaması seç.", color = Muted)
                    Text("Harici uygulama açma entegrasyonu bu başlangıç sürümünde tamamlanmadı.", color = Muted, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
private fun MetricCard(title: String, value: String, note: String, modifier: Modifier = Modifier) {
    Surface(modifier, color = Panel, shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, color = Muted, fontSize = 12.sp)
            Text(value, color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Text(note, color = Color(0xFFFFC36B), fontSize = 9.sp)
        }
    }
}

@Composable
private fun AppsPage(
    apps: List<AppTile>, columns: Int, onColumns: (Int) -> Unit,
    selected: String, onSelected: (String) -> Unit
) {
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Izgara sütunu", color = Muted)
            Spacer(Modifier.width(12.dp))
            listOf(4, 5, 6, 8).forEach { n ->
                FilterChip(selected = columns == n, onClick = { onColumns(n) }, label = { Text("$n") })
                Spacer(Modifier.width(6.dp))
            }
            Spacer(Modifier.weight(1f))
            Text("Örnek uygulama kutuları", color = Muted, fontSize = 11.sp)
        }
        LazyVerticalGrid(
            columns = GridCells.Fixed(columns),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(apps) { app ->
                Surface(
                    color = if (selected == app.name) Color(0xFF24423F) else Panel,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.aspectRatio(1.25f).clickable { onSelected(app.name) }
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                        Text(app.symbol, color = Accent, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                        Text(app.name, color = Color.White, fontSize = 12.sp)
                    }
                }
            }
            item {
                Surface(color = Color(0xFF263342), shape = RoundedCornerShape(16.dp), modifier = Modifier.aspectRatio(1.25f)) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                        Icon(Icons.Default.Add, null, tint = Accent)
                        Text("Uygulama ekle", color = Color.White, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun SplitPage(selected: String, apps: List<AppTile>) {
    Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Surface(Modifier.weight(1f).fillMaxHeight(), color = Panel, shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("SOL PANEL", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text("Navigasyon", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Icon(Icons.Default.Map, null, tint = Muted, modifier = Modifier.size(48.dp))
                Text("Harita sağlayıcısı henüz bağlanmadı.", color = Muted)
            }
        }
        Surface(Modifier.weight(1f).fillMaxHeight(), color = Panel, shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("SAĞ PANEL", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text(selected, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("Örnek medya paneli. Harici uygulamalar bu alana gömülü olarak henüz çalıştırılmıyor.", color = Muted)
                apps.forEach { Text("• ${it.name}", color = Muted, fontSize = 12.sp) }
            }
        }
    }
}

@Composable
private fun VehiclePage() {
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Araç bağlantısı kurulmadı", color = Color(0xFFFFC36B), fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("Bu başlangıç projesi BYD araç ağına, fabrika 360° kameralarına veya kilit/klima kontrolüne bağlanmaz.", color = Muted)
        Text("Gerçek entegrasyon için BYD tarafından desteklenen API/SDK veya doğrulanmış, güvenli bir OBD/CAN arayüzü ve araç özelinde test gerekir.", color = Muted)
        Text("Hız, batarya, kilit, klima, cam, sunroof ve kamera işlevleri bu ekranda özellikle demo olarak sunulmamıştır.", color = Muted)
    }
}

@Composable
private fun SettingsPage(cellCount: Int, onCellCount: (Int) -> Unit, columns: Int, onColumns: (Int) -> Unit) {
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Ana ekran düzeni", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text("Hedef hücre sayısı", color = Muted)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(36, 40).forEach { n ->
                FilterChip(selected = cellCount == n, onClick = { onCellCount(n) }, label = { Text("$n hücre") })
            }
        }
        Text("Sütun sayısı: $columns", color = Muted)
        Slider(value = columns.toFloat(), onValueChange = { onColumns(it.toInt().coerceIn(3, 8)) }, valueRange = 3f..8f, steps = 4)
        Text("Not: Bu sürümde hücre hedefi ve sütun sayısı arayüz prototipidir; sürükle-bırak, boyutlandırma ve düzeni kalıcı kaydetme henüz eklenmemiştir.", color = Muted)
    }
}
