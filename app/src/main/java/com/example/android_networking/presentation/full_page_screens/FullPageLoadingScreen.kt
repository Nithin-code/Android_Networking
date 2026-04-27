package com.example.android_networking.presentation.full_page_screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.android_networking.ui.theme.TextPrimary

@Preview(showBackground = true)
@Composable
fun FullPageLoadingScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.9f)),
        contentAlignment = Alignment.Center
    ) {

        Row(
            modifier = Modifier
        ) {

            CircularProgressIndicator(
                modifier = Modifier.size(32.dp),
                color = TextPrimary
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = "Loading...",
                color = TextPrimary,
                fontSize = 24.sp
            )

        }

    }
}