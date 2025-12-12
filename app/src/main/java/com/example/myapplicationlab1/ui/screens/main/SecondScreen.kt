package com.example.myapplicationlab1.ui.screens.main

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplicationlab1.models.ZodiacSign
import com.example.myapplicationlab1.viewmodels.ZodiacViewModel
import androidx.compose.foundation.lazy.items


@Composable
fun SecondScreen() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "zodiac_list"
    ) {

        composable("zodiac_list") {
            ZodiacListScreen(
                onSignClick = { signName ->
                    navController.navigate("prediction/$signName")
                },
                onBack = {
                    // якщо потрібно повернутися у головну навігацію
                }
            )
        }

        composable("prediction/{sign}") { backStackEntry ->
            val sign = backStackEntry.arguments?.getString("sign") ?: ""

            PredictionScreen(
                zodiac = sign,
                onBack = { navController.popBackStack() }
            )
        }
    }
}


@Composable
fun ZodiacItem(sign: ZodiacSign, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = sign.emoji,
            modifier = Modifier.padding(end = 12.dp),
            fontSize = 28.sp
        )
        Column {
            Text(text = sign.name, fontSize = 20.sp)
            Text(text = sign.dateRange, fontSize = 14.sp, color = Color.Gray)
        }
    }
}

@Composable
fun ZodiacListScreen(
    viewModel: ZodiacViewModel = viewModel(),
    onSignClick: (String) -> Unit,
    onBack: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {

        Text(
            text = "Оберіть свій знак зодіаку",
            modifier = Modifier.padding(32.dp),
            fontSize = 22.sp
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {
            items(viewModel.signs) { sign ->
                ZodiacItem(sign = sign) {
                    onSignClick(sign.name)
                }
            }
        }
    }
}

@Composable
fun PredictionScreen(
    zodiac: String,
    viewModel: ZodiacViewModel = viewModel(),
    onBack: () -> Unit
) {
    val prediction = remember { viewModel.getRandomPrediction() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text("$zodiac:", fontSize = 26.sp)
        Spacer(Modifier.height(12.dp))
        Text(prediction, fontSize = 20.sp, textAlign = TextAlign.Center)

        Spacer(Modifier.height(20.dp))
        Button(onClick = onBack) {
            Text("Назад")
        }
    }
}

