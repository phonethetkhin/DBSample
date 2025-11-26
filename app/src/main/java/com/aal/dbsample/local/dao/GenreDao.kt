package com.aal.dbsample.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.aal.dbsample.local.entity.GenreEntity

@Dao
interface GenreDao {

    @Insert
    suspend fun insertGenre(genreEntity: GenreEntity): Long

    @Query("UPDATE tbl_genre SET genre_name = :genreName WHERE genre_id = :genreId")
    suspend fun updateGenre(genreName: String, genreId: Int): Int

    @Query("DELETE FROM tbl_genre WHERE genre_id=:genreId")
    suspend fun deleteGenre(genreId: Int): Int

    @Query("SELECT * FROM tbl_genre")
    suspend fun getAllGenres(): List<GenreEntity>
}
