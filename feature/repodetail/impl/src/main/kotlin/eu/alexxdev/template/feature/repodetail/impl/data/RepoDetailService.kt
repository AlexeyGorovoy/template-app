package eu.alexxdev.template.feature.repodetail.impl.data

import retrofit2.http.GET
import retrofit2.http.Path

interface RepoDetailService {

    @GET("repos/{owner}/{repo}")
    suspend fun getRepository(
        @Path("owner") owner: String,
        @Path("repo") repo: String,
    ): RepoDetailDto

}