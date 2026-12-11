package eu.alexxdev.template.feature.repolist.impl.domain

import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/** Just an example, we obviously do not need it for this project. */
class ObserveReposByStarsUseCase @Inject constructor(
    private val repository: RepoListRepository,
) {
    operator fun invoke(): Flow<List<RepoSummary>> =
        repository.observeRepos().map { repos -> repos.sortedByDescending(RepoSummary::stars) }
}
