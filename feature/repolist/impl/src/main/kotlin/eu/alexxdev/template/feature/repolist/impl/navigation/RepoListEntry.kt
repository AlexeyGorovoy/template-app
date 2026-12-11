package eu.alexxdev.template.feature.repolist.impl.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import eu.alexxdev.template.feature.repolist.api.RepoListKey
import eu.alexxdev.template.feature.repolist.impl.ui.RepoListScreen


fun EntryProviderScope<NavKey>.repoListEntry(
    onRepoClick: (owner: String, name: String) -> Unit,
) {
    entry<RepoListKey> {
        RepoListScreen(onRepoClick = onRepoClick)
    }
}
