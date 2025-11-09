/**
 * General Practitioner type
 * Inherited from HealthProfessional */
class GeneralPractitioner extends HealthProfessional {
    // Additional instance variables - Differentiating characteristics of general practitioners
    private boolean canDoHouseCalls;  // Can you provide on-site medical services?

    // default constructor
    public GeneralPractitioner() {
        super();  // Call the default constructor of the parent class
        this.canDoHouseCalls = false;
    }

    // Parameterized constructor
    public GeneralPractitioner(int id, String name, String department, boolean canDoHouseCalls) {
        super(id, name, department);  // Call the parameterized constructor of the parent class
        this.canDoHouseCalls = canDoHouseCalls;
    }

    // Print detailed information of health professionals (including their types)
    public void printHealthProfessionalDetails() {
        System.out.println("The health professional details are:");
        System.out.println("Type: General Practitioner");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Department: " + getDepartment());
        System.out.println("Can Do House Calls: " + (canDoHouseCalls ? "Yes" : "No"));
        System.out.println("--------------------");
    }

    // Getter 和 Setter
    public boolean canDoHouseCalls() {
        return canDoHouseCalls;
    }

    public void setCanDoHouseCalls(boolean canDoHouseCalls) {
        this.canDoHouseCalls = canDoHouseCalls;
    }
}