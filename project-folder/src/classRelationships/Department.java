package classRelationships;

// Class untuk merepresentasikan departemen perusahaan
public class Department {

    private String deptName;

    // Konstruktor untuk inisialisasi nama departemen
    public Department(String deptName) {
        this.deptName = deptName;
    }

    // Getter untuk mengembalikan nama departemen
    public String getDeptName() {
        return deptName;
    }
}
