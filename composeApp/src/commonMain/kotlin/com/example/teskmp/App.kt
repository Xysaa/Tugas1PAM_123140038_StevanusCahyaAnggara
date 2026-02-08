package com.example.teskmp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun App() {

    val nama = "Stevanus Cahya Anggara"
    val nim = "123140038"

    var visible by remember { mutableStateOf(true) }

    MaterialTheme {
        Scaffold(

            // 🔹 HEADER (di luar Box)
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            text = "KMP Demo App",
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                )
            },

            // 🔹 FLOATING BUTTON (di luar Box)
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { visible = !visible }
                ) {
                    Text("👁")
                }
            },

            // 🔹 FOOTER (di luar Box)
            bottomBar = {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Compose Multiplatform • ${getPlatform().name}",
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }

        ) { padding ->

            // 🔸 KONTEN UTAMA
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.primaryContainer
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {

                AnimatedVisibility(visible = visible) {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(0.85f)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Text(
                                text = "Halo : $nama",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.primary
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = "NIM: $nim",
                                style = MaterialTheme.typography.bodyLarge
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            AssistChip(
                                onClick = {},
                                label = {
                                    Text("Platform: ${getPlatform().name}")
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
