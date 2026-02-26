package com.example.biodatacv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.biodatacv.ui.theme.BiodataCVTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BiodataCVTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BiodataCVScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun BiodataCVScreen(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        HeaderSection(
            name = "Azzahra Callysta Putri Aditya",
            title = "Teknologi Informasi",
            location = "Malang, Indonesia"
        )

        SectionCard(title = "Profil Singkat") {
            Text(
                "Mahasiswa yang tertarik pada pengembangan Android, UI/UX, dan pemrograman berbasis Kotlin. " +
                        "Terbiasa mengerjakan project kampus dan latihan problem solving."
            )
        }

        SectionCard(title = "Kontak") {
            InfoRow(label = "Email", value = "zahraracalista13@email.com")
            InfoRow(label = "No. HP", value = "082142388104")
            InfoRow(label = "LinkedIn", value = "linkedin.com/in/azzahracpa")
            InfoRow(label = "GitHub", value = "github.com/azzahracpa")
        }

        SectionCard(title = "Keahlian") {
            ChipRow(
                items = listOf(
                    "Kotlin", "Jetpack Compose", "UI Design",
                    "Java", "SQL", "Git"
                )
            )
        }

        SectionCard(title = "Pendidikan") {
            ItemBlock(
                heading = "S1 Teknologi Informasi",
                subheading = "Universitas ____ (2024 - Sekarang)",
                description = "Fokus: Pemrograman, Basis Data, Jaringan, dan Pengembangan Aplikasi."
            )
        }

        SectionCard(title = "Pengalaman / Organisasi") {
            ItemBlock(
                heading = "Asisten Praktikum Jaringan Komputer",
                subheading = "Kegiatan Kampus (2025)",
                description = "Membantu koordinasi praktikum, dokumentasi, dan komunikasi tim."
            )
        }

        SectionCard(title = "Projek") {
            ItemBlock(
                heading = "Biodata CV App (Android)",
                subheading = "Kotlin + Jetpack Compose",
                description = "Membuat aplikasi CV sederhana dengan tampilan terstruktur dan komponen reusable."
            )
            Spacer(modifier = Modifier.height(6.dp))
            ItemBlock(
                heading = "Manajemen Mahasiswa (Java GUI)",
                subheading = "Java Swing + File .txt",
                description = "CRUD data mahasiswa, sorting/searching, dan penyimpanan ke file lokal."
            )
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "Terakhir diperbarui: 2026",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun HeaderSection(name: String, title: String, location: String) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Foto placeholder (opsional). Nanti bisa diganti Image dari resource.
            Surface(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.primaryContainer
            ) {}

            Spacer(modifier = Modifier.width(14.dp))

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )
                Text(text = title, style = MaterialTheme.typography.bodyMedium)
                Text(
                    text = location,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun SectionCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            content()
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "$label:",
            modifier = Modifier.width(90.dp),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(text = value)
    }
}

@Composable
private fun ItemBlock(heading: String, subheading: String, description: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(heading, fontWeight = FontWeight.SemiBold)
        Text(subheading, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(description, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun ChipRow(items: List<String>) {
    // Simple chip-like layout tanpa library tambahan
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items.take(3).forEach { label ->
            AssistChip(
                onClick = {},
                label = { Text(label) }
            )
        }
    }
    if (items.size > 3) {
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items.drop(3).take(3).forEach { label ->
                AssistChip(
                    onClick = {},
                    label = { Text(label) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BiodataCVPreview() {
    BiodataCVTheme {
        BiodataCVScreen()
    }
}