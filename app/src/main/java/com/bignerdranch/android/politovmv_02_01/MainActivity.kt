package com.bignerdranch.android.politovmv_02_01

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            showFragment(FierstFragment(), false)
        }
    }

    fun showFragment(frag: Fragment, backStack: Boolean = true) {
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.fragment_container, frag)
            if (backStack) addToBackStack(null)
            commit()
        }
    }
}