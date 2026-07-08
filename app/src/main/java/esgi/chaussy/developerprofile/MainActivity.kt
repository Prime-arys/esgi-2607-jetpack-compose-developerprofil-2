package esgi.chaussy.developerprofile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import esgi.chaussy.developerprofile.ui.theme.DeveloperProfileTheme

/**
 * Modèle de données avec les informations de profil d'un dev
 */
data class Developer(
    val name: String,
    val role: String,
    val description: String,
    val skills: List<String>,
    val projects: List<Project>,
    val contact: String,
    val isAvailable: Boolean,
    val picture: Painter
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DeveloperProfileTheme {
                DeveloperProfileScreen(
                        developer = Developer(
                            name = "Jean Dupont",
                            role = "Développeur Android Senior",
                            description = "Passionné par l'écosystème mobile et le Clean Code.",
                            skills = listOf("Kotlin", "Jetpack Compose", "Coroutines", "Dagger Hilt"),
                            projects = listOf(
                                Project("App E-commerce", "Refonte complète de l'application mobile.", listOf("Compose", "MVI")),
                                Project("Lib Networking", "Bibliothèque interne pour les appels API.", listOf("Kotlin Multiplatform"))
                            ),
                            contact = "jean.dupont@email.com",
                            isAvailable = true,
                            picture = rememberVectorPainter(Icons.Default.AccountCircle)
                        )
                )
            }
        }
    }
}

@Composable
fun DeveloperProfileScreen(developer: Developer, modifier: Modifier = Modifier) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .fillMaxSize()
        ) {
            item {
                Header(
                    name = developer.name,
                    role = developer.role,
                    image = developer.picture,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            }

            item {
                OutlinedTextField(
                    value = developer.description,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("À propos") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                )
            }

            item {
                Text(
                    text = "Compétences",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                TagList(
                    labels = developer.skills,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp) // Height for skills list
                        .padding(bottom = 16.dp)
                )
            }

            item {
                Text(
                    text = "Expériences & Projets",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            items(developer.projects) { project ->
                ProjectCard(project = project)
            }

            item {
                SecondaryInfo(
                    contact = developer.contact,
                    isAvailable = developer.isAvailable,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            }

            item {
                ActionSection(
                    onActionClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 32.dp)
                )
            }
        }
    }
}


@Composable
fun SecondaryInfo(contact: String, isAvailable: Boolean, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = "Contact : $contact",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(4.dp))

        val availabilityText = if (isAvailable) "Disponible pour de nouvelles opportunités" else "Actuellement en poste"
        Text(
            text = availabilityText,
            modifier = Modifier
                .padding(top = 8.dp)
                .clickable {}
                .semantics {
                    role = Role.Button
                    contentDescription = "Statut de disponibilité détaillé : $availabilityText"
                },
            color = if (isAvailable) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun ActionSection(onActionClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onActionClick,
        modifier = modifier
    ) {
        Text("Contacter le profil")
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreviewJunior() {
    DeveloperProfileTheme {
        DeveloperProfileScreen(
            developer = Developer(
                name = "Alice Martin",
                role = "Développeuse Android Junior",
                description = "Étudiante en fin de cycle, passionnée par le design d'interface.",
                skills = listOf("Kotlin", "Jetpack Compose", "UI/UX"),
                projects = listOf(
                    Project("Portfolio", "Application mobile présentant mes travaux.", listOf("Compose", "Material 3")),
                    Project("Calculatrice", "Outil simple avec historique.", listOf("Kotlin"))
                ),
                contact = "alice.martin@ecole.fr",
                isAvailable = true,
                picture = painterResource(id = android.R.drawable.ic_menu_gallery)
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreviewSenior() {
    DeveloperProfileTheme(darkTheme = true) {
        DeveloperProfileScreen(
            developer = Developer(
                name = "Bob Durand",
                role = "Lead Développeur Mobile",
                description = "Expert Android avec 10 ans d'expérience sur des applications à fort trafic.",
                skills = listOf("Java", "Kotlin Multiplatform", "CI/CD", "Xposed"),
                projects = listOf(
                    Project("Super App", "Application bancaire sécurisée.", listOf("Clean Architecture", "Security")),
                    Project("OS Custom", "Modification noyau pour usage spécifique.", listOf("C++", "JNI"))
                ),
                contact = "bob.durand@societe.com",
                isAvailable = false,
                picture = rememberVectorPainter(Icons.Default.AccountCircle)
            )
        )
    }
}
