package com.rmyu.playz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ChessScreen()
        }
    }
}

@Composable
fun ChessScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF202124))
            .padding(8.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "RMYU Playz", color = Color.White, fontSize = 28.sp)
        ChessBoard()
    }
}

@Composable
fun ChessBoard() {
    Column(
        modifier = Modifier
            .padding(top = 16.dp)
            .fillMaxWidth()
            .aspectRatio(1f)
    ) {
        for (row in 0..7) {
            Row(modifier = Modifier.weight(1f)) {
                for (col in 0..7) {
                    val isLight = (row + col) % 2 == 0
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(if (isLight) Color(0xFFEBD3A8) else Color(0xFF8B5A2B)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = pieceAt(row, col),
                            color = if (row < 2) Color.Black else Color.White,
                            fontSize = 32.sp
                        )
                    }
                }
            }
        }
    }
}

// शुरुआत में कौन-सा piece किस खाने में होगा
fun pieceAt(row: Int, col: Int): String {
    val backRow = listOf("♜", "♞", "♝", "♛", "♚", "♝", "♞", "♜")
    return when (row) {
        0, 7 -> backRow[col]
        1, 6 -> "♟\uFE0E"
        else -> ""
    }
}
