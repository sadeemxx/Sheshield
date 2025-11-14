package com.example.sheshield

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.button.MaterialButton

class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var dotHolder: LinearLayout
    private lateinit var btnNext: MaterialButton
    private lateinit var btnSkip: TextView

    private val pages = listOf(
        OnboardPage("Stay Safe with Real-Time SOS",
            "Instantly alert your guardians and emergency contacts with our one-tap SOS system. Your safety is just a button press away.",
            R.drawable.ic_shield_white),
        OnboardPage("Real-Time Location Tracking",
            "Share your live location with trusted contacts so they can assist you in emergencies.",
            R.drawable.ic_location),
        OnboardPage("AI-Powered Danger Detection",
            "Our smart system monitors patterns and alerts you instantly if it detects any unusual activity.",
            R.drawable.ic_ai)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        viewPager = findViewById(R.id.viewPager)
        dotHolder = findViewById(R.id.dot_holder)
        btnNext = findViewById(R.id.btn_next)
        btnSkip = findViewById(R.id.btn_skip)

        val adapter = OnboardingAdapter(pages)
        viewPager.adapter = adapter

        setupDots()
        setCurrentDot(0)

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                setCurrentDot(position)
                if (position == pages.size - 1) {
                    btnNext.text = "Get Started"
                } else {
                    btnNext.text = "Next"
                }
            }
        })

        btnNext.setOnClickListener {
            val next = viewPager.currentItem + 1
            if (next < pages.size) viewPager.currentItem = next
            else {
                // finished onboarding -> move to main
                finishOnboarding()
            }
        }

        btnSkip.setOnClickListener {
            finishOnboarding()
        }
    }

    private fun setupDots() {
        dotHolder.removeAllViews()
        for (i in pages.indices) {
            val dot = View(this)
            val params = LinearLayout.LayoutParams(
                resources.getDimensionPixelSize(R.dimen.icon_size) / 12,
                resources.getDimensionPixelSize(R.dimen.icon_size) / 12
            )
            params.marginStart = 8
            params.marginEnd = 8
            dot.layoutParams = params
            dot.setBackgroundResource(if (i == 0) R.drawable.dot_active_bg else R.drawable.dot_circle_inactive)
            dotHolder.addView(dot)
        }
    }

    private fun setCurrentDot(index: Int) {
        for (i in 0 until dotHolder.childCount) {
            val child = dotHolder.getChildAt(i)
            child.setBackgroundResource(if (i == index) R.drawable.dot_active_bg else R.drawable.dot_circle_inactive)
        }
    }

    private fun finishOnboarding() {
        // TODO: start Main Activity or store preference that onboarding is completed
        finish()
    }
}
