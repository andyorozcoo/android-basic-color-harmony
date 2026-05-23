package com.moviles.android_basic_color_harmony

import android.content.Context
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.color.DynamicColors
import com.google.android.material.color.HarmonizedColorAttributes
import com.google.android.material.color.HarmonizedColors
import com.google.android.material.color.HarmonizedColorsOptions

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupTransitCards()
    }

    private fun setupTransitCards() {
        val harmonizedContext = createHarmonizedContext()
        val transitItems = listOf(
            TransitInfo("53", "Irvine", TransitMode.BUS),
            TransitInfo("153", "Brea", TransitMode.BUS),
            TransitInfo("Orange County Line", "Oceanside", TransitMode.TRAIN),
            TransitInfo("Pacific Surfliner", "San Diego", TransitMode.TRAIN)
        )

        val recyclerView: RecyclerView = findViewById(R.id.transitRecyclerView)
        recyclerView.layoutManager =
            LinearLayoutManager(harmonizedContext, RecyclerView.HORIZONTAL, false)
        recyclerView.adapter = TransitCardAdapter(transitItems, harmonizedContext)
    }

    private fun createHarmonizedContext(): Context {
        val dynamicColorsContext = DynamicColors.wrapContextIfAvailable(this)
        val harmonizedColorAttributes = HarmonizedColorAttributes.create(
            intArrayOf(
                R.attr.colorCustom1,
                R.attr.colorOnCustom1,
                R.attr.colorCustom1Container,
                R.attr.colorOnCustom1Container,
                R.attr.colorCustom2,
                R.attr.colorOnCustom2,
                R.attr.colorCustom2Container,
                R.attr.colorOnCustom2Container
            ),
            R.style.AppTheme_Overlay
        )
        val harmonizedOptions = HarmonizedColorsOptions.Builder()
            .setColorAttributes(harmonizedColorAttributes)
            .build()

        return HarmonizedColors.wrapContextIfAvailable(dynamicColorsContext, harmonizedOptions)
    }
}
