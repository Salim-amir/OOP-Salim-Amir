package classRelationships;

// Class untuk merepresentasikan tugas dalam proyek
public class Task {

    private String taskName;

    public Task(String taskName) {
        this.taskName = taskName;
    }

    // Getter untuk nama tugas
    public String getTaskName() {
        return taskName;
    }
}
