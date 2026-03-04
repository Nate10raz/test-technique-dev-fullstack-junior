# Test Technique – Développeur Fullstack Junior

## Structure du dépôt

```
test-technique-dev-fullstack-junior/
│
├── analyseFonctionnelle.md       ← Partie 1 : Analyse fonctionnelle
│
├── backendJava.md                ← Partie 2 : Documentation backend (explications + code commenté)
│
├── Backend/                      ← Partie 2 : Code source Java
│   └── src/
│       ├── Task.java             ← Classe métier représentant une tâche
│       ├── TaskService.java      ← Fonction de filtrage et tri des tâches bloquées
│       └── Main.java             ← Exemples d'utilisation et tests
│
└── frontend/                     ← Partie 3 : Interface HTML/JS
    ├── tasks.html                ← Page principale (tableau + filtres)
    └── tasks.css                 ← Feuille de styles
```

---

## Partie 1 – Analyse fonctionnelle

> Fichier : `analyseFonctionnelle.md`

Analyse du cas métier d'une application de calcul automatisé pour la broderie. Le document couvre :

- L'approche globale par grandes étapes (import image → analyse couleurs → calcul surfaces → restitution)
- Le modèle de données proposé (entités `Projet`, `CouleurDetectee`, `Configuration`, `Estimation`)
- Les obstacles potentiels identifiés et leurs pistes de résolution

---

## Partie 2 – Backend (Java)

> Fichier de documentation : `backendJava.md`  
> Code source : `Backend/src/`

Implémentation en Java des deux fonctionnalités demandées :

**1. Filtrage et tri des tâches bloquées** — `TaskService.java`
- Filtre uniquement les tâches dont `isBlocked` est `true`
- Tri par priorité croissante, puis par nom alphabétique à priorité égale

**2. Mise à jour avec validation** — `Task.java` (méthode `setBlocked`)
- Permet de marquer une tâche comme bloquée avec une raison obligatoire
- Lève une `IllegalArgumentException` si `isBlocked` est `true` et que `blockReason` est vide ou composée uniquement d'espaces

### Lancer le code

Avec un IDE (IntelliJ, Eclipse) :
1. Ouvrir le dossier `Backend/` comme projet Java
2. Clic droit sur `Main.java` → **Run**

En ligne de commande :
```bash
cd Backend/src
javac Task.java TaskService.java Main.java
java Main
```

---

## Partie 3 – Frontend HTML/JS

> Fichiers : `frontend/tasks.html` et `frontend/tasks.css`

Page HTML autonome affichant une liste de tâches bloquées avec trois filtres combinables :

- **Recherche par nom** : champ texte, filtrage en temps réel
- **Filtre par projet** : menu déroulant peuplé dynamiquement depuis les données
- **Filtre par priorité** : menu déroulant (P1 Haute / P2 Moyenne / P3 Basse)

Le tableau est rempli dynamiquement via JavaScript à partir d'un JSON statique inclus dans la page.

### Ouvrir la page

Ouvrir directement `frontend/tasks.html` dans un navigateur.  
Aucune dépendance ni serveur requis.
