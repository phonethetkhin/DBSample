package com.aal.dbsample.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tbl_genre")
data class GenreEntity(

    @ColumnInfo("genre_name")
    val genreName: String,

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo("genre_id")
    val genreId: Int = 0,
)
