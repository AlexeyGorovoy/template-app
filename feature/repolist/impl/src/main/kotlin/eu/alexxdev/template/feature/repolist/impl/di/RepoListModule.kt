package eu.alexxdev.template.feature.repolist.impl.di

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import eu.alexxdev.template.feature.repolist.impl.data.RepoListRepositoryImpl
import eu.alexxdev.template.feature.repolist.impl.data.RepoSearchService
import eu.alexxdev.template.feature.repolist.impl.domain.RepoListRepository
import javax.inject.Singleton
import retrofit2.Retrofit
import retrofit2.create

@Module
@InstallIn(SingletonComponent::class)
internal abstract class RepoListModule {

    @Binds
    abstract fun bindRepoListRepository(impl: RepoListRepositoryImpl): RepoListRepository

    companion object {
        @Provides
        @Singleton
        fun provideRepoSearchService(retrofit: Retrofit): RepoSearchService = retrofit.create()
    }
}
