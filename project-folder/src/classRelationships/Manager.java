package classRelationships;

// Manager adalah Employee dengan tambahan relasi ke Project
public class Manager extends Employee {

    private Project project;

    public Manager(String name) {
        super(name);
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public Project getProject() {
        return project;
    }
}
