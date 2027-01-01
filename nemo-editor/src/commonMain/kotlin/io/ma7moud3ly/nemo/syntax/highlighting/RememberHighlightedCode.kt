package io.ma7moud3ly.nemo.syntax.highlighting

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.AnnotatedString
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

@Composable
internal fun rememberHighlightedCode(
    text: String,
    highlighter: SyntaxHighlighter
): AnnotatedString {
    var highlightedCode by remember(highlighter) {
        mutableStateOf(AnnotatedString(""))
    }

    LaunchedEffect(text, highlighter) {
        delay(HIGHLIGHT_DEBOUNCE_MILLIS)
        highlightedCode = withContext(Dispatchers.Default) {
            highlighter.highlight(text)
        }
    }

    return highlightedCode
}

private const val HIGHLIGHT_DEBOUNCE_MILLIS = 100L
