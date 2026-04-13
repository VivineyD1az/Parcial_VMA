package com.example.unitconverter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class ConverterPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> ConverterFragment.newInstance(ConverterType.LENGTH)
            1 -> ConverterFragment.newInstance(ConverterType.MASS)
            2 -> ConverterFragment.newInstance(ConverterType.WEIGHT)
            else -> ConverterFragment.newInstance(ConverterType.LENGTH)
        }
    }
}
