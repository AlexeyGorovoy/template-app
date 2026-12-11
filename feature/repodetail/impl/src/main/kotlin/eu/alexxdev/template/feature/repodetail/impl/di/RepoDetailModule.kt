package eu.alexxdev.template.feature.repodetail.impl.di

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import eu.alexxdev.template.feature.repodetail.impl.data.RepoDetailRepositoryImpl
import eu.alexxdev.template.feature.repodetail.impl.data.RepoDetailService
import eu.alexxdev.template.feature.repodetail.impl.domain.RepoDetailRepository
import javax.inject.Singleton
import retrofit2.Retrofit
import retrofit2.create

@Module
@InstallIn(SingletonComponent::class)
internal abstract class RepoDetailModule {

    @Binds
    abstract fun bindRepoDetailRepository(impl: RepoDetailRepositoryImpl): RepoDetailRepository

    companion object {
        @Provides
        @Singleton
        fun provideRepoDetailService(retrofit: Retrofit): RepoDetailService = retrofit.create()
    }
}
