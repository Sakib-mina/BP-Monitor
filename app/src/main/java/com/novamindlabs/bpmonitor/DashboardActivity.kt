package com.novamindlabs.bpmonitor

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.novamindlabs.bpmonitor.databinding.ActivityDashboardBinding
import androidx.core.graphics.toColorInt
import androidx.core.view.isGone

@Suppress("DEPRECATION")
class DashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDashboardBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupLogic()
        clickLister()
    }

    private fun clickLister() {
        binding.apply {
            btnSettings.setOnClickListener {
                startActivity(Intent(this@DashboardActivity, SettingsActivity::class.java))
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            }
        }
    }

    private fun setupLogic() {
        binding.btnCalculate.setOnClickListener {
            val ageStr = binding.etAge.text.toString()
            val sysStr = binding.etSystolic.text.toString()
            val diaStr = binding.etDiastolic.text.toString()

            if (ageStr.isEmpty() || sysStr.isEmpty() || diaStr.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                calculateAndShowResult(sysStr.toInt(), diaStr.toInt())
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun calculateAndShowResult(sys: Int, dia: Int) {

        binding.tvResultValue.text = "$sys / $dia mmHg"

        when {
            sys < 90 || dia < 60 -> {
                binding.tvResultStatus.text = "Low BP"
                binding.tvResultStatus.setTextColor("#118AB2".toColorInt())
                binding.resultCard.setCardBackgroundColor("#F0F8FF".toColorInt())
            }
            sys in 90..120 && dia in 60..80 -> {
                binding.tvResultStatus.text = "Normal"
                binding.tvResultStatus.setTextColor("#06D6A0".toColorInt())
                binding.resultCard.setCardBackgroundColor("#F0FFF0".toColorInt())
            }
            sys in 121..139 || dia in 81..89 -> {
                binding.tvResultStatus.text = "Elevated"
                binding.tvResultStatus.setTextColor("#FFD166".toColorInt())
                binding.resultCard.setCardBackgroundColor("#FFFDF5".toColorInt())
            }
            else -> {
                binding.tvResultStatus.text = "High BP\n(Hypertension)"
                binding.tvResultStatus.setTextColor("#EF476F".toColorInt())
                binding.resultCard.setCardBackgroundColor("#FFF0F0".toColorInt())
            }
        }

        if (binding.resultCard.isGone) {
            val slideIn = AnimationUtils.loadAnimation(this, android.R.anim.slide_in_left)
            binding.resultCard.startAnimation(slideIn)
            binding.resultCard.visibility = View.VISIBLE
        }
    }
}