package esgi.chaussy.developerprofile

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import esgi.chaussy.developerprofile.ui.theme.DeveloperProfileTheme

data class Project(
    val name: String,
    val description: String,
    val technologies: List<String>
)

@Composable
fun ProjectCard(project: Project, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Build,
                contentDescription = null,
                modifier = Modifier.size(32.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Column(modifier = Modifier.padding(start = 16.dp)) {
                Text(
                    text = project.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = project.description,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = project.technologies.joinToString(", "),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}

@Preview(name = "Light Mode", showBackground = true)
@Composable
fun ProjectCardPreview() {
    DeveloperProfileTheme {
        val project = Project(
            name = "My Awesome Project",
            description = "This is a description of my awesome project.",
            technologies = listOf("Kotlin", "Jetpack Compose", "Android")
        )
        ProjectCard(project = project, modifier = Modifier.padding(16.dp))
    }
}

@Preview(name = "Dark Mode", showBackground = true)
@Composable
fun ProjectCardDarkPreview() {
    DeveloperProfileTheme(darkTheme = true) {
        val project = Project(
            name = "My Awesome Project",
            description = "This is a description of my awesome project.",
            technologies = listOf("Kotlin", "Jetpack Compose", "Android")
        )
        ProjectCard(project = project, modifier = Modifier.padding(16.dp))
    }
}