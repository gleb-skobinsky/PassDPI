package org.cheburnet.passdpi.main.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

private val LightGreen = Color(136, 231, 136)
private val LightRed = Color(255, 168, 181)

@Composable
fun MainScreen() {
    val viewModel: MainViewModel = viewModel()
    val proxyRunning by viewModel.proxyRunning.collectAsStateWithLifecycle()
    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.primaryContainer)
            .safeContentPadding()
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Button(
            onClick = viewModel::onButtonClick
        ) {
            Text("Click me!")
        }
        Box(
            Modifier
                .padding(top = 32.dp)
                .fillMaxWidth(0.7f)
                .aspectRatio(1f)
                .clip(CircleShape)
                .background(
                    if (proxyRunning) {
                        LightGreen
                    } else {
                        LightRed
                    }
                )

        )
    }
}