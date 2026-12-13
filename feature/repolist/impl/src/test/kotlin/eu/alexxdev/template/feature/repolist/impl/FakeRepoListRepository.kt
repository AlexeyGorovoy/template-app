package eu.alexxdev.template.feature.repolist.impl

import eu.alexxdev.template.feature.repolist.impl.domain.RepoListRepository
import eu.alexxdev.template.feature.repolist.impl.domain.RepoSummary
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class FakeRepoListRepository(
    cached: List<RepoSummary> = emptyList(),
) : RepoListRepository {

    private val cache = MutableStateFlow(cached)

    var remote: List<RepoSummary> = cached

    var failRefresh: Boolean = false

    val refreshedQueries = mutableListOf<String>()

    override fun observeRepos(): Flow<List<RepoSummary>> = cache

    override suspend fun refresh(query: String) {
        refreshedQueries += query
        if (failRefresh) throw IOException("No connection")

        cache.value = remote
    }
}

fun repoSummary(id: Long, stars: Int) = RepoSummary(
    id = id,
    owner = "owner$id",
    name = "repo$id",
    description = null,
    stars = stars,
    avatarUrl = "",
)
