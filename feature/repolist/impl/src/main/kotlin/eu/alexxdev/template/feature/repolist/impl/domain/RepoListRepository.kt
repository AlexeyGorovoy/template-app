package eu.alexxdev.template.feature.repolist.impl.domain

import kotlinx.coroutines.flow.Flow

interface RepoListRepository {

    fun observeRepos(): Flow<List<RepoSummary>>

    suspend fun refresh(query: String)

}
