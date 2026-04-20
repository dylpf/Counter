package com.example.counter

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.counter.ui.theme.CounterTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CounterTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = Routes.Slots) {
                    composable<Routes.Slots> {
                        CounterScreen(
                            onNavigateToSecond = { navController.navigate(Routes.Info) }
                        )
                    }
                    composable<Routes.Info> {
                        InfoScreen(
                            onNavigateBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}

sealed class Routes {

    @Serializable
    data object Slots

    @Serializable
    data object Info
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoScreen(onNavigateBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black),
                title = {
                    Text(
                        "How To Play",
                        fontWeight = FontWeight.Bold,
                        color = Color.Red)
                        },
                navigationIcon = {
                    IconButton(onClick = { onNavigateBack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.Red
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).background(Color.Black),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                "1. Press Start...",
                color = Color.Red,
                fontSize = 50.sp
            )
            Text(
                "2. Match 3 Fruits",
                color = Color.Red,
                fontSize = 50.sp
            )
            Text(
                "3. WIN!",
                color = Color.Red,
                fontSize = 50.sp
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CounterScreen(modifier: Modifier = Modifier, onNavigateToSecond: () -> Unit) {
    var count1 by remember { mutableIntStateOf(2) }
    var count2 by remember { mutableIntStateOf(3) }
    var count3 by remember { mutableIntStateOf(0) }
    val coroutine1 = rememberCoroutineScope()
    val coroutine2 = rememberCoroutineScope()
    val coroutine3 = rememberCoroutineScope()
    var isCounting by remember { mutableStateOf(false) }
    var countJob1: Job? by remember { mutableStateOf(null) }
    var countJob2: Job? by remember { mutableStateOf(null) }
    var countJob3: Job? by remember { mutableStateOf(null) }
    var winMessage by remember {mutableStateOf("")}
    var down by remember { mutableStateOf(false) }
    var jobHandler by remember { mutableStateOf(0) }
    val navController = rememberNavController()

    Scaffold (
        topBar = {
            TopAppBar (
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black
                ),
                title = {
                    Text (
                    text = "Slots!",
                    fontWeight = FontWeight.Bold,
                    color = Color.Red
                    )
                        },
                actions = {
                    IconButton (
                        onClick = { onNavigateToSecond() }
                    ) {
                        Icon (
                            imageVector = Icons.Default.Info,
                            contentDescription = "info page",
                            tint = Color.Red
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier.fillMaxSize().padding(innerPadding).background(Color.Black)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = modifier.fillMaxSize()
            ) {
                Row(
                    modifier = Modifier.padding(top = 200.dp).background(Color.Red)
                ) {
                    if(count1 == 0) {
                        Image(
                            painter = painterResource(id = R.drawable.cherry),
                            contentDescription = "cherry",
                            modifier = Modifier
                                .height(140.dp)
                                .width(140.dp)
                                .padding(top = 20.dp, bottom = 20.dp)
                        )
                    }
                    else if(count1 == 1) {
                        Image(
                            painter = painterResource(id = R.drawable.grape),
                            contentDescription = "grape",
                            modifier = Modifier
                                .height(140.dp)
                                .width(140.dp)
                                .padding(top = 20.dp, bottom = 20.dp)
                        )
                    }
                    else if (count1 == 2) {
                        Image(
                            painter = painterResource(id = R.drawable.pear),
                            contentDescription = "pear",
                            modifier = Modifier
                                .height(140.dp)
                                .width(140.dp)
                                .padding(top = 20.dp, bottom = 20.dp)
                        )
                    }
                    else {
                        Image(
                            painter = painterResource(id = R.drawable.strawberry),
                            contentDescription = "strawberry",
                            modifier = Modifier
                                .height(140.dp)
                                .width(140.dp)
                                .padding(top = 20.dp, bottom = 20.dp)
                        )
                    }
                    if(count2 == 0) {
                        Image(
                            painter = painterResource(id = R.drawable.cherry),
                            contentDescription = "cherry",
                            modifier = Modifier
                                .height(140.dp)
                                .width(140.dp)
                                .padding(top = 20.dp, bottom = 20.dp)
                        )
                    }
                    else if(count2 == 1) {
                        Image(
                            painter = painterResource(id = R.drawable.grape),
                            contentDescription = "grape",
                            modifier = Modifier
                                .height(140.dp)
                                .width(140.dp)
                                .padding(top = 20.dp, bottom = 20.dp)
                        )
                    }
                    else if (count2 == 2) {
                        Image(
                            painter = painterResource(id = R.drawable.pear),
                            contentDescription = "pear",
                            modifier = Modifier
                                .height(140.dp)
                                .width(140.dp)
                                .padding(top = 20.dp, bottom = 20.dp)
                        )
                    }
                    else {
                        Image(
                            painter = painterResource(id = R.drawable.strawberry),
                            contentDescription = "strawberry",
                            modifier = Modifier
                                .height(140.dp)
                                .width(140.dp)
                                .padding(top = 20.dp, bottom = 20.dp)
                        )
                    }
                    if(count3 == 0) {
                        Image(
                            painter = painterResource(id = R.drawable.cherry),
                            contentDescription = "cherry",
                            modifier = Modifier
                                .height(140.dp)
                                .width(140.dp)
                                .padding(top = 20.dp, bottom = 20.dp)
                        )
                    }
                    else if(count3 == 1) {
                        Image(
                            painter = painterResource(id = R.drawable.grape),
                            contentDescription = "grape",
                            modifier = Modifier
                                .height(140.dp)
                                .width(140.dp)
                                .padding(top = 20.dp, bottom = 20.dp)
                        )
                    }
                    else if (count3 == 2) {
                        Image(
                            painter = painterResource(id = R.drawable.pear),
                            contentDescription = "pear",
                            modifier = Modifier
                                .height(140.dp)
                                .width(140.dp)
                                .padding(top = 20.dp, bottom = 20.dp)
                        )
                    }
                    else {
                        Image(
                            painter = painterResource(id = R.drawable.strawberry),
                            contentDescription = "strawberry",
                            modifier = Modifier
                                .height(140.dp)
                                .width(140.dp)
                                .padding(top = 20.dp, bottom = 20.dp)
                        )
                    }

                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = winMessage,
                        fontSize = 60.sp,
                        modifier = Modifier,
                        fontWeight = FontWeight.Bold,
                        color = Color.Red
                    )
                }
                if (jobHandler != 0 && jobHandler <= 3) {
                    Button(
                        onClick = {
                            if(jobHandler == 1) {
                                countJob1?.cancel()
                                jobHandler++
                            }
                            else if(jobHandler == 2) {
                                countJob2?.cancel()
                                jobHandler++
                            }
                            else {
                                countJob3?.cancel()
                                jobHandler++
                            }
                            if (jobHandler == 4) {
                                if (count1 == count2 && count2 == count3)
                                    winMessage = "YOU WON!"
                                else
                                    winMessage = "You Lose."
                            }
                        },
                        modifier = Modifier.padding(bottom = 40.dp),
                        colors = ButtonColors(
                            containerColor = Color.Red,
                            contentColor = Color.White,
                            disabledContainerColor = Color.Red,
                            disabledContentColor = Color.White
                        )
                    ) {
                        Text("STOP")
                    }
                } else {
                    Button(
                        onClick = {
                            winMessage = ""
                            jobHandler = 1
                            countJob1 = coroutine1.launch(Dispatchers.Default) {
                                    while(true) {
                                        delay(200)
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
                                    delay(150)
                                    count3++
                                    if(count3 == 4)
                                        count3 = 0
                                }
                            }
                        },
                        modifier = Modifier.padding(bottom = 40.dp),
                        colors = ButtonColors(
                            containerColor = Color.Red,
                            contentColor = Color.White,
                            disabledContainerColor = Color.Red,
                            disabledContentColor = Color.White
                        )
                    ) {
                        Text("Start!")
                    }
                }
            }
        }
    }

}