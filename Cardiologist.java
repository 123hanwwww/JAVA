/**
 * Cardiac Specialist category
 * Inherited from HealthProfessional */
class Cardiologist extends HealthProfessional {
    // Additional instance variable - Characteristics for differentiating cardiologists
    private String specialization;  // 专科方向

    // default constructor
    public Cardiologist() {
        super();  // Call the default constructor of the parent class
        this.specialization = "General Cardiology";
    }

    // Parameterized constructor
    public Cardiologist(int id, String name, String department, String specialization) {
        super(id, name, department);  // Call the parameterized constructor of the parent class
        this.specialization = specialization;
    }

    // Print detailed information of health professionals (including their types)
    public void printHealthProfessionalDetails() {
        System.out.println("The health professional details are:");
        System.out.println("Type: Cardiologist");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Department: " + getDepartment());
        System.out.println("Specialization: " + specialization);
        System.out.println("--------------------");
    }

    // Getter 和 Setter
    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}