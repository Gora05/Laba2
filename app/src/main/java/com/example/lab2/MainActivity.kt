package com.example.lab2

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var artworks: List<Artwork>
    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val imageView = findViewById<ImageView>(R.id.imageView)
        val textTitle = findViewById<TextView>(R.id.textTitle)
        val textAuthor = findViewById<TextView>(R.id.textAuthor)
        val buttonPrevious = findViewById<Button>(R.id.buttonPrevious)
        val buttonNext = findViewById<Button>(R.id.buttonNext)

        artworks = listOf(
            Artwork(
                R.drawable.art1,
                getString(R.string.art1_title),
                getString(R.string.art1_author),
                getString(R.string.art1_year)
            ),
            Artwork(
                R.drawable.art2,
                getString(R.string.art2_title),
                getString(R.string.art2_author),
                getString(R.string.art2_year)
            ),
            Artwork(
                R.drawable.art3,
                getString(R.string.art3_title),
                getString(R.string.art3_author),
                getString(R.string.art3_year)
            ),
            Artwork(
                R.drawable.art4,
                getString(R.string.art4_title),
                getString(R.string.art4_author),
                getString(R.string.art4_year)
            ),
            Artwork(
                R.drawable.art5,
                getString(R.string.art5_title),
                getString(R.string.art5_author),
                getString(R.string.art5_year)
            )
        )

        currentIndex = savedInstanceState?.getInt("index") ?: 0

        fun updateUI() {
            val artwork = artworks[currentIndex]
            imageView.setImageResource(artwork.imageResId)
            textTitle.text = artwork.title
            textAuthor.text = "${artwork.author} (${artwork.year})"

            buttonPrevious.isEnabled = currentIndex > 0
            buttonNext.isEnabled = currentIndex < artworks.lastIndex
        }

        buttonPrevious.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                updateUI()
            }
        }

        buttonNext.setOnClickListener {
            if (currentIndex < artworks.lastIndex) {
                currentIndex++
                updateUI()
            }
        }

        updateUI()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("index", currentIndex)
    }
}