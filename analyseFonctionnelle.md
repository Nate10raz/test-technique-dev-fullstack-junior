# Partie 1 – Analyse fonctionnelle

**Cas métier : application de calcul automatisé pour la broderie**

---

## 1. Approche globale

**Grandes étapes du traitement :**

```
[1] Import de l'image
      ↓
[2] Pré-traitement de l'image
      ↓
[3] Détection & regroupement des couleurs
      ↓
[4] Calcul des surfaces par couleur
      ↓
[5] Calcul des estimations (fil, temps, coût)
      ↓
[6] Restitution du résultat à l'utilisateur
```

**Détail de chaque brique :**

- ***[1] Import de l'image*** : l'utilisateur uploade une image (PNG, JPG…). Le système vérifie le format, les paramètres Pré-traitement, et enregistre le fichier lié au projet de broderie.

- ***[2] Pré-traitement*** : redimensionnement si nécessaire, suppression du bruit (lissage léger), et normalisation des couleurs pour faciliter l'analyse.

- ***[3] Détection et regroupement des couleurs*** : Les couleurs proches sont regroupées automatiquement via un algorithme de clustering. Chaque groupe devient une zone de couleur identifiée par son code hex et un label.

- ***[4] Calcul des surfaces*** : pour chaque couleur détectée, on compte le nombre de pixels associés et on le convertit en surface réelle (cm² ou mm²) selon les dimensions physiques du projet renseignées par l'utilisateur.

- ***[5] Calcul des estimations*** : à partir de la surface et de paramètres de configuration (type de fil, densité de points, coût au mètre…), on calcule la quantité de fil, le temps estimé, et le coût.

- ***[6] Restitution*** : affichage d'un rapport récapitulatif avec la liste des couleurs, leurs surfaces, les quantités de fil et les estimations de temps/coût. Export possible en PDF ou tableau.

---

## 2. Modèle de données

### Entité `Projet` (commande de broderie)

| Champ | Type | Rôle |
|---|---|---|
| id | UUID | Identifiant unique |
| nom | String | Nom du projet |
| image_url | String | Chemin vers l'image uploadée |
| largeur_cm | Float | Largeur physique souhaitée (en cm) |
| hauteur_cm | Float | Hauteur physique souhaitée (en cm) |
| statut | Enum | `en_attente`, `analysé`, `terminé` |
| created_at | DateTime | Date de création |

### Entité `CouleurDetectee`

| Champ | Type | Rôle |
|---|---|---|
| id | UUID | Identifiant unique |
| projet_id | UUID | Référence au projet |
| code_hex | String | Code couleur (ex. `#3A7D44`) |
| label | String | Nom lisible (ex. "Vert foncé") |
| nb_pixels | Integer | Nombre de pixels de cette couleur |
| surface_cm2 | Float | Surface calculée en cm² |

> **Règle métier** : `surface_cm2` doit être > 0. Le `code_hex` doit respecter le format `#RRGGBB`.

### Entité `Configuration`

| Champ | Type | Rôle |
|---|---|---|
| id | UUID | Identifiant unique |
| projet_id | UUID | Référence au projet |
| type_fil | String | Ex. "coton", "soie" |
| densite_points | Float | Points par cm² |
| longueur_fil_par_point_mm | Float | Longueur de fil consommée par point |
| cout_fil_par_metre | Float | Coût du fil en €/m |
| vitesse_broderie_pts_min | Integer | Points brodés par minute (machine/main) |

### Entité `Estimation`

| Champ | Type | Rôle |
|---|---|---|
| id | UUID | Identifiant unique |
| couleur_id | UUID | Référence à la couleur |
| longueur_fil_m | Float | Quantité de fil estimée (en mètres) |
| temps_min | Float | Temps estimé (en minutes) |
| cout_estime | Float | Coût estimé (en €) |

### Relations entre entités

```
Projet (1) ────── (N) CouleurDetectee
Projet (1) ────── (1) Configuration
CouleurDetectee (1) ── (1) Estimation
```

---

## 3. Obstacles potentiels et risques

| Obstacle | Impact | Piste de résolution                                                                                                                   |
|---|---|---------------------------------------------------------------------------------------------------------------------------------------|
| **Qualité/résolution faible de l'image** | Couleurs mal détectées, surfaces imprécises | Imposer une résolution minimale au moment de l'upload ; afficher un avertissement si l'image est trop petite                           |
| **Couleurs très proches ou dégradés** | Sur-segmentation (trop de couleurs) ou regroupements erronés | Utiliser un seuil de tolérance configurable pour le clustering ; permettre à l'utilisateur de fusionner manuellement des couleurs     |
| **Fond blanc ou transparent non brodé** | Le fond serait compté comme une couleur à broder | Détecter et exclure automatiquement la couleur de fond (couleur dominante du bord) ; permettre à l'utilisateur de la désigner         |
| **Performances sur grandes images** | Temps de traitement long | Traitement asynchrone (file d'attente) ; redimensionnement avant analyse ; affichage d'un indicateur de progression                   |
| **Conversion pixels → cm² imprécise** | Estimations de fil/coût faussées | Demander à l'utilisateur les dimensions physiques réelles du projet ; ou permettre de calibrer via un objet de référence dans l'image |
| **Paramètres de configuration absents ou incorrects** | Estimations impossibles ou aberrantes | Fournir des valeurs par défaut sensées ; valider les saisies avec des plages acceptables                                              |
