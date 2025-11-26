package com.aal.dbsample.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.aal.dbsample.R
import com.aal.dbsample.local.entity.GenreEntity

class GenreAdapter(
    var genreList: ArrayList<GenreEntity>,
    val onEdit: (Int, String) -> Unit,
    val onDelete: (Int, String) -> Unit
) :
    RecyclerView.Adapter<GenreAdapter.GenreViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): GenreViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.list_item_genre, parent, false)
        return GenreViewHolder(v)
    }

    fun submitList(genreList: ArrayList<GenreEntity>) {
        this.genreList = genreList
    }

    override fun onBindViewHolder(
        holder: GenreViewHolder,
        position: Int
    ) {
        holder.tvGenreName.text = genreList[position].genreName

        holder.ivEdit.setOnClickListener {
            onEdit(
                genreList[position].genreId,
                genreList[position].genreName
            )
        }

        holder.ivDelete.setOnClickListener {
            onDelete(
                genreList[position].genreId,
                genreList[position].genreName
            )
        }

    }

    override fun getItemCount() = genreList.size

    class GenreViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val tvGenreName: TextView = v.findViewById(R.id.tvGenreName)
        val ivEdit: ImageView = v.findViewById(R.id.ivEdit)
        val ivDelete: ImageView = v.findViewById(R.id.ivDelete)
    }
}