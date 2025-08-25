package com.example.soundwave

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import android.widget.ImageView

class OnboardingActivity : AppCompatActivity() {
    
    private lateinit var viewPager: ViewPager2
    private lateinit var adapter: OnboardingAdapter
    private lateinit var indicator1: ImageView
    private lateinit var indicator2: ImageView
    private lateinit var indicator3: ImageView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)
        
        viewPager = findViewById(R.id.viewPager)
        indicator1 = findViewById(R.id.indicator1)
        indicator2 = findViewById(R.id.indicator2)
        indicator3 = findViewById(R.id.indicator3)
        
        adapter = OnboardingAdapter(this)
        viewPager.adapter = adapter
        
        updateIndicators(0)
        
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                updateIndicators(position)
            }
        })
    }
    
    private fun updateIndicators(position: Int) {
        indicator1.setImageResource(if (position == 0) R.drawable.ic_line_selected else R.drawable.ic_line)
        indicator2.setImageResource(if (position == 1) R.drawable.ic_line_selected else R.drawable.ic_line)
        indicator3.setImageResource(if (position == 2) R.drawable.ic_line_selected else R.drawable.ic_line)
    }
    
    fun navigateToNext() {
        val currentItem = viewPager.currentItem
        if (currentItem < 2) {
            viewPager.currentItem = currentItem + 1
        }
    }
    
    fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}
