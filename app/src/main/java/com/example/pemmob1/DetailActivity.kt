package com.example.pemmob1

import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MenuItem
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.Toolbar // Import Toolbar

class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_ITEM = "extra_item"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val toolbar: Toolbar = findViewById(R.id.toolbar_detail)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)


        val item = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra(EXTRA_ITEM, CulinaryItem::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(EXTRA_ITEM)
        }

        if (item != null) {
            // Atur judul Toolbar dengan nama item ---
            supportActionBar?.title = item.name


            val ivDetailImage: ImageView = findViewById(R.id.iv_detail_image)
            val tvDetailName: TextView = findViewById(R.id.tv_detail_name)
            val tvDetailRating: TextView = findViewById(R.id.tv_detail_rating)
            val tvDetailPrice: TextView = findViewById(R.id.tv_detail_price)
            val tvDetailDescription: TextView = findViewById(R.id.tv_detail_description)

            ivDetailImage.setImageResource(item.imageResId)
            tvDetailName.text = item.name
            tvDetailRating.text = "⭐ ${item.rating}"
            tvDetailPrice.text = "Harga: ${item.price}"
            tvDetailDescription.text = item.description
        }
    }

    // untuk menangani klik pada panah kembali ---
    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}