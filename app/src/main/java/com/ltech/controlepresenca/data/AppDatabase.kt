package com.ltech.controlepresenca.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.ltech.controlepresenca.model.Funcionario
import com.ltech.controlepresenca.model.Presenca

@Database(entities = [Funcionario::class, Presenca::class], version = 2)
abstract class AppDatabase : RoomDatabase() {

    abstract fun funcionarioDao(): FuncionarioDao
    abstract fun presencaDao(): PresencaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "controle_presenca_db"
                )
                    .fallbackToDestructiveMigration() // <-- ISSO EVITA O CRASH
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
