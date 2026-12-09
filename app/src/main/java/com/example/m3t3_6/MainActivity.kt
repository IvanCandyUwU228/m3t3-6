package com.example.m3t3_6

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


class MainActivity : ComponentActivity() {
    companion object{
        private const val TAG = "LifeCycleTest"
    }
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG,"onCreate вызван")
        enableEdgeToEdge()
        setContent {
            val windowSize = calculateWindowSizeClass(activity = this)
            AdaptiveApp(windowSize = windowSize.widthSizeClass)
        }

    }
    override fun onStart(){
        super.onStart()
        Log.d(TAG,"onStart вызван")
    }
    override fun onResume(){
        super.onResume()
        Log.d(TAG,"onResume вызван")
    }
    override fun onStop(){
        super.onStop()
        Log.d(TAG,"onStop вызван")
    }
    override fun onDestroy(){
        super.onDestroy()
        Log.d(TAG,"onDestroy вызван")
    }
}
@Composable
fun AdaptiveApp(
    windowSize: WindowWidthSizeClass,
    vm: CounterViewModel = viewModel()
) {
    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
            AppNavigation(vm = vm)
        }
        else -> {
            Row(modifier = Modifier.fillMaxSize()) {
                Box(modifier = Modifier.weight(1f)) {
                    CounterScreen(vm = vm, onNavigatToDetails = {})
                }
                Box(modifier = Modifier.weight(1f)) {
                    Chet(num = vm.count, onNavigateToHome = {})
                }
            }
        }
    }
}

@Composable
fun CounterScreen(
    vm: CounterViewModel,
    onNavigatToDetails: () -> Unit
    ){
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = vm.count.toString(),
            fontSize = 48.sp
        )
        Button(onClick = {vm.increment()}) {
            Text("+1")
        }
        Button(onClick = onNavigatToDetails) { }
    }
}

@Composable
fun Chet(
    num: Int,
    onNavigateToHome: () -> Unit)
{
    val result = if (num % 2 ==0)"Чётное" else "Нечётное"
    Column(modifier = Modifier
        .fillMaxSize() ,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center)
    {
        Text(text = "Экран чётности")
        Text(
            text = result,
            fontSize = 24.sp
        )
        Button(onClick = onNavigateToHome) { }
    }
}

@Composable
fun AppNavigation(vm: CounterViewModel) {
    val vm: CounterViewModel = viewModel()
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "Home"
    ){
        composable("Home"){
            CounterScreen(vm){navController.navigate("Details")}
        }
        composable("Details"){
            Chet(num = vm.count){navController.navigate("Home")}
        }
    }
}