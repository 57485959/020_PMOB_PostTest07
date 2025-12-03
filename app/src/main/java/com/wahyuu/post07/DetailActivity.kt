package com.wahyuu.post07

import Book
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.wahyuu.post07.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_BOOK = "extra_book"
    }
    private lateinit var binding: ActivityDetailBinding

    @Suppress("DEPRECATION")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val book = intent.getSerializableExtra(EXTRA_BOOK) as? Book
        book?.let {
            binding.ivCoverDetail.load(it.cover) {
                crossfade(true)
                placeholder(android.R.drawable.ic_menu_report_image)
            }
            binding.tvDetailTitle.text = it.title
            binding.tvDetailOriTitle.text = it.originalTitle
            binding.tvDetailReleaseDate.text = "Released: ${it.releaseDate}"
            binding.tvdetailPages.text = "Pages: ${it.pages}"
            binding.tvDetailDesc.text = it.description
        }
    }
}