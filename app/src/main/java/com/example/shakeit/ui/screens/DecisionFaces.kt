package com.example.shakeit.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shakeit.logic.DecisionMaker
import com.example.shakeit.ui.components.OptionCard
import com.example.shakeit.ui.components.OptionChips
import com.example.shakeit.ui.components.SlotReel
import com.example.shakeit.ui.components.WheelDrawing
import com.example.shakeit.ui.theme.CoinGold
import com.example.shakeit.ui.theme.Ink
import com.example.shakeit.ui.theme.Muted
import com.example.shakeit.ui.theme.Purple
import com.example.shakeit.ui.theme.SlotBackground
import com.example.shakeit.ui.theme.SlotLine

// the middle part of the coin screen
@Composable
fun CoinFace(options: List<String>, result: String) {
    // the coin turns when we get a result
    val coinAngle = remember { Animatable(0f) }

    LaunchedEffect(result) {
        if (result.isNotEmpty()) {
            coinAngle.animateTo(coinAngle.value + 720f, animationSpec = tween(800))
        }
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            options.take(2).forEach { option ->
                OptionCard(option, Modifier.weight(1f))
            }
        }

        Spacer(modifier = Modifier.height(34.dp))

        Box(
            modifier = Modifier
                .size(170.dp)
                .background(CoinGold, CircleShape)
                .border(6.dp, Color.White, CircleShape)
                .rotate(coinAngle.value),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (result.isEmpty()) "?" else result,
                modifier = Modifier.padding(horizontal = 12.dp),
                color = Ink,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}

// the middle part of the dice screen
@Composable
fun DiceFace(options: List<String>, result: String) {
    // the dice spins when we get a result
    val diceAngle = remember { Animatable(0f) }

    LaunchedEffect(result) {
        if (result.isNotEmpty()) {
            diceAngle.animateTo(diceAngle.value + 360f, animationSpec = tween(700))
        }
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .background(Color.White, RoundedCornerShape(28.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("🎲", modifier = Modifier.rotate(diceAngle.value), fontSize = 64.sp)
        }

        Spacer(modifier = Modifier.height(26.dp))

        OptionChips(options)
    }
}

// the middle part of the wheel screen
@Composable
fun WheelFace(options: List<String>, result: String) {
    // the wheel spins when we get a result
    val wheelAngle = remember { Animatable(0f) }

    // true while the wheel is turning, so we can show the loading spinner
    var isSpinning by remember { mutableStateOf(false) }

    LaunchedEffect(result) {
        if (result.isNotEmpty()) {
            val index = options.indexOf(result)
            if (index >= 0) {
                isSpinning = true
                wheelAngle.animateTo(DecisionMaker.wheelAngleFor(index), animationSpec = tween(1600))
                isSpinning = false
            }
        }
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        OptionChips(options)

        Spacer(modifier = Modifier.height(16.dp))

        Text("▼", color = Purple, fontSize = 18.sp)

        WheelDrawing(rotation = wheelAngle.value)

        Spacer(modifier = Modifier.height(16.dp))

        // while the wheel is turning, show a small loading spinner
        Box(modifier = Modifier.height(26.dp), contentAlignment = Alignment.Center) {
            if (isSpinning) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(16.dp),
                        color = Purple,
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Deciding...", color = Muted, fontSize = 13.sp)
                }
            }
        }
    }
}

// the middle part of the slot machine screen
@Composable
fun SlotFace(options: List<String>, result: String) {
    // the reels come down one by one
    val reelOne = remember { Animatable(0f) }
    val reelTwo = remember { Animatable(0f) }
    val reelThree = remember { Animatable(0f) }

    LaunchedEffect(result) {
        if (result.isNotEmpty()) {
            reelOne.snapTo(-60f)
            reelTwo.snapTo(-60f)
            reelThree.snapTo(-60f)

            reelOne.animateTo(0f, animationSpec = tween(450))
            reelTwo.animateTo(0f, animationSpec = tween(450))
            reelThree.animateTo(0f, animationSpec = tween(450))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(SlotBackground, RoundedCornerShape(22.dp))
            .padding(16.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth().height(3.dp).background(SlotLine))
        Spacer(modifier = Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            val first = options.take(3)[0]
            val second = options.take(3)[1]
            val third = options.take(3)[2]

            SlotReel(
                text = if (result.isEmpty()) first else result,
                offsetY = reelOne.value,
                modifier = Modifier.weight(1f)
            )
            SlotReel(
                text = if (result.isEmpty()) second else result,
                offsetY = reelTwo.value,
                modifier = Modifier.weight(1f)
            )
            SlotReel(
                text = if (result.isEmpty()) third else result,
                offsetY = reelThree.value,
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Box(modifier = Modifier.fillMaxWidth().height(3.dp).background(SlotLine))
    }
}
