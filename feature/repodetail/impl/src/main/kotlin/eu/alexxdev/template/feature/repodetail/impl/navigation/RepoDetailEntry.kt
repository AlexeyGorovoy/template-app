package eu.alexxdev.template.feature.repodetail.impl.navigation

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import eu.alexxdev.template.feature.repodetail.api.RepoDetailKey
import eu.alexxdev.template.feature.repodetail.impl.ui.RepoDetailScreen
import eu.alexxdev.template.feature.repodetail.impl.ui.RepoDetailViewModel


fun EntryProviderScope<NavKey>.repoDetailEntry(
    onBack: () -> Unit,
) {
    entry<RepoDetailKey> { key ->
        val viewModel = hiltViewModel<RepoDetailViewModel, RepoDetailViewModel.Factory>(
            creationCallback = { factory -> factory.create(key) },
        )
        RepoDetailScreen(viewModel = viewModel, onBack = onBack)
    }
}
