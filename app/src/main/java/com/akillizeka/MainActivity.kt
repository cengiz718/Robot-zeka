package com.akillizeka

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF172554)
private val Blue = Color(0xFF2563EB)
private val Cyan = Color(0xFF22D3EE)
private val Paper = Color(0xFFF4F7FF)
private val Ink = Color(0xFF172033)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AkilliZekaApp() }
    }
}

private data class Game(val id: Int, val title: String, val category: String, val emoji: String, val level: Int)
private val categories = listOf(
    "Hafıza" to "🧠", "Dikkat" to "👀", "Mantık" to "🧩", "Matematik" to "🔢",
    "Kelime" to "📚", "Görsel zekâ" to "🎨", "Problem çözme" to "💡",
    "Uzamsal zekâ" to "🧊", "Bilim" to "🔬", "Kodlama" to "🤖",
    "Sosyal-duygusal" to "💛", "Günlük yaşam" to "🌱"
)
private val games = List(1000) { index ->
    val category = categories[index % categories.size]
    Game(index + 1, "${category.first} Görevi ${index + 1}", category.first, category.second, (index % 3) + 1)
}

@Composable
private fun AkilliZekaApp() {
    var tab by remember { mutableStateOf("Ana sayfa") }
    var selectedGame by remember { mutableStateOf<Game?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var played by remember { mutableIntStateOf(0) }
    var correct by remember { mutableIntStateOf(0) }
    var selectedCategory by remember { mutableStateOf<String?>(null) }

    MaterialTheme(
        colorScheme = lightColorScheme(primary = Blue, secondary = Cyan, background = Paper)
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = Paper) {
            Column {
                if (selectedGame != null) {
                    GameScreen(
                        game = selectedGame!!,
                        onAnswer = { good ->
                            played++
                            if (good) { correct++; score += 10 }
                            selectedGame = null
                            tab = "Oyunlar"
                        },
                        onBack = { selectedGame = null }
                    )
                } else {
                    when (tab) {
                        "Oyunlar" -> GamesScreen(
                            selectedCategory = selectedCategory,
                            onCategory = { selectedCategory = it },
                            onGame = { selectedGame = it }
                        )
                        "İlerleme" -> ProgressScreen(played, correct, score)
                        "Veli" -> ParentScreen(played, correct, score)
                        else -> HomeScreen(
                            onStart = { tab = "Oyunlar" },
                            onProgress = { tab = "İlerleme" },
                            onGame = { selectedGame = games.first() }
                        )
                    }
                    NavigationBar(containerColor = Color.White) {
                        listOf("Ana sayfa" to "🏠", "Oyunlar" to "🎮", "İlerleme" to "📈", "Veli" to "👨‍👩‍👧").forEach { item ->
                            NavigationBarItem(
                                selected = tab == item.first,
                                onClick = { tab = item.first; selectedCategory = null },
                                icon = { Text(item.second, fontSize = 19.sp) },
                                label = { Text(item.first, fontSize = 10.sp) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RobotHeader() {
    Row(
        modifier = Modifier.fillMaxWidth().background(
            Brush.horizontalGradient(listOf(Navy, Blue, Color(0xFF0891B2)))
        ).padding(horizontal = 20.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(66.dp).background(Color.White, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("🤖", fontSize = 39.sp)
        }
        Spacer(Modifier.width(14.dp))
        Column {
            Text("ZEKOBOT", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.ExtraBold)
            Text("Birlikte keşfedelim!", color = Color.White.copy(alpha = .9f), fontSize = 13.sp)
        }
    }
}

@Composable
private fun HomeScreen(onStart: () -> Unit, onProgress: () -> Unit, onGame: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        RobotHeader()
        Column(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text("Merhaba, küçük kâşif! ✨", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Ink)
            Text("Her gün biraz keşfet, öğren ve geliş.", color = Color(0xFF64748B))
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("🚀 Bugünün macerası", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("ZEKOBOT seninle yeni görevler çözmeye hazır.")
                    Button(onClick = onStart, modifier = Modifier.fillMaxWidth()) { Text("Oyunlara Başla") }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard("1.000", "Etkinlik", Modifier.weight(1f))
                StatCard("12", "Gelişim alanı", Modifier.weight(1f))
            }
            Card(
                modifier = Modifier.fillMaxWidth().clickable { onGame() },
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2FE))
            ) {
                Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("🧩", fontSize = 34.sp)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Hızlı oyun", fontWeight = FontWeight.Bold, color = Navy)
                        Text("Bir görev çözerek başla.", color = Navy)
                    }
                    Text("›", fontSize = 30.sp, color = Blue)
                }
            }
            OutlinedButton(onClick = onProgress, modifier = Modifier.fillMaxWidth()) { Text("Gelişimimi Gör") }
            Spacer(Modifier.weight(1f))
            Text("Reklamsız • Çocuk dostu • İnternet gerektirmeyen temel oyunlar", fontSize = 11.sp, color = Color.Gray, textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun StatCard(value: String, label: String, modifier: Modifier = Modifier) {
    Card(modifier, colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text(value, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold, color = Blue)
            Text(label, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
private fun GamesScreen(selectedCategory: String?, onCategory: (String?) -> Unit, onGame: (Game) -> Unit) {
    Column(Modifier.fillMaxSize()) {
        RobotHeader()
        Text("Oyun dünyaları", Modifier.padding(start = 18.dp, top = 16.dp, bottom = 8.dp), fontSize = 22.sp, fontWeight = FontWeight.Bold)
        if (selectedCategory == null) {
            LazyColumn(contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                items(categories) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onCategory(item.first) },
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(item.second, fontSize = 28.sp)
                            Spacer(Modifier.width(14.dp))
                            Text(item.first, Modifier.weight(1f), fontWeight = FontWeight.SemiBold)
                            Text("›", color = Blue, fontSize = 26.sp)
                        }
                    }
                }
            }
        } else {
            Row(Modifier.padding(horizontal = 18.dp), verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = { onCategory(null) }) { Text("← Tüm alanlar") }
                Text(selectedCategory, fontWeight = FontWeight.Bold)
            }
            val matching = games.filter { it.category == selectedCategory }
            LazyColumn(contentPadding = PaddingValues(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(matching) { game ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onGame(game) },
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(game.emoji, fontSize = 27.sp)
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(game.title, fontWeight = FontWeight.SemiBold)
                                Text("Seviye ${game.level} • Görev #${game.id}", fontSize = 11.sp, color = Color.Gray)
                            }
                            Text("Oyna ›", color = Blue, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GameScreen(game: Game, onAnswer: (Boolean) -> Unit, onBack: () -> Unit) {
    var chosen by remember(game.id) { mutableIntStateOf(-1) }
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        TextButton(onClick = onBack) { Text("← Oyunlara dön") }
        RobotHeader()
        Text(game.emoji + "  " + game.category, color = Blue, fontWeight = FontWeight.Bold)
        Text("ZEKOBOT'un sorusu", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Ink)
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(questionFor(game), fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                listOf("2", "3", "4").forEachIndexed { index, answer ->
                    val isSelected = chosen == index
                    OutlinedButton(
                        onClick = { chosen = index },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.outlinedButtonColors(containerColor = if (isSelected) Color(0xFFDBEAFE) else Color.White)
                    ) { Text(answer, fontSize = 18.sp) }
                }
                Button(
                    onClick = { onAnswer(chosen == correctIndex(game)) },
                    enabled = chosen >= 0,
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Cevabı Kontrol Et") }
            }
        }
        Text("İpucu: Acele etme, dikkatlice düşün. 🌟", color = Color.Gray)
    }
}

private fun questionFor(game: Game): String = when (game.id % 3) {
    0 -> "1 + 2 kaç eder?"
    1 -> "2, 3'ten sonra hangi sayı gelir?"
    else -> "Bir çiftin içinde kaç nesne bulunur?"
}
private fun correctIndex(game: Game): Int = when (game.id % 3) { 0 -> 1; 1 -> 2; else -> 0 }

@Composable
private fun ProgressScreen(played: Int, correct: Int, score: Int) {
    Column(Modifier.fillMaxSize()) {
        RobotHeader()
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text("Gelişim panom", fontSize = 23.sp, fontWeight = FontWeight.Bold)
            Text("Bu cihazdaki mevcut oturum özeti", color = Color.Gray)
            StatCard(played.toString(), "Tamamlanan görev")
            StatCard(correct.toString(), "Doğru cevap")
            StatCard(score.toString(), "Yıldız puanı")
            Text("Bu ilk sürümde veriler uygulama oturumu boyunca tutulur; kalıcı raporlama sonraki aşamada eklenecektir.", fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
private fun ParentScreen(played: Int, correct: Int, score: Int) {
    Column(Modifier.fillMaxSize()) {
        RobotHeader()
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Veli alanı", fontSize = 23.sp, fontWeight = FontWeight.Bold)
            Text("Çocuğun öğrenme yolculuğunu güvenli biçimde takip edin.")
            StatCard(played.toString(), "Oturumda çözülen görev")
            StatCard(if (played == 0) "—" else "${(correct * 100 / played)}%", "Doğru yanıt oranı")
            StatCard(score.toString(), "Kazanılan puan")
            Text("Not: Bu göstergeler eğitim amaçlıdır; IQ ölçümü veya klinik değerlendirme değildir. İlerleme şu anda yalnızca açık oturumda saklanır.", fontSize = 12.sp, color = Color.Gray)
        }
    }
}
