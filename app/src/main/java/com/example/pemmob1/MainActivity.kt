package com.example.pemmob1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Panggil semua fungsi setup
        setupPopularFoodRecyclerView()
        setupFreshDrinksRecyclerView()
        setupTraditionalSnacksRecyclerView()
        setupBreakfastMenuRecyclerView()
        setupSweetDessertsRecyclerView()
    }

    private fun openDetailActivity(item: CulinaryItem) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra(DetailActivity.EXTRA_ITEM, item)
        startActivity(intent)
    }

    private fun setupPopularFoodRecyclerView() {
        val rvPopularFood: RecyclerView = findViewById(R.id.rv_popular_food)
        rvPopularFood.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        val popularFoodList = listOf(
            CulinaryItem("Nasi Goreng", 4.8, R.drawable.nasi_goreng, "Nasi goreng spesial dengan telur mata sapi, ayam suwir, dan acar segar.", "Rp 25.000"),
            CulinaryItem("Sate Ayam Madura", 4.7, R.drawable.sate_ayam, "Sate ayam dengan bumbu kacang khas Madura yang kental dan lezat.", "Rp 22.000"),
            CulinaryItem("Rendang Padang", 4.9, R.drawable.rendang, "Daging sapi empuk yang dimasak dengan bumbu rempah-rempah kaya rasa.", "Rp 30.000"),
            CulinaryItem("Bakso Urat Jumbo", 4.6, R.drawable.bakso, "Bakso urat ukuran jumbo disajikan dengan mie, bihun, dan kuah kaldu sapi asli.", "Rp 20.000"),
            CulinaryItem("Gado-Gado Siram", 4.5, R.drawable.gado_gado, "Sayuran segar direbus dan disiram dengan saus kacang yang gurih.", "Rp 18.000")
        )
        rvPopularFood.adapter = CulinaryAdapter(popularFoodList) { selectedItem ->
            openDetailActivity(selectedItem)
        }
    }

    private fun setupFreshDrinksRecyclerView() {
        val rvFreshDrinks: RecyclerView = findViewById(R.id.rv_fresh_drinks)
        rvFreshDrinks.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        val freshDrinkList = listOf(
            CulinaryItem("Es Teh Manis", 4.5, R.drawable.es_teh, "Teh segar disajikan dingin dengan tingkat kemanisan yang pas.", "Rp 5.000"),
            CulinaryItem("Jus Alpukat", 4.7, R.drawable.jus_alpukat, "Jus alpukat kental dengan tambahan susu coklat di atasnya.", "Rp 15.000"),
            CulinaryItem("Es Kelapa Muda", 4.8, R.drawable.es_kelapa, "Air kelapa muda asli dengan daging kelapa serut, disajikan dingin.", "Rp 12.000"),
            CulinaryItem("Kopi Susu Gula Aren", 4.6, R.drawable.kopi_susu, "Perpaduan kopi, susu segar, dan manisnya gula aren.", "Rp 18.000")
        )
        rvFreshDrinks.adapter = CulinaryAdapter(freshDrinkList) { selectedItem ->
            openDetailActivity(selectedItem)
        }
    }

    private fun setupTraditionalSnacksRecyclerView() {
        val rvSnacks: RecyclerView = findViewById(R.id.rv_traditional_snacks)
        rvSnacks.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        val snackList = listOf(
            CulinaryItem("Klepon", 4.7, R.drawable.klepon, "Kue bola-bola kenyal berisi gula merah cair dan dibalut parutan kelapa.", "Rp 5.000"),
            CulinaryItem("Pisang Goreng", 4.8, R.drawable.pisang_goreng, "Pisang yang digoreng dengan adonan tepung renyah, nikmat disantap hangat.", "Rp 7.000"),
            CulinaryItem("Risoles Ragout", 4.6, R.drawable.risoles, "Kulit lumpia berisi adonan ragout ayam dan sayuran yang creamy.", "Rp 8.000")
        )
        rvSnacks.adapter = CulinaryAdapter(snackList) { selectedItem ->
            openDetailActivity(selectedItem)
        }
    }

    private fun setupBreakfastMenuRecyclerView() {
        val rvBreakfast: RecyclerView = findViewById(R.id.rv_breakfast_menu)
        rvBreakfast.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        val breakfastList = listOf(
            CulinaryItem("Lontong Sayur", 4.8, R.drawable.lontong_sayur, "Lontong dengan kuah sayur labu siam, tahu, dan telur.", "Rp 15.000"),
            CulinaryItem("Bubur Ayam", 4.7, R.drawable.bubur_ayam, "Bubur nasi gurih dengan suwiran ayam, cakwe, dan bawang goreng.", "Rp 12.000"),
            CulinaryItem("Nasi Uduk", 4.8, R.drawable.nasi_uduk, "Nasi yang dimasak dengan santan, disajikan dengan bihun, tempe orek, dan telur balado.", "Rp 16.000")
        )
        rvBreakfast.adapter = CulinaryAdapter(breakfastList) { selectedItem ->
            openDetailActivity(selectedItem)
        }
    }

    private fun setupSweetDessertsRecyclerView() {
        val rvDesserts: RecyclerView = findViewById(R.id.rv_sweet_desserts)
        rvDesserts.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        val dessertList = listOf(
            CulinaryItem("Es Campur", 4.7, R.drawable.es_campur, "Campuran buah, cincau, dan kolang-kaling dengan es serut dan sirup manis.", "Rp 15.000"),
            CulinaryItem("Martabak Manis", 4.8, R.drawable.martabak_manis, "Adonan tebal dengan isian coklat, keju, dan kacang.", "Rp 35.000")
        )
        rvDesserts.adapter = CulinaryAdapter(dessertList) { selectedItem ->
            openDetailActivity(selectedItem)
        }
    }
}