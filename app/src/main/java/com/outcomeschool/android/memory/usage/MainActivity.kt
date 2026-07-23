package com.outcomeschool.android.memory.usage

import android.content.ComponentCallbacks2
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), ComponentCallbacks2 {

    private val idList = arrayListOf<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        logCurrentMemoryProfile("onCreate start")

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        logCurrentMemoryProfile("onCreate after setContentView")

        Thread {
            Thread.sleep(10000)
            logCurrentMemoryProfile("onCreate end after delay")
        }.start()
    }

    fun execute(view: View) {
        for (i in 1..1000000) {
            idList.add(i)
        }
        logCurrentMemoryProfile("execute current idList size : ${idList.size}")
    }

    // adb shell am send-trim-memory com.outcomeschool.android.memory.usage 1
    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        Log.d("MainActivity", "onTrimMemory")
    }

}