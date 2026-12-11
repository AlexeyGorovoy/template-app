package eu.alexxdev.template.feature.repodetail.impl.domain

interface RepoDetailRepository {

    suspend fun getRepo(owner: String, name: String): RepoDetail

}
