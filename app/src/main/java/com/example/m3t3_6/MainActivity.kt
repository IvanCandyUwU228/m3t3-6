package com.example.m3t3_6

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.m3t3_6.ui.theme.M3t36Theme

class MainActivity : ComponentActivity() {
    companion object{
        private const val TAG = "LifeCycleTest"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG,"onCreate вызван")
        enableEdgeToEdge()
        setContent {
            Text("исследование жизненного цикла")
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
