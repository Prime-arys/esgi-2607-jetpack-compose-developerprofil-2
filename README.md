# Profil Développeur (v2)

## Description
Cette application affiche une fiche de profil pour un(e) développeur/euse.  
Elle présente les informations d'un développeur (nom, rôle, description), ses compétences techniques, ses projets/expériences et ses coordonnées.

## Composants Compose utilisés
- **Text** : titres, descriptions et informations textuelles.
- **Button** : action principale de contact.
- **Icon** : icône des projets.
- **Image** : utilisé pour l'avatar dans le header.
- **Card** : Pour regrouper les informations du Header et des Projets.
- **Surface** : Pour les badges de compétences (TagItem) et le fond de l'avatar.
- **OutlinedTextField** : Pour afficher la description.
- **Spacer** : gestion des espacements entre les éléments.

## Layouts utilisés
- **Column** : structurer l'écran verticalement.
- **Row** : aligner horizontalement l'avatar et le texte dans le Header, ainsi que l'icône et le texte dans les ProjectCards.
- **Box/Surface** : zones visuelles pour l'avatar et les badges.
- **Scaffold** : structure de l'écran principal.

## Listes modernes (Lazy Layouts)
- **LazyColumn** : Utilisé pour le contenu principal de l'écran.
- **LazyRow** : Utilisé dans `TagElement.kt` pour afficher la liste des compétences horizontalement.


## Thème (MD3)
- **Thème Clair / Sombre** : configuration via `DeveloperProfileTheme` qui utilise `darkTheme` pour le mode (sombre/claire) (utiliser `dynamicColorScheme` (monet) pour Android 12+)
- **Couleurs** : Utilisation de `primaryContainer` pour les compétences, et `surfaceVariant` pour les cartes de projets pour une meilleure distinction visuelle.

## Captures d'écran
![capture](capture.png)

## Questions de cours
**Quelles notions du chapitre Compose UI avez-vous réutilisées dans cette application ?**
- composants fondamentaux (`Text`, `Card`, `Icon`), 
- les layouts de base (`Column`, `Row`), 
- la gestion des listes avec `LazyColumn` et `LazyRow`, 
- l'application d'un thème Material 3 (Couleurs, Typographie, Formes), 
- l'utilisation de `Modifiers` pour le positionnement et le style.
