# LAB-15-SQLite-et-Android-Gestion-simple-des-tudiants

##  Description
Ce projet est une application Android native développée dans le cadre des travaux pratiques à l'**EMSI**. Elle permet de gérer une liste d'étudiants en effectuant des opérations CRUD (Create, Read, Delete) via une interface utilisateur moderne et un service de gestion de données local.

##  Fonctionnalités
- **Ajout d'étudiants** : Saisie du nom et du prénom avec validation des champs.
- **Recherche par ID** : Retrouver instantanément les informations d'un étudiant à partir de son identifiant unique.
- **Suppression** : Supprimer un profil étudiant de la base de données.
- **Interface Utilisateur (UI)** : Design basé sur les **Material Components** (Cards, Outlined Inputs).
- **Feedback visuel** : Utilisation de `Toasts` pour les confirmations et de couleurs dynamiques pour les résultats de recherche (Vert/Rouge).

##  Stack Technique
- **Langage** : Java
- **UI Framework** : AndroidX & Google Material Design 1.13.0
- **SDK de compilation** : API 36 (Android 15+)
- **Architecture** : Pattern Service-Oriented (Utilisation d'un `EtudiantService` pour la séparation de la logique métier).

## Structure du Projet
text app/src/main/java/projet/emsi/ma/app_15/ ├── classes/ │   └── Etudiant.java        # Modèle de données (Nom, Prénom, ID) ├── service/ │   └── EtudiantService.java  # Logique métier et manipulation de la donnée └── MainActivity.java        # Contrôleur principal et gestion des événements UIapp/src/main/res/layout/ └── activity_main.xml        # Design de l'interface utilisateur (XML)


##  Configuration et Installation

### Prérequis
- Android Studio Jellyfish (ou version plus récente).
- SDK Android API 36 installé via le SDK Manager.

### Installation
1. Clonez ou téléchargez le projet.
2. Ouvrez le projet dans Android Studio.
3. Vérifiez la configuration de votre fichier `build.gradle (Module: app)` :
   Cliquez sur "Sync Project with Gradle Files".
   Lancez l'application sur un émulateur ou un appareil physique.

###  Utilisation

1. **Ajouter un étudiant** : 
   - Remplissez les champs "Nom" et "Prénom".
   - Cliquez sur le bouton **AJOUTER L'ÉTUDIANT**. Un message (Toast) confirmera l'ajout.

2. **Chercher un étudiant** : 
   - Entrez l'ID numérique de l'étudiant dans le champ **ID**.
   - Cliquez sur le bouton **CHERCHER**. Les informations s'afficheront en vert si l'étudiant existe, sinon un message d'erreur apparaîtra en rouge.

3. **Supprimer un étudiant** : 
   - Saisissez l'ID de l'étudiant à retirer.
   - Cliquez sur le bouton **SUPPRIMER**. Un message confirmera la suppression réussie.

## Résolution des Problèmes courants

*   **Erreur de compilation (AAR Metadata)** : 
    Cette erreur survient car les bibliothèques récentes demandent le dernier SDK. Assurez-vous que la ligne `compileSdk` est réglée sur **36** dans votre fichier `build.gradle (Module: app)`.

*   **Erreur "Cannot resolve symbol R"** : 
    Si Android Studio ne reconnaît plus vos ressources, effectuez la manipulation suivante :
    1. Allez dans le menu **Build** > **Clean Project**.
    2. Allez dans le menu **Build** > **Rebuild Project**.

*   **Problème de Namespace** : 
    Vérifiez que le `namespace` dans `build.gradle` est bien `projet.emsi.ma.app_15` pour correspondre à vos fichiers Java.

<img width="378" height="809" alt="Capture d&#39;écran 2026-04-01 120509" src="https://github.com/user-attachments/assets/67789cf6-806a-4ac8-978c-6b0b77c54ac7" />

<img width="361" height="810" alt="Capture d&#39;écran 2026-04-01 120640" src="https://github.com/user-attachments/assets/38152cf6-22b9-4693-8ace-a605d7aba103" />

<img width="327" height="702" alt="Capture d&#39;écran 2026-04-01 121017" src="https://github.com/user-attachments/assets/4eb7b0a4-d883-4291-902f-79c90160d445" />

<img width="325" height="698" alt="Capture d&#39;écran 2026-04-01 121041" src="https://github.com/user-attachments/assets/d10ba56f-ba89-4821-a848-a131e9de9c37" />

---

##  Informations sur l'Auteur
*   **Nom** : BELLAFRIKH ZAYNAB
*   **Établissement** : EMSI (École Marocaine des Sciences de l'Ingénieur)
*   **Groupe** : CI G2
*   **Module** : Développement Mobile Avancé 

---
