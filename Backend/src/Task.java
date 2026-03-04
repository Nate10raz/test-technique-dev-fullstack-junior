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
