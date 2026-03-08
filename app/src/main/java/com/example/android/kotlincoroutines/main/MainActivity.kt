package com.example.android.kotlincoroutines.main

import android.os.Bundle
import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import com.example.android.kotlincoroutines.ui.theme.KotilinCoroutinesCodelabTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotilinCoroutinesCodelabTheme {
                val database = getDatabase(this)
                val repository = TitleRepository(getNetworkService(), database.titleDao)
                val viewModel = ViewModelProvider(this, MainViewModel.FACTORY(repository))
                    .get(MainViewModel::class.java)
//                val title by viewModel.title.observeAsState()
//                val taps by viewModel.taps.observeAsState()
//                val spinner by viewModel.spinner.observeAsState()
                var title by remember { mutableStateOf("text") }
                var taps by remember { mutableStateOf("taps") }
                var spinner by remember { mutableStateOf(false) }
                viewModel.title.observe(this) { value ->
                    value?.let {
                        title = it
                    }
                }

                viewModel.taps.observe(this) { value ->
                    taps = value
                }

                // show the spinner when [MainViewModel.spinner] is true
                viewModel.spinner.observe(this) { value ->
                    value.let { show ->
                        spinner = show
                    }
                }
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            title = { Text("Kotilin Coroutines") },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                titleContentColor = MaterialTheme.colorScheme.primary,
                            )
                        )
                    }
                ) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)
                        .fillMaxSize()
                        .background(color = Color.White)
                        .clickable {
                            println("KOTLINCLASS clicked")
                            viewModel.onMainViewClicked()
                        },
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(" $title",
                            modifier = Modifier.padding(8.dp))
                        Text(" $taps",
                            modifier = Modifier.padding(8.dp))
                        if(spinner==true)
                            CircularProgressIndicator()
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotilinCoroutinesCodelabTheme {
        Greeting("Android")
    }
}