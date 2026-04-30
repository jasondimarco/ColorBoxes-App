package com.example.colorboxes

import android.graphics.Color.red
import android.os.Bundle
import android.provider.CalendarContract
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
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
import androidx.compose.ui.text.resolveDefaults
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.colorboxes.ui.theme.ColorBoxesTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ColorBoxesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Screen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Screen(modifier: Modifier = Modifier) {
    var box1 by remember { mutableIntStateOf(1) }
    var box2 by remember { mutableIntStateOf(2) }
    var box3 by remember { mutableIntStateOf(3) }
    var box4 by remember { mutableIntStateOf(0) }
    var isSpinning by remember { mutableStateOf(false) }
    var rando by remember { mutableStateOf(false) }
    var countJob: Job? by remember { mutableStateOf(null) }
    val coroutine = rememberCoroutineScope()
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.LightGray,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Boxes!",
                        fontSize = 60.sp
                    )
                }
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            Column(
                modifier = Modifier.fillMaxHeight().padding(horizontal = 30.dp),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Boxes(box1)
                    Boxes(box2)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                    Boxes(box3)
                    Boxes(box4)
                }
                if (isSpinning) {
                    Button(
                        onClick = {
                            isSpinning = false
                            countJob?.cancel()
                            box1 = 1
                            box2 = 2
                            box3 = 3
                            box4 = 0
                        }
                    ) {
                        Text("Stop!")
                    }
                } else {
                    Button(
                        onClick = {
                            isSpinning = true
                            countJob = coroutine.launch(Dispatchers.Default) {
                                while (true) {
                                    if (!rando) {
                                        delay(1000)
                                        if (box1 == 4) {
                                            box1 = 1
                                            box2 = 4
                                        } else if (box2 == 4) {
                                            box2 = 2
                                            box4 = 4
                                        } else if (box4 == 4) {
                                            box4 = 0
                                            box3 = 4
                                        } else {
                                            box3 = 3
                                            box1 = 4
                                        }
                                    } else {
                                        delay(100)
                                        val r = (1..4).random()
                                        when (r) {
                                            1 -> {
                                                box1 = 4
                                                box2 = 2
                                                box3 = 3
                                                box4 = 0
                                            }
                                            2 -> {
                                                box1 = 1
                                                box2 = 4
                                                box3 = 3
                                                box4 = 0
                                            }
                                            3 -> {
                                                box1 = 1
                                                box2 = 2
                                                box3 = 4
                                                box4 = 0
                                            }
                                            4 -> {
                                                box1 = 1
                                                box2 = 2
                                                box3 = 3
                                                box4 = 4
                                            }
                                        }
                                        delay(1000)
                                        box1 = 1
                                        box2 = 2
                                        box3 = 3
                                        box4 = 0
                                    }
                                }
                            }
                        }
                    ) {
                        Text("Begin?")
                    }
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = rando,
                        onCheckedChange = { rando = it }
                    )
                    Text(
                        text = "Randomize"
                    )
                }
            }
        }
    }
}

@Composable
fun Boxes(c: Int) {
    val colors = listOf(
        Color.Red,
        Color.Blue,
        Color.Green,
        Color.Yellow,
        Color.Magenta,
        Color.Cyan
    )
        Box(
        modifier = Modifier
            .size(150.dp, 250.dp)
            .background(colors.get(c))
        )
}