package eu.alexxdev.template.feature.repolist.impl.data

import eu.alexxdev.template.core.common.dispatchers.AppDispatcher
import eu.alexxdev.template.core.common.dispatchers.Dispatcher
import eu.alexxdev.template.core.database.RepoDao
import eu.alexxdev.template.core.database.RepoEntity
import eu.alexxdev.template.feature.repolist.impl.domain.RepoListRepository
import eu.alexxdev.template.feature.repolist.impl.domain.RepoSummary
import javax.inject.Inject
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext


internal class RepoListRepositoryImpl @Inject constructor(
    private val service: RepoSearchService,
    private val repoDao: RepoDao,
    @Dispatcher(AppDispatcher.IO) private val ioDispatcher: CoroutineDispatcher,
) : RepoListRepository {

    override fun observeRepos(): Flow<List<RepoSummary>> {
        // TODO = this returns old cached values even if the query doesn't match
        //  - store query and fetch using it
        //  - decide how many recent queries to keep and when to evict them
        return repoDao
            .observeAll()
            .map { entities -> entities.map(RepoEntity::toDomain) }
    }

    override suspend fun refresh(
        query: String,
    ) = withContext(ioDispatcher) {
        val repos = service.searchRepositories(query).items
        repoDao.replaceAll(repos.map(RepoSummaryDto::toEntity))
    }
}
