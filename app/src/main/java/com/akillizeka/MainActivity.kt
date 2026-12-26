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

internal data class Game(val id: Int, val title: String, val category: String, val emoji: String, val level: Int)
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

internal data class Question(val prompt: String, val options: List<String>, val answer: String, val hint: String)

internal fun questionFor(game: Game): Question {
    val n = game.id
    val q = when (game.category) {
        "Hafıza" -> when (n % 3) {
            0 -> Triple("🔴 🔵 🔴 🔵 dizisinde sıradaki renk hangisi?", listOf("Kırmızı", "Mavi", "Yeşil"), "Kırmızı")
            1 -> Triple("🍎 🍌 🍎 🍌 dizisinde sıradaki meyve hangisi?", listOf("Elma", "Muz", "Armut"), "Elma")
            else -> Triple("⭐ 🌙 ⭐ 🌙 dizisinde sıradaki şekil hangisi?", listOf("Güneş", "Yıldız", "Ay"), "Yıldız")
        }
        "Dikkat" -> when (n % 3) {
            0 -> Triple("Hangisi diğerlerinden farklı?", listOf("Kedi", "Kedi", "Balık"), "Balık")
            1 -> Triple("Hangisi bir meyve değildir?", listOf("Elma", "Havuç", "Armut"), "Havuç")
            else -> Triple("Hangisinin dört kenarı vardır?", listOf("Üçgen", "Kare", "Daire"), "Kare")
        }
        "Mantık" -> when (n % 3) {
            0 -> Triple("Kuş uçar, balık ne yapar?", listOf("Yüzer", "Havlar", "Zıplar"), "Yüzer")
            1 -> Triple("Gece olunca gökyüzünde genellikle ne görürüz?", listOf("Yıldızlar", "Gökkuşağı", "Güneş"), "Yıldızlar")
            else -> Triple("Ayakkabı giyilir, şapka nereye takılır?", listOf("Ayağa", "Başa", "Ele"), "Başa")
        }
        "Matematik" -> {
            val a = (n % 8) + 1
            val b = ((n / 3) % 8) + 1
            val answer = a + b
            Triple("$a + $b işleminin sonucu kaçtır?", listOf(answer.toString(), (answer + 1).toString(), (answer - 1).coerceAtLeast(0).toString()), answer.toString())
        }
        "Kelime" -> when (n % 3) {
            0 -> Triple("“Mutlu” kelimesinin yakın anlamı hangisidir?", listOf("Neşeli", "Üzgün", "Kızgın"), "Neşeli")
            1 -> Triple("“Büyük” kelimesinin zıt anlamı hangisidir?", listOf("Geniş", "Küçük", "Uzun"), "Küçük")
            else -> Triple("Hangisi bir taşıt adıdır?", listOf("Masa", "Otobüs", "Kalem"), "Otobüs")
        }
        "Görsel zekâ" -> when (n % 3) {
            0 -> Triple("🔺 🔵 🔺 🔵 dizisinde sıradaki şekil hangisi?", listOf("Üçgen", "Daire", "Kare"), "Üçgen")
            1 -> Triple("Hangi şeklin köşesi yoktur?", listOf("Kare", "Üçgen", "Daire"), "Daire")
            else -> Triple("Hangi ikili aynı şekli gösterir?", listOf("⭐ ve ⭐", "⭐ ve 🌙", "🔺 ve 🔵"), "⭐ ve ⭐")
        }
        "Problem çözme" -> when (n % 3) {
            0 -> Triple("Yağmurda ıslanmamak için ne kullanırsın?", listOf("Şemsiye", "Güneş gözlüğü", "Yelpaze"), "Şemsiye")
            1 -> Triple("Bir oyuncağın pili biterse ne yapmalısın?", listOf("Pili uygun şekilde değiştirmek", "Oyuncağı suya koymak", "Yere atmak"), "Pili uygun şekilde değiştirmek")
            else -> Triple("Kaybolduğunda en güvenli davranış hangisidir?", listOf("Tanımadığın biriyle gitmek", "Güvenilir bir görevliye yardım sormak", "Tek başına uzaklaşmak"), "Güvenilir bir görevliye yardım sormak")
        }
        "Uzamsal zekâ" -> when (n % 3) {
            0 -> Triple("Bir küpün kaç yüzü vardır?", listOf("4", "6", "8"), "6")
            1 -> Triple("Bir karenin kaç köşesi vardır?", listOf("3", "4", "5"), "4")
            else -> Triple("Sağ elinin karşı yönü hangisidir?", listOf("Sol", "Yukarı", "İleri"), "Sol")
        }
        "Bilim" -> when (n % 3) {
            0 -> Triple("Bitkiler büyümek için hangisine ihtiyaç duyar?", listOf("Işık ve su", "Plastik", "Duman"), "Işık ve su")
            1 -> Triple("Dünya'nın doğal uydusu hangisidir?", listOf("Mars", "Ay", "Güneş"), "Ay")
            else -> Triple("Su donduğunda neye dönüşür?", listOf("Buz", "Buhar", "Toprak"), "Buz")
        }
        "Kodlama" -> when (n % 3) {
            0 -> Triple("Robot: İLERİ, İLERİ, SAĞ komutlarını alır. Son komut hangisidir?", listOf("İleri", "Geri", "Sağ"), "Sağ")
            1 -> Triple("Bir komutu tekrar çalıştırmaya ne denir?", listOf("Döngü", "Silgi", "Renk"), "Döngü")
            else -> Triple("Robotun doğru yolu bulması için önce ne yapmalıyız?", listOf("Adımları planlamak", "Ekranı kapatmak", "Rastgele tuşlara basmak"), "Adımları planlamak")
        }
        "Sosyal-duygusal" -> when (n % 3) {
            0 -> Triple("Arkadaşın üzgünse nasıl davranırsın?", listOf("Onu dinler ve destek olurum", "Onunla alay ederim", "Yok sayarım"), "Onu dinler ve destek olurum")
            1 -> Triple("Bir oyunda sıranı beklemek neden önemlidir?", listOf("Herkese adil fırsat verir", "Oyunu bozar", "Kimse oynamaz"), "Herkese adil fırsat verir")
            else -> Triple("Bir hata yaptığında en iyi yaklaşım hangisidir?", listOf("Saklamak", "Öğrenip yeniden denemek", "Başkalarını suçlamak"), "Öğrenip yeniden denemek")
        }
        else -> when (n % 3) {
            0 -> Triple("Yemekten önce ne yapmalıyız?", listOf("Ellerimizi yıkamalıyız", "Ayakkabımızı boyamalıyız", "Televizyonu açmalıyız"), "Ellerimizi yıkamalıyız")
            1 -> Triple("Yaya geçidinde ne yapmalıyız?", listOf("Kontrol ederek güvenle geçmeliyiz", "Koşarak aniden çıkmalıyız", "Gözlerimizi kapatmalıyız"), "Kontrol ederek güvenle geçmeliyiz")
            else -> Triple("Dişlerimizi düzenli olarak neyle temizleriz?", listOf("Diş fırçası", "Oyuncak", "Kaşık"), "Diş fırçası")
        }
    }
    return Question(q.first, q.second, q.third, "Seçenekleri dikkatlice incele ve tekrar düşün.")
}

@Composable
private fun GameScreen(game: Game, onAnswer: (Boolean) -> Unit, onBack: () -> Unit) {
    val question = remember(game.id) { questionFor(game) }
    var chosen by remember(game.id) { mutableStateOf<String?>(null) }
    var submitted by remember(game.id) { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        TextButton(onClick = onBack) { Text("← Oyunlara dön") }
        RobotHeader()
        Text("${game.emoji}  ${game.category} • Seviye ${game.level}", color = Blue, fontWeight = FontWeight.Bold)
        Text("ZEKOBOT'un sorusu", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Ink)
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(question.prompt, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
                question.options.forEach { answer ->
                    val selected = chosen == answer
                    OutlinedButton(
                        onClick = { if (!submitted) chosen = answer },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.outlinedButtonColors(containerColor = if (selected) Color(0xFFDBEAFE) else Color.White)
                    ) { Text(answer, fontSize = 16.sp) }
                }
                if (submitted) {
                    Text(
                        if (chosen == question.answer) "Harika! Doğru cevap. ⭐" else "Güzel deneme! Doğru cevap: ${question.answer}",
                        color = if (chosen == question.answer) Color(0xFF15803D) else Color(0xFFB45309),
                        fontWeight = FontWeight.Bold
                    )
                    Button(onClick = { onAnswer(chosen == question.answer) }, modifier = Modifier.fillMaxWidth()) { Text("Devam et") }
                } else {
                    Button(onClick = { submitted = true }, enabled = chosen != null, modifier = Modifier.fillMaxWidth()) { Text("Cevabı Kontrol Et") }
                }
            }
        }
        Text(question.hint, color = Color.Gray, fontSize = 13.sp)
    }
}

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
