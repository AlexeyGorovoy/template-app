package eu.alexxdev.template.feature.repodetail.impl.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import eu.alexxdev.template.core.designsystem.component.ErrorState
import eu.alexxdev.template.core.designsystem.component.LoadingState
import eu.alexxdev.template.core.designsystem.theme.TemplateAppTheme
import eu.alexxdev.template.feature.repodetail.impl.R
import eu.alexxdev.template.feature.repodetail.impl.domain.RepoDetail


@Composable
fun RepoDetailScreen(
    viewModel: RepoDetailViewModel,
    onBack: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    RepoDetailContent(
        uiState = uiState,
        onBack = onBack,
        onRetry = viewModel::retry,
    )
}

@Composable
fun RepoDetailContent(
    uiState: RepoDetailUiState,
    onBack: () -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.repodetail_title)) },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text(stringResource(R.string.repodetail_back)) }
                },
            )
        },
    ) { innerPadding ->
        val contentModifier = Modifier.padding(innerPadding)
        when (uiState) {
            RepoDetailUiState.Loading -> LoadingState(modifier = contentModifier)

            RepoDetailUiState.Error -> ErrorState(
                message = stringResource(R.string.repodetail_load_failed),
                onRetry = onRetry,
                modifier = contentModifier,
            )

            is RepoDetailUiState.Content -> RepoDetailBody(repo = uiState.repo, modifier = contentModifier)
        }
    }
}

@Composable
private fun RepoDetailBody(repo: RepoDetail, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AsyncImage(
                model = repo.avatarUrl,
                contentDescription = null,
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape),
            )
            Text(text = "${repo.owner}/${repo.name}", style = MaterialTheme.typography.headlineSmall)
        }
        Text(
            text = repo.description ?: stringResource(R.string.repodetail_no_description),
            style = MaterialTheme.typography.bodyLarge,
        )
        HorizontalDivider()
        StatRow(label = stringResource(R.string.repodetail_stars), value = repo.stars.toString())
        StatRow(label = stringResource(R.string.repodetail_forks), value = repo.forks.toString())
        StatRow(label = stringResource(R.string.repodetail_open_issues), value = repo.openIssues.toString())
        repo.language?.let { language ->
            StatRow(label = stringResource(R.string.repodetail_language), value = language)
        }
    }
}

@Composable
private fun StatRow(label: String, value: String, modifier: Modifier = Modifier) {
    Row(modifier = modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(text = label, style = MaterialTheme.typography.bodyLarge)
        Text(text = value, style = MaterialTheme.typography.titleMedium)
    }
}

@Preview(showBackground = true)
@Composable
private fun RepoDetailContentPreview() {
    TemplateAppTheme {
        RepoDetailContent(
            uiState = RepoDetailUiState.Content(
                RepoDetail(
                    owner = "android",
                    name = "nowinandroid",
                    description = "A fully functional Android app built entirely with Kotlin and Jetpack Compose",
                    stars = 18_000,
                    forks = 3_400,
                    openIssues = 120,
                    language = "Kotlin",
                    avatarUrl = "",
                ),
            ),
            onBack = {},
            onRetry = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RepoDetailContentErrorPreview() {
    TemplateAppTheme {
        RepoDetailContent(uiState = RepoDetailUiState.Error, onBack = {}, onRetry = {})
    }
}
