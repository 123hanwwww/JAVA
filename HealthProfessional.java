/**
 * Base class for health professionals
 * Common attributes and behaviors shared by all health professionals */
class HealthProfessional {
    // instance variable
    private int id;
    private String name;
    private String department;  // 描述基本信息的相关变量

    // default constructor
    public HealthProfessional() {
        this.id = 0;
        this.name = "Unknown";
        this.department = "General";
    }

    // Parameterized constructor
    public HealthProfessional(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    // Print all instance variables
    public void printDetails() {
        System.out.println("Health Professional Details:");
        System.out.println("ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Department: " + this.department);
    }

    // Getter
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    // Setter
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}