package com.aal.dbsample.ui.screen

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.RecyclerView
import com.aal.dbsample.R
import com.aal.dbsample.local.db.GenreDatabase
import com.aal.dbsample.local.entity.GenreEntity
import com.aal.dbsample.ui.adapter.GenreAdapter
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    lateinit var etGenre: EditText
    lateinit var btAddGenre: Button
    lateinit var rvGenre: RecyclerView
    lateinit var genreDatabase: GenreDatabase
    lateinit var genreAdapter: GenreAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        etGenre = findViewById(R.id.etGenre)
        btAddGenre = findViewById(R.id.btAddGenre)
        rvGenre = findViewById(R.id.rvGenre)
        genreDatabase = GenreDatabase.getDatabase(this)

        val actionBar = supportActionBar
        actionBar?.title = "Edit Student"



        btAddGenre.setOnClickListener {
            addGenreClick()
        }

    }

    override fun onResume() {
        super.onResume()
        lifecycleScope.launch {
            genreAdapter = GenreAdapter(
                genreList = genreDatabase.genreDao().getAllGenres().toCollection(ArrayList()),
                onEdit = { genreId, genreName ->
                    Intent(this@MainActivity, UpdateActivity::class.java).apply {
                        putExtra("genreId", genreId)
                        putExtra("genreName", genreName)
                        startActivity(this)
                    }
                },
                onDelete = { genreId, genreName ->
                    showDeleteGenreDialog(genreId = genreId, genreName)

                }
            )
            rvGenre.addItemDecoration(
                DividerItemDecoration(
                    this@MainActivity,
                    RecyclerView.VERTICAL
                )
            )

            rvGenre.adapter = genreAdapter
            updateList()
        }
    }

    suspend fun addGenre() {
        val rowCount =
            genreDatabase.genreDao().insertGenre(GenreEntity(genreName = etGenre.text.toString()))

        if (rowCount >= 0) {
            Toast.makeText(this, "Genre Added Successfully", Toast.LENGTH_SHORT).show()
            updateList()
            etGenre.setText("")
        } else {
            Toast.makeText(this, "Genre Not added, something went wrong", Toast.LENGTH_SHORT).show()
        }


    }

    suspend fun updateList() {
        genreAdapter.submitList(
            genreList = genreDatabase.genreDao().getAllGenres().toCollection(
                ArrayList()
            )
        )
        genreAdapter.notifyDataSetChanged()
    }

    private fun showDeleteGenreDialog(genreId: Int, genreName: String) {
        AlertDialog.Builder(this@MainActivity)
            .setTitle("Warning")
            .setMessage("Are you sure you want to delete $genreName?")
            .setPositiveButton("OK") { _, _ ->
                // Call your delete function here

                lifecycleScope.launch {
                    val rowCount = genreDatabase.genreDao().deleteGenre(genreId)

                    if (rowCount > 0) {
                        Toast.makeText(
                            this@MainActivity,
                            "Genre Deleted Successfully",
                            Toast.LENGTH_SHORT
                        )
                            .show()
                        updateList()
                    } else {
                        Toast.makeText(
                            this@MainActivity,
                            "Genre Not deleted, something went wrong",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    fun addGenreClick() = lifecycleScope.launch {
        val genreList = genreDatabase.genreDao().getAllGenres()
        val isContainName =
            genreList.any {
                it.genreName.lowercase() == etGenre.text.toString().lowercase()
            }
        if (isContainName) {
            Toast.makeText(this@MainActivity, "This genre is already added", Toast.LENGTH_SHORT)
                .show()
        } else {
            addGenre()
        }
    }

}