# D4 Timers — réponses aux formulaires de la Play Console

*Règles et programmes → Contenu de l'application.* Réponses vérifiées par rapport au code de la version 1.0.4.

## Création de l'application

| Question | Réponse |
|---|---|
| Nom | D4 Timers |
| Identifiant (définitif) | com.chaskha.d4timers (jusqu'à la 1.0.3 sur GitHub : com.chaskha.d4overlay) |
| Langue par défaut | Anglais (États-Unis) – en-US (français ajouté comme traduction) |
| Application ou jeu | Application |
| Sans frais ou payante | Sans frais (définitif : une app gratuite ne peut plus devenir payante) |

## Signature

**Signature d'app par Google Play : laisser Google créer et gérer la clé de l'app.**
La clé `d4overlay` (`D:\DEV\keys\d4overlay`) ne sert plus que de **clé d'envoi** pour les fichiers .aab.
Conséquence : les APK distribués sur GitHub (signés avec `d4overlay`) et la version du Play Store ont des
signatures différentes. Pour passer de l'un à l'autre, il faut désinstaller l'app une fois (les réglages sont perdus).

## Règles de confidentialité

https://chaskha.github.io/D4Overlay/confidentialite.html
(source : `docs/confidentialite.html` du dépôt ; GitHub Pages, branche `main`, dossier `/docs`).

## Accès aux applications

Toutes les fonctionnalités sont disponibles sans restriction (pas de compte, pas de connexion).

## Annonces

Non, l'application ne contient pas d'annonces.

## Classification du contenu (questionnaire IARC)

- Catégorie : **Toutes les autres types d'applications** (ce n'est ni un jeu, ni un réseau social).
- Violence, peur, sexualité, langage grossier, drogues, jeux d'argent : **Non** partout.
  L'app affiche des noms d'évènements d'un jeu et des bannières illustrées (chat, animaux, flammes), aucun contenu violent.
- Interaction entre utilisateurs, partage de position, achats numériques : **Non**.
- Navigateur ou moteur de recherche web : **Non** (le navigateur intégré invisible ne sert qu'à lire l'horaire, l'utilisateur ne navigue pas).

## Public cible et contenu

- Tranche d'âge : **18 ans et plus** seulement (Diablo IV est un jeu PEGI 18 ; évite aussi les règles « Familles »).
- L'app pourrait-elle attirer les enfants ? **Non**.

## Sécurité des données

- L'application collecte-t-elle ou partage-t-elle des données utilisateur ? **Non**.
  - Réglages : stockés uniquement sur le téléphone, jamais envoyés.
  - Requêtes vers helltides.com : téléchargement d'un horaire public, rien de l'app n'est envoyé.
- Chiffrement en transit : sans objet (aucune donnée collectée ; les requêtes sont de toute façon en HTTPS).
- Suppression des données : sans objet.

## Identifiant publicitaire

Non, l'app n'utilise pas l'identifiant publicitaire (aucune bibliothèque de publicité ni de statistiques).

## Applications gouvernementales, santé, services financiers, actualités

Non partout.

## Autorisations sensibles

- `SCHEDULE_EXACT_ALARM` : pas de déclaration à remplir (c'est `USE_EXACT_ALARM` qui est réservée aux réveils et agendas).
  L'utilisateur l'autorise lui-même depuis l'app (Android 14+).
- Pas de service de premier plan, pas de localisation, pas d'accès aux fichiers.

## Paramètres de la fiche

| Champ | Valeur |
|---|---|
| Catégorie | Outils |
| Tags | Outils (± Horloge alarme et minuteur, ± Jeux vidéo si proposé) |
| E-mail | chasha.claude@gmail.com |
| Marketing externe | Oui |

## Test fermé (obligatoire avec un compte personnel)

- **12 testeurs** au minimum, inscrits **pendant 14 jours d'affilée**, avant de pouvoir demander l'accès à la production.
- Piste *Tests fermés → Alpha*, liste de testeurs par adresses Gmail.
- Les testeurs doivent **accepter l'invitation** (lien d'inscription) puis installer l'app depuis le Play Store.

## Bouton « Offrir un café » (lien PayPal.me)

Gardé dans la version du Store, par choix d'Arnaud (2026-12-17). La règle « Paiements » de Google interdit les
boutons ou liens vers un autre moyen de paiement que Google Play ; seuls les dons déductibles (associations) sont
cités en exception. **Si Google refuse l'app ou envoie un avertissement « Payments policy », c'est ce bouton** :
le masquer dans la version du Store (deux variantes de build : github avec le bouton, play sans).
