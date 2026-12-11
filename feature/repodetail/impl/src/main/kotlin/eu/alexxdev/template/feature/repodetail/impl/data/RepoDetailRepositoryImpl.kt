package eu.alexxdev.template.feature.repodetail.impl.data

import eu.alexxdev.template.feature.repodetail.impl.domain.RepoDetail
import eu.alexxdev.template.feature.repodetail.impl.domain.RepoDetailRepository
import javax.inject.Inject

internal class RepoDetailRepositoryImpl @Inject constructor(
    private val service: RepoDetailService,
) : RepoDetailRepository {

    override suspend fun getRepo(owner: String, name: String): RepoDetail {
        return service.getRepository(owner, name).toDomain()
    }

}
