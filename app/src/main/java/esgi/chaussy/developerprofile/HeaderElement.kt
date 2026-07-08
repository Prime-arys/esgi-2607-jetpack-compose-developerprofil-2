package esgi.chaussy.developerprofile

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import esgi.chaussy.developerprofile.ui.theme.DeveloperProfileTheme


@Composable
fun ProfileHeaderText(name: String, role: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = name,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = role,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun ProfileHeaderImage(image: Painter, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier
            .size(80.dp)
            .clip(CircleShape),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Box(contentAlignment = Alignment.Center) {
            Image(
                //imageVector = Icons.Default.AccountCircle, // utilisation d'une icon par défaut
                painter = image,
                contentDescription = "Profile Picture",
                modifier = Modifier.size(64.dp),
                colorFilter = ColorFilter.tint(
                    MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

@Composable
fun Header(name: String, role: String, image: Painter, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ProfileHeaderImage(image = image)
            ProfileHeaderText(name = name, role = role)
        }
    }
}

@Preview
@Composable
fun HeaderElementPreview() {
    DeveloperProfileTheme(darkTheme = false) {
        Header(
            name = "John Doe",
            role = "Android Developer",
            image = rememberVectorPainter(Icons.Default.AccountCircle)
        )
    }
}

@Preview
@Composable
fun HeaderElementPreview2() {
    DeveloperProfileTheme(darkTheme = true) {
        Header(
            name = "John Doe",
            role = "Android Developer",
            image = rememberVectorPainter(Icons.Default.AccountCircle)
        )
    }
}




