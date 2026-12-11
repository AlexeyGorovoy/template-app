package eu.alexxdev.template.core.database

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): TemplateDatabase =
        Room.databaseBuilder<TemplateDatabase>(context, "template.db")
            .setDriver(BundledSQLiteDriver())
            .build()

    @Provides
    fun provideRepoDao(database: TemplateDatabase): RepoDao = database.repoDao()
}
