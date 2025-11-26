package com.aal.dbsample.ui.screen

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.aal.dbsample.R
import com.aal.dbsample.local.db.GenreDatabase
import kotlinx.coroutines.launch

class UpdateActivity : AppCompatActivity() {
    lateinit var etGenre: EditText
    lateinit var btUpdate: Button
    lateinit var genreDatabase: GenreDatabase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_update)

        etGenre = findViewById(R.id.etGenre)
        btUpdate = findViewById(R.id.btUpdate)
        genreDatabase = GenreDatabase.getDatabase(this)

        val genreId = intent.getIntExtra("genreId", 0)
        val genreName = intent.getStringExtra("genreName") ?: ""
        etGenre.setText(genreName)

        btUpdate.setOnClickListener {
            updateGenre(genreName = genreName, genreId = genreId)

        }
    }

    fun updateGenre(genreName: String, genreId: Int) = lifecycleScope.launch {
        if (etGenre.text.toString().lowercase() == genreName?.lowercase()) {
            Toast.makeText(this@UpdateActivity, "Cannot update same data", Toast.LENGTH_SHORT)
                .show()
        } else {
            val rowCount =
                genreDatabase.genreDao().updateGenre(
                    genreName = etGenre.text.toString(),
                    genreId = genreId
                )
            if (rowCount > 0) {
                Toast.makeText(
                    this@UpdateActivity,
                    "Genre Updated Successfully",
                    Toast.LENGTH_SHORT
                ).show()
                finish()
            } else {
                Toast.makeText(
                    this@UpdateActivity,
                    "Genre Not updated, something went wrong",
                    Toast.LENGTH_SHORT
                )
                    .show()
            }
        }
    }
}