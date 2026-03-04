# Partie 2 – Backend (Java)
---
## Repertoire des codes sources
    dossier backend

## Structure des fichiers

```
src/
├── Task.java          ← Classe métier représentant une tâche
├── TaskService.java   ← Fonction de filtrage et tri
└── Main.java          ← Exemples d'utilisation et tests
```

---

## Task.java

Classe représentant une tâche dans un projet.

```java
public class Task {
    private String name;
    private String project;
    private int priority; // 1 = haute, 3 = basse
    private boolean isBlocked;
    private String blockReason;

    public Task(String name, String project, int priority, boolean isBlocked, String blockReason) {
        setName(name);
        setProject(project);
        setPriority(priority);
        setBlocked(isBlocked,blockReason);
        setBlockReason(blockReason);
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getProject() {
        return project;
    }
    public void setProject(String project) {
        this.project = project;
    }
    public int getPriority() {
        return priority;
    }
    public void setPriority(int priority) {
        this.priority = priority;
    }
    public boolean isBlocked() {
        return isBlocked;
    }
    public String getBlockReason() {
        return blockReason;
    }
    public void setBlockReason(String blockReason) {
        this.blockReason = blockReason;
    }

    /**
     * Marque une tâche comme bloquée ou débloquée.
     * Si isBlocked est true, blockReason doit être renseignée (non vide).
     *
     * @throws IllegalArgumentException si isBlocked est true et blockReason est vide
     */
    public void setBlocked(boolean isBlocked, String blockReason) throws IllegalArgumentException {
        if (isBlocked && (blockReason == null || blockReason.trim().isEmpty())) {
            throw new IllegalArgumentException(
                    "Une raison de blocage est obligatoire lorsque la tâche est bloquée."
            );
        }
        this.isBlocked = isBlocked;
        this.blockReason = isBlocked ? blockReason : null;
    }
}
```

---

## TaskService.java

Contient la fonction de filtrage et tri des tâches bloquées.

```java
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
public class TaskService {
    /**
     * Retourne les tâches bloquées, triées par priorité croissante,
     * puis par nom alphabétique à priorité égale.
     */
    public static List<Task> getBlockedTasksSorted(List<Task> tasks) {
        return tasks.stream()
                .filter(Task::isBlocked)
                .sorted(Comparator
                        .comparingInt(Task::getPriority)
                        .thenComparing(Task::getName))
                .collect(Collectors.toList());
    }
}
```

---

## Main.java

Point d'entrée pour tester les deux fonctionnalités.

> 💡 **Pour tester** : lancer la méthode `main` de ce fichier.
> - Avec un IDE (IntelliJ, Eclipse) : clic droit sur `Main.java` → **Run**
> - En ligne de commande :
> ```bash
> javac Task.java TaskService.java Main.java
> java Main
> ```

```java
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Task> tasks = List.of(
                new Task("Configurer le serveur",              "Implémentation Client A", 1, true,  "En attente des accès"),
                new Task("Rédiger la documentation",           "Projet interne",          3, true,  "Manque d'informations"),
                new Task("Mettre à jour le schéma de données", "Implémentation Client B", 2, true,  "Décision métier en attente"),
                new Task("Déployer en staging",                "Implémentation Client A", 2, true,  "Serveur en maintenance"),
                new Task("Corriger bug login",                 "Projet interne",          1, true,  "API indisponible")
        );

        // --- Filtrage & tri ---
        List<Task> blocked = TaskService.getBlockedTasksSorted(tasks);
        System.out.println("Tâches bloquées (triées) :");
        for (Task t : blocked) {
            System.out.println("  [P" + t.getPriority() + "] " + t.getName() + " → " + t.getBlockReason());
        }
        // Résultat attendu :
        // [P1] Configurer le serveur              → En attente des accès
        // [P1] Corriger bug login                 → API indisponible
        // [P2] Déployer en staging                → Serveur en maintenance
        // [P2] Mettre à jour le schéma de données → Décision métier en attente
        // [P3] Rédiger la documentation           → Manque d'informations

        // --- Mise à jour valide ---
        Task t = new Task("Livrer le rapport", "Projet C", 2, false, null);
        t.setBlocked(true, "En attente de validation client");
        System.out.println("Bloquée : " + t.isBlocked()); // true

        // --- Mise à jour invalide ---
        try {
            t.setBlocked(true, "   "); // raison vide → exception
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
            // Erreur : Une raison de blocage est obligatoire lorsque la tâche est bloquée.
        }
    }
}
```

---

## Résumé des choix techniques

| Point | Choix retenu | Justification |
|---|---|---|
| Validation `blockReason` | `IllegalArgumentException` | Standard Java pour signaler un argument invalide |
| Tri multi-critères | `Comparator.comparingInt().thenComparing()` | Lisible et chaînable nativement en Java |
| Filtrage | `Stream.filter()` | Idiomatique Java 8+, concis et lisible |
| Déblocage | `blockReason` remis à `null` | Cohérence des données : pas de raison si non bloqué |
