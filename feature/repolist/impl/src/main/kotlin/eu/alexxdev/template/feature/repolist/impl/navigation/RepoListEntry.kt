package eu.alexxdev.template.feature.repolist.impl.navigation

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import eu.alexxdev.template.feature.repolist.api.RepoListKey
import eu.alexxdev.template.feature.repolist.impl.ui.RepoListScreen
import eu.alexxdev.template.feature.repolist.impl.ui.RepoListViewModel


fun EntryProviderScope<NavKey>.repoListEntry(
    onRepoClick: (owner: String, name: String) -> Unit,
) {
    entry<RepoListKey> { key ->
        val viewModel = hiltViewModel<RepoListViewModel, RepoListViewModel.Factory> { factory ->
            factory.create(key)
        }
        RepoListScreen(
            viewModel = viewModel,
            onRepoClick = onRepoClick,
        )
    }
}
