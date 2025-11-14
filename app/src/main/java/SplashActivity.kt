package com.example.sheshield

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.example.sheshield.databinding.LayoutSplashBinding

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: LayoutSplashBinding
    private val SPLASH_DELAY = 5000L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = LayoutSplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // animations
        val fade = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        val pulse = AnimationUtils.loadAnimation(this, R.anim.pulse_scale)

        binding.icShield.startAnimation(pulse)
        binding.appTitle.startAnimation(fade)
        binding.subTitle.startAnimation(fade)
        binding.footer.startAnimation(fade)
        binding.pagination.startAnimation(fade)

        // start onboarding after delay
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, OnboardingActivity::class.java))
            finish()
        }, SPLASH_DELAY)
    }
}

