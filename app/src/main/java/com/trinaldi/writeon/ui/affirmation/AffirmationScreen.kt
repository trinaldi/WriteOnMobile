package com.trinaldi.writeon.ui.affirmation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.trinaldi.writeon.domain.model.Affirmation

@Composable
fun AffirmationScreen(
    affirmations: List<Affirmation>,
    modifier: Modifier = Modifier
) {
    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { affirmations.size }
    )

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            val affirmation = affirmations[page]

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "❝",
                    style = MaterialTheme.typography.displayMedium
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = affirmation.body,
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                if (!affirmation.author.isNullOrBlank()) {
                    Text(
                        text = "— ${affirmation.author}",
                        style = MaterialTheme.typography.bodyLarge,
                        fontStyle = FontStyle.Italic
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "${page + 1} / ${affirmations.size}",
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}