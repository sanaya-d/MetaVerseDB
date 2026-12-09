package com.sanaya.metaversedb.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.sanaya.metaversedb.model.CharacterEntity
import com.sanaya.metaversedb.model.FavoriteEntity
import com.sanaya.metaversedb.model.TeamEntity
import com.sanaya.metaversedb.repository.CharacterDao
import com.sanaya.metaversedb.repository.FavoriteDao
import com.sanaya.metaversedb.repository.TeamDao

@Database(
    entities = [
        CharacterEntity::class,
        FavoriteEntity::class,
        TeamEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun characterDao(): CharacterDao

    abstract fun favoriteDao(): FavoriteDao

    abstract fun teamDao(): TeamDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: android.content.Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = androidx.room.Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "metaversedb"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}