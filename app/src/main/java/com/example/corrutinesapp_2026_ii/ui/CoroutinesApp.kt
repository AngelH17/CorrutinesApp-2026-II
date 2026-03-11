package com.example.corrutinesapp_2026_ii.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.corrutinesapp_2026_ii.R
import com.example.corrutinesapp_2026_ii.ui.theme.CorrutinesApp2026IITheme
import com.example.corrutinesapp_2026_ii.ui.viewmodel.MainViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@Composable
fun CoroutinesApp(
    modifier: Modifier = Modifier,
    mainVM: MainViewModel = viewModel()
){
    
    var changeColor by remember { 
        mutableStateOf(false) }

    var contador1 by remember { mutableStateOf(0) }
    var contador2 by remember { mutableStateOf(0) }

    val scope = rememberCoroutineScope()
    var job by remember { mutableStateOf<Job?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = {

                changeColor = !changeColor

                job = scope.launch {

                    for(i in 1..10){
                        delay(1000)
                        contador1 = i
                    }

                    for(i in 1..10){
                        delay(1000)
                        contador2 = i
                    }
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (changeColor) Color.Red else Color.Green
            )
        ) {
            Text(text = "Cambio de color")
        }

        Spacer(modifier = modifier.height(10.dp))

        Text(text = "Contador 1: $contador1")

        Spacer(modifier = modifier.height(10.dp))

        Text(text = "Contador 2: $contador2")

        Spacer(modifier = modifier.height(10.dp))

        Text(text = "${mainVM.countTime} s")

        Spacer(modifier = modifier.height(10.dp))

        Text(text = mainVM.resultState)

        Spacer(modifier = modifier.height(10.dp))

        Button(
            onClick = {
                job?.cancel()
                mainVM.fetchData()
            }
        ) {
            Text(text = "Cancelar contadores")
        }

    }
}



@Preview(showBackground = true)
@Composable
fun CoroutinesAppPreview(){
    CorrutinesApp2026IITheme(darkTheme = false) {
    CoroutinesApp()
    }
}