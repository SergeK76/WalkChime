[English](README.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [**Français**](README.fr.md) · [Italiano](README.it.md) · [Português](README.pt.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md) · [简体中文](README.zh-CN.md)

# WalkChime — le minuteur qui vous attend

**Réglez la durée du repos. Marchez à votre rythme.**

Un minuteur d’intervalles gratuit pour Android. Choisissez la durée du repos et marchez aussi longtemps que vous le souhaitez. WalkChime enregistre la durée de la promenade et lance le repos suivant lorsque vous touchez le drapeau d’arrivée.

**[Télécharger le dernier APK](https://github.com/SergeK76/WalkChime/releases/latest)** · Android 8.0+ · environ 13 Mo · sans accès à Internet, publicité ni pistage

## Pourquoi j’ai créé WalkChime

Une personne qui m’est chère réapprenait à marcher avec des béquilles après la pose d’une prothèse de hanche. Il fallait se lever régulièrement, marcher un peu et se reposer à nouveau. La durée du repos était fixée à l’avance. Celle de la marche dépendait de sa forme du jour.

Je cherchais un minuteur qui nous rappellerait de nous lever et attendrait la fin de la promenade. Faute d’en trouver un adapté, j’ai créé le mien.

## Déroulement d’un cycle

| Étape | Minuteur à intervalles fixes | WalkChime en mode promenade |
| --- | --- | --- |
| Repos | Durée prédéfinie | Durée prédéfinie |
| Départ | À l’heure prévue | Le signal se répète jusqu’à ce que vous touchiez « Commencer la promenade » |
| Durée de marche | Prédéfinie | Le chronomètre mesure le temps de marche |
| Repos suivant | À la fin du temps prévu | Lorsque vous touchez « Terminer la promenade » |

## Mode standard

Réglez le minuteur sur 30 minutes, par exemple. Une fois le temps écoulé, le signal se répète jusqu’à ce que vous touchiez **OK** dans l’application ou la notification. Un nouveau décompte de 30 minutes commence. Répétez le cycle autant de fois que vous le souhaitez.

## Mode promenade

1. Activez ce mode dans **Paramètres → Promenades**. Choisissez la durée du repos et lancez le minuteur.
2. Au signal, touchez **Commencer la promenade**. Le signal s’arrête et le chronomètre démarre. L’écran et la notification indiquent le numéro de la promenade du jour.
3. Touchez le drapeau **Terminer la promenade**. WalkChime enregistre la promenade et lance aussitôt le repos suivant.

Vous pouvez marcher deux minutes aujourd’hui et cinq demain avec les mêmes réglages.

## Des livres audio en marchant

Choisissez un dossier de livres audio, de podcasts ou de musique. Les fichiers sont lus dans l’ordre pendant la promenade. La lecture s’arrête à l’arrivée. À la promenade suivante, le lecteur revient 30 secondes en arrière pour vous aider à retrouver le fil.

Pilotez la lecture depuis le mini-lecteur, l’écran verrouillé ou vos écouteurs Bluetooth. La lecture se met en pause en cas d’appel ou de déconnexion des écouteurs. Le chronomètre continue de tourner.

## Historique des promenades

Touchez l’icône du graphique pour voir l’heure de départ et la durée de chaque promenade. Comparez le nombre de promenades et le temps de marche total par jour, semaine, mois ou année.

## Quand utiliser WalkChime

* Après une opération ou une blessure si votre médecin vous conseille d’alterner marche et repos.
* Pour marcher régulièrement au fil de la journée.
* Pour les exercices et les étirements où vous comptez les répétitions.
* Pour faire des pauses loin de l’écran pendant le travail ou les études.

## Autres fonctions

* **Pause :** mettez le minuteur en pause et reprenez-le dans l’application ou depuis la notification.
* **Régler l’intervalle :** choisissez les heures (`00–23`), les minutes (`00–59`) et les secondes (`00–59`) avec les molettes, ou utilisez un préréglage. Appuyez longuement sur un préréglage pour modifier sa durée. Les quatre derniers intervalles lancés s’affichent sous les préréglages pour être réutilisés rapidement.
* **Choisir une sonnerie :** écoutez les sons système d’alarme, de notification et d’appel, ou sélectionnez un fichier audio sur votre appareil. Un interrupteur dédié coupe le son sans perdre la sonnerie choisie.
* **Vibration et flash :** activez la vibration ou le flash de l’appareil photo pour les alertes. Un test de vibration est également disponible.
* **Contrôler l’écran :** réveillez l’écran au début d’une alerte ou gardez-le allumé pendant le minuteur.
* **Choisir l’affichage et le thème :** orbite 3D ou chiffres classiques, thème clair ou sombre. Les modes portrait et paysage sont pris en charge. Six palettes de couleurs au choix pour chaque thème.
* **9 langues :** anglais, russe, espagnol, portugais, allemand, français, chinois simplifié, hindi et italien.
* **Fonctionnement en arrière-plan :** chaque fin de tour est programmée comme une alarme Android, le signal arrive donc à l’heure écran éteint et en économie d’énergie. Un service de premier plan maintient le minuteur et, si Android ferme l’application, le minuteur se restaure.

## Confidentialité

Vos données restent sur votre appareil. L’application fonctionne sans accès à Internet, inscription, publicité, abonnement, achats intégrés ni analyse de votre activité.

## Installation

1. **[Télécharger le dernier APK](https://github.com/SergeK76/WalkChime/releases/latest)**
2. Ouvrez l’APK téléchargé. Si Android vous le demande, autorisez l’installation depuis cette source.
3. Pour améliorer le fonctionnement en arrière-plan, autorisez les notifications et réglez l’utilisation de la batterie de WalkChime sur **Sans restriction**.

## Soutenir le projet

Ajoutez une étoile sur GitHub, partagez l’application ou [proposez une amélioration ou signalez un problème](https://github.com/SergeK76/WalkChime/issues). J’aimerais savoir comment vous utilisez WalkChime.

## Licence

[GPL-3.0](LICENSE)

<details>
<summary>Pour les développeurs — compilation de l’APK, GitHub Actions et structure du projet</summary>

## Créer l’APK localement

Vous avez besoin du JDK 17 et d’Android SDK Platform 34 avec Build Tools 34.0.0. Vous pouvez installer le SDK Android avec Android Studio. Au premier lancement, le Gradle Wrapper télécharge Gradle 8.7. Si Gradle ne trouve pas le SDK, indiquez son chemin dans `local.properties`, à la racine du projet (`sdk.dir=/chemin/vers/Android/Sdk`). Ce fichier local est ignoré par Git.

Lancez la commande depuis la racine du projet :

* macOS / Linux : `./gradlew assembleDebug`
* Windows : `gradlew.bat assembleDebug`

L’APK sera créée dans `app/build/outputs/apk/debug/app-debug.apk`.
La compilation locale ci-dessus sert au développement. Pour produire une mise à jour portant la même signature que GitHub Actions, utilisez `prepareReleaseApk` avec la clé du projet configurée dans `~/.android/looptimer/`.
L’APK signée se trouve dans `app/build/outputs/distribution/`.

## Télécharger l’APK depuis GitHub Actions

GitHub lance automatiquement la compilation à chaque mise à jour de `main`. Les APK publiés sont disponibles dans [Releases](https://github.com/SergeK76/WalkChime/releases). Pour lancer une compilation manuellement :

1. Ouvrez l’onglet **Actions** et sélectionnez **Build Android APK**.
2. Cliquez sur **Run workflow**, choisissez la branche `main` et lancez la compilation.
3. Une fois la compilation réussie, téléchargez l’artefact `WalkChime_<version>`. Il contient `WalkChime_<version>.apk`.
4. Extrayez l’archive sur votre appareil Android et installez l’APK. Android peut vous demander d’autoriser les installations depuis cette source.
5. Pour améliorer le fonctionnement en arrière-plan, autorisez les notifications et réglez l’utilisation de la batterie de WalkChime sur **Sans restriction**.

## Structure du projet

* `app/src/main/java/io/github/sergek76/looptimer/` — écran, service du minuteur, paramètres et traductions.
* `app/src/main/res/` — ressources Android et icône de l’application.
* `gradle/wrapper/`, `gradlew` et `gradlew.bat` — Gradle Wrapper.
* `.github/workflows/build_apk.yml` — workflow de compilation de l’APK.

</details>
