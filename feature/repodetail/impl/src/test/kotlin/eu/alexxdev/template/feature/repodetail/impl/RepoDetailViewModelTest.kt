package eu.alexxdev.template.feature.repodetail.impl

import app.cash.turbine.test
import eu.alexxdev.template.core.testing.MainDispatcherRule
import eu.alexxdev.template.feature.repodetail.api.RepoDetailKey
import eu.alexxdev.template.feature.repodetail.impl.domain.RepoDetail
import eu.alexxdev.template.feature.repodetail.impl.domain.RepoDetailRepository
import eu.alexxdev.template.feature.repodetail.impl.ui.RepoDetailEvent
import eu.alexxdev.template.feature.repodetail.impl.ui.RepoDetailUiState
import eu.alexxdev.template.feature.repodetail.impl.ui.RepoDetailViewModel
import java.io.IOException
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class RepoDetailViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeRepoDetailRepository()

    private fun viewModel() = RepoDetailViewModel(
        key = RepoDetailKey(
            owner = "android",
            name = "nowinandroid",
        ),
        repository = repository,
    )

    @Test
    fun `shows the repository named by the route key`() = runTest {
        viewModel().uiState.test {
            val expected = RepoDetailUiState.Content(
                repoDetail("android", "nowinandroid")
            )
            val actual = awaitItem()

            assertEquals(expected, actual)
        }
    }

    @Test
    fun `shows an error when loading fails, and content after a successful retry`() = runTest {
        // first we're failing on purpose
        repository.fail = true
        val viewModel = viewModel()

        viewModel.uiState.test {

            val expectedError = RepoDetailUiState.Error
            val actualStateOne = awaitItem()

            assertEquals(expectedError, actualStateOne)

            // allowing retry to succeed
            repository.fail = false
            viewModel.retry()

            val expectedStateTwo = RepoDetailUiState.Content(
                repoDetail("android", "nowinandroid"),
            )
            val actualState = expectMostRecentItem()

            assertEquals(expectedStateTwo, actualState)
        }
    }

    @Test
    fun `confirms language three times then asks to stop`() = runTest {
        val viewModel = viewModel()
        val language = "Kotlin"
        viewModel.events.test {
            repeat(3) {
                viewModel.onLanguageClicked(language)
                val expectedEvent = RepoDetailEvent.Snackbar.Confirm(language)
                val actualEvent = awaitItem()
                assertEquals(expectedEvent, actualEvent)
            }

            viewModel.onLanguageClicked(language)
            val expectedEvent = RepoDetailEvent.Snackbar.StopClicking
            val actualEvent = awaitItem()
            assertEquals(expectedEvent, actualEvent)
        }
    }
}

private class FakeRepoDetailRepository : RepoDetailRepository {
    var fail: Boolean = false

    override suspend fun getRepo(
        owner: String,
        name: String,
    ): RepoDetail {
        if (fail) throw IOException("No connection")

        return repoDetail(owner, name)
    }
}

private fun repoDetail(
    owner: String,
    name: String,
) = RepoDetail(
    owner = owner,
    name = name,
    description = "A sample repository",
    stars = 100,
    forks = 10,
    openIssues = 1,
    language = "Kotlin",
    avatarUrl = "",
)
