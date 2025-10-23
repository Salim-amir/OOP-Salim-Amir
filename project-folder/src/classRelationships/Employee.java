package classRelationships;

// Employee mewarisi Person dan memiliki relasi dengan Department
public class Employee extends Person {

    // Relasi: Employee memiliki Department (association)
    private Department department;

    // Konstruktor memanggil konstruktor Person
    public Employee(String name) {
        super(name);
    }

    // Setter untuk mengatur department
    public void setDepartment(Department department) {
        this.department = department;
    }

    // Getter untuk mengambil department
    public Department getDepartment() {
        return department;
    }
}
