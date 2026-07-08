package esgi.chaussy.developerprofile

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import esgi.chaussy.developerprofile.ui.theme.DeveloperProfileTheme

@Composable
fun TagList(labels: List<String>, modifier: Modifier = Modifier) {
    LazyRow(modifier = modifier.fillMaxWidth()) {
        items(labels) { label ->
            TagItem(label = label, modifier = Modifier.padding(end = 8.dp))
        }
    }
}

@Composable
fun TagItem(label: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.primaryContainer,
        shape = RoundedCornerShape(16.dp)
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}

// light and dark preview
@Preview(name = "Light Mode", showBackground = true)
@Composable
fun TagElementPreview() {
    DeveloperProfileTheme {
        val tags = listOf("Kotlin", "Jetpack Compose", "Android", "Material 3", "MVVM")
        TagList(
            labels = tags,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(name = "Dark Mode", showBackground = true)
@Composable
fun TagElementDarkPreview() {
    DeveloperProfileTheme(darkTheme = true) {
        val tags = listOf("Kotlin", "Jetpack Compose", "Android", "Material 3", "MVVM")
        TagList(
            labels = tags,
            modifier = Modifier.padding(16.dp)
        )
    }
}

