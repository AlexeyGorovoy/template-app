package eu.alexxdev.template.feature.repolist.impl.data

import retrofit2.http.GET
import retrofit2.http.Query

interface RepoSearchService {

    @GET("search/repositories")
    suspend fun searchRepositories(
        @Query("q") query: String,
    ): RepoSearchResponseDto

}
