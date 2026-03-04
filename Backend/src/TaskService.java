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