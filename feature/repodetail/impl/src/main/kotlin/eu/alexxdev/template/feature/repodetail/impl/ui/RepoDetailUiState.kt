package eu.alexxdev.template.feature.repodetail.impl.ui

import eu.alexxdev.template.feature.repodetail.impl.domain.RepoDetail

sealed interface RepoDetailUiState {

    data object Loading : RepoDetailUiState

    data class Content(
        val repo: RepoDetail,
    ) : RepoDetailUiState

    data object Error : RepoDetailUiState
}

sealed interface RepoDetailEvent {

    sealed interface Snackbar : RepoDetailEvent {

        data class Confirm(
            val value: String,
        ) : Snackbar

        data object StopClicking : Snackbar
    }
}
