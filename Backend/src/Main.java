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