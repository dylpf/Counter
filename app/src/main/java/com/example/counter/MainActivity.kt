package com.example.counter

import android.R.attr.contentDescription
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.counter.ui.theme.CounterTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CounterTheme {
                    CounterScreen()
                }
            }
        }
    }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CounterScreen(modifier: Modifier = Modifier) {
    var count1 by remember { mutableIntStateOf(0) }
    var count2 by remember { mutableIntStateOf(0) }
    var count3 by remember { mutableIntStateOf(0) }
    val coroutine1 = rememberCoroutineScope()
    val coroutine2 = rememberCoroutineScope()
    val coroutine3 = rememberCoroutineScope()
    var isCounting by remember { mutableStateOf(false) }
    var countJob1: Job? by remember { mutableStateOf(null) }
    var countJob2: Job? by remember { mutableStateOf(null) }
    var countJob3: Job? by remember { mutableStateOf(null) }
    //var speed by remember { mutableFloatStateOf(1000f) }
    var down by remember { mutableStateOf(false) }
    Scaffold (
        topBar = {
            TopAppBar (
                title = { Text("Counter!") },
                actions = {
                    IconButton (
                        onClick = {
                            count1 = 0
                            countJob1?.cancel()
                            isCounting = false
                        }
                    ) {
                        Icon (
                            imageVector = Icons.Default.Close,
                            contentDescription = "Set to 0"
                        )
                    }
                    IconButton (
                        onClick = { down = !down }
                    ) {
                        Icon (
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = "reverse count"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier.fillMaxSize().padding(innerPadding)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = modifier.fillMaxSize()
            ) {
                Row(
                    modifier = Modifier
                ) {
                    Text(
                        text = "$count1",
                        fontSize = 120.sp,
                        modifier = Modifier.padding(top = 90.dp)
                    )
                    Text(
                        text = "$count2",
                        fontSize = 120.sp,
                        modifier = Modifier.padding(top = 90.dp)
                    )
                    Text(
                        text = "$count3",
                        fontSize = 120.sp,
                        modifier = Modifier.padding(top = 90.dp)
                    )
                }
                /*Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Slider(
                        value = speed,
                        onValueChange = { speed = it },
                        valueRange = 100f..2000f,
                        modifier = Modifier.padding(horizontal = 80.dp)
                    )
                    Text(
                        text = "Speed: ${speed.toInt()}"
                    )
                }*/
                if (isCounting) {
                    Button(
                        onClick = {
                            isCounting = false
                            countJob1?.cancel()
                            countJob2?.cancel()
                            countJob3?.cancel()
                        },
                        modifier = Modifier.padding(bottom = 40.dp)
                    ) {
                        Text("STOP")
                    }
                } else {
                    Button(
                        onClick = {
                            isCounting = true
                            countJob1 = coroutine1.launch(Dispatchers.Default) {
                                    while(true) {
                                        delay(400)
                                        count1++
                                        if(count1 == 4)
                                            count1 = 0
                                    }
                            }
                            countJob2 = coroutine2.launch(Dispatchers.Default) {
                                while(true) {
                                    delay(300)
                                    count2++
                                    if(count2 == 4)
                                        count2 = 0
                                }
                            }
                            countJob3 = coroutine3.launch(Dispatchers.Default) {
                                while(true) {
                                    delay(450)
                                    count3++
                                    if(count3 == 4)
                                        count3 = 0
                                }
                            }
                        },
                        modifier = Modifier.padding(bottom = 40.dp)
                    ) {
                        Text("Start!")
                    }
                }
            }
        }
    }

}