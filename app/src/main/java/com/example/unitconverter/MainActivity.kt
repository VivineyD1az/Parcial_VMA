package com.example.unitconverter

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.example.unitconverter.databinding.ActivityMainBinding
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val userName = intent.getStringExtra("USER_NAME") ?: "Usuario"
        binding.tvWelcome.text = "Bienvenido, $userName 👋"

        val adapter = ConverterPagerAdapter(this)
        binding.viewPager.adapter = adapter

        // Disable swipe if preferred, or keep it enabled
        binding.viewPager.isUserInputEnabled = true

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "📏 LONGITUD"
                1 -> "⚖️ MASA"
                2 -> "🏋️ FUERZA"
                else -> ""
            }
        }.attach()
    }
}
