package eu.alexxdev.template.feature.repolist.impl

import app.cash.turbine.test
import eu.alexxdev.template.core.testing.MainDispatcherRule
import eu.alexxdev.template.feature.repolist.impl.domain.ObserveReposByStarsUseCase
import eu.alexxdev.template.feature.repolist.impl.ui.RepoListIntent
import eu.alexxdev.template.feature.repolist.impl.ui.RepoListState
import eu.alexxdev.template.feature.repolist.impl.ui.RepoListViewModel
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class RepoListViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val lessStarred = repoSummary(id = 1, stars = 10)
    private val moreStarred = repoSummary(id = 2, stars = 500)

    private fun viewModel(repository: FakeRepoListRepository) =
        RepoListViewModel(ObserveReposByStarsUseCase(repository), repository)

    @Test
    fun `loads repositories on start, most starred first`() = runTest {
        val repository = FakeRepoListRepository().apply {
            remote = listOf(lessStarred, moreStarred)
        }

        viewModel(repository).state.test {
            val expectedState = RepoListState(
                repos = listOf(moreStarred, lessStarred)
            )
            val actualState = awaitItem()

            assertEquals(expectedState, actualState)
        }
    }

    @Test
    fun `failed refresh keeps cached repositories and reports the error once`() = runTest {
        val repository = FakeRepoListRepository(
            cached = listOf(lessStarred),
        ).apply {
            failRefresh = true
        }

        val viewModel = viewModel(repository)

        viewModel.state.test {
            val expectedErrorState = RepoListState(
                repos = listOf(lessStarred),
                refreshFailed = true,
            )
            val actualStateOne = awaitItem()
            assertEquals(expectedErrorState, actualStateOne)

            viewModel.onIntent(RepoListIntent.ErrorShown)

            val expectedState = RepoListState(
                repos = listOf(lessStarred),
            )
            val actualState = awaitItem()
            assertEquals(expectedState, actualState)
        }
    }

    @Test
    fun `refresh intent replaces the list with the latest repositories`() = runTest {
        val repository = FakeRepoListRepository(cached = listOf(lessStarred))
        val viewModel = viewModel(repository)

        viewModel.state.test {
            val expectedCachedState = RepoListState(
                repos = listOf(lessStarred)
            )
            val actualCachedState = awaitItem()
            assertEquals(expectedCachedState, actualCachedState)

            repository.remote = listOf(moreStarred)
            viewModel.onIntent(RepoListIntent.Refresh)

            val expectedRefreshedState = RepoListState(
                repos = listOf(moreStarred),
            )
            val actualRefreshedState = expectMostRecentItem()
            assertEquals(expectedRefreshedState, actualRefreshedState)
        }
    }
}
