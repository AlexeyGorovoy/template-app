package eu.alexxdev.template.feature.repodetail.impl.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import eu.alexxdev.template.feature.repodetail.api.RepoDetailKey
import eu.alexxdev.template.feature.repodetail.impl.domain.RepoDetailRepository
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import timber.log.Timber


@HiltViewModel(assistedFactory = RepoDetailViewModel.Factory::class)
class RepoDetailViewModel @AssistedInject constructor(
    @Assisted private val key: RepoDetailKey,
    private val repository: RepoDetailRepository,
) : ViewModel() {

    val uiState: StateFlow<RepoDetailUiState>
        field = MutableStateFlow<RepoDetailUiState>(RepoDetailUiState.Loading)

    init {
        load()
    }

    fun retry() = load()

    private fun load() {
        uiState.value = RepoDetailUiState.Loading
        viewModelScope.launch {
            uiState.value = try {
                RepoDetailUiState.Content(repository.getRepo(key.owner, key.name))
            } catch (e: Exception) {
                ensureActive()  // rethrows CancellationException if this coroutine is cancelled
                onLoadFailed(e)
            }
        }
    }

    private fun onLoadFailed(cause: Exception): RepoDetailUiState {
        Timber.w(cause, "Loading %s/%s failed", key.owner, key.name)
        return RepoDetailUiState.Error
    }

    @AssistedFactory
    interface Factory {
        fun create(@Assisted key: RepoDetailKey): RepoDetailViewModel
    }
}
