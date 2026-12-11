package eu.alexxdev.template.feature.repodetail.impl.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class RepoDetailDto(
    val name: String,
    val owner: OwnerDto,
    val description: String? = null,
    val language: String? = null,
    @SerialName("stargazers_count")
    val stars: Int,
    @SerialName("forks_count")
    val forks: Int,
    @SerialName("open_issues_count")
    val openIssues: Int,
)

@Serializable
data class OwnerDto(
    val login: String,
    @SerialName("avatar_url")
    val avatarUrl: String,
)
