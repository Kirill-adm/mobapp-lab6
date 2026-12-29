package com.example.lifecycle

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        LifecycleLog.record("onCreate")
        Log.d(TAG, "onCreate")
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    LifecycleScreen()
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        LifecycleLog.record("onStart")
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        LifecycleLog.record("onResume")
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        LifecycleLog.record("onPause")
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        LifecycleLog.record("onStop")
        Log.d(TAG, "onStop")
    }

    override fun onRestart() {
        super.onRestart()
        LifecycleLog.record("onRestart")
        Log.d(TAG, "onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        LifecycleLog.record("onDestroy")
        Log.d(TAG, "onDestroy")
    }

    companion object {
        const val TAG = "ActivityLifecycle"
    }
}
