package com.example.semana09_chucoy.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.semana09_chucoy.data.dao.InstructorDao
import com.example.semana09_chucoy.data.model.Instructor

@Database(entities = [Instructor::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun instructorDao(): InstructorDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: buildDatabase(context).also { INSTANCE = it }
            }

        private fun buildDatabase(context: Context) =
            Room.databaseBuilder(context.applicationContext,
                AppDatabase::class.java, "semana09_chucoy.db")
                .fallbackToDestructiveMigration() // para el laboratorio (no usar en producción sin pensar)
                .build()
    }
}
