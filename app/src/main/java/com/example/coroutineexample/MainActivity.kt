package com.example.coroutineexample

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.coroutineexample.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.system.measureTimeMillis

class MainActivity : AppCompatActivity() {
    val TAG = "TAG"

    private val binding by lazy { ActivityMainBinding.inflate(layoutInflater) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.btnNext.setOnClickListener {
            lifecycleScope.launch {
                while (true){
                    delay(100)
                    Log.d(TAG, "GlobalScope continue")
                }
            }
            GlobalScope.launch {

                delay(2000)
                Intent(this@MainActivity, SecondActivity::class.java).apply {
                    startActivity(this)
                    finish()
                }
            }
        }
    }

}

private suspend fun fb(n:Int):Long{
    if (n<=1) return n.toLong()
    return fb(n-1)+fb(n-2)
}

private suspend fun doNetworkCall():String{
    delay(2000)
    return "Answer from network call"
}

private suspend fun doNetworkCall2():String{
    delay(3000)
    return "Answer from network call2"
}