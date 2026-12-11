package eu.alexxdev.template.feature.repodetail.impl.data

import eu.alexxdev.template.feature.repodetail.impl.domain.RepoDetail

internal fun RepoDetailDto.toDomain() = RepoDetail(
    owner = owner.login,
    name = name,
    description = description,
    stars = stars,
    forks = forks,
    openIssues = openIssues,
    language = language,
    avatarUrl = owner.avatarUrl,
)