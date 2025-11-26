package com.aal.dbsample.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.aal.dbsample.local.dao.GenreDao
import com.aal.dbsample.local.entity.GenreEntity

@Database(
    entities = [GenreEntity::class], version = 1
)


abstract class GenreDatabase : RoomDatabase() {

    abstract fun genreDao(): GenreDao

    companion object {
        @Volatile
        private var INSTANCE: GenreDatabase? = null

        fun getDatabase(context: Context): GenreDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    GenreDatabase::class.java,
                    "genre_db"
                ).build().also { genreDatabase ->
                    INSTANCE = genreDatabase
                }
            }
        }
    }
}