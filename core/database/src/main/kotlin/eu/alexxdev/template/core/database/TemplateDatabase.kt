package eu.alexxdev.template.core.database

import androidx.room3.Database
import androidx.room3.RoomDatabase

@Database(entities = [RepoEntity::class], version = 1, exportSchema = true)
abstract class TemplateDatabase : RoomDatabase() {
    abstract fun repoDao(): RepoDao
}
