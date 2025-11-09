import java.util.ArrayList;

/**
 * Main category - Health Service Appointment System
 * Includes all demonstration codes */
class AssignmentOne {
    private static ArrayList<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {
        // Part 3 – Using classes and objects
        System.out.println("=== Part 3 – Using classes and objects ===");

        // Create three objects of general practitioners
        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Smith", "General Practice", true);
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. Johnson", "Family Medicine", false);
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Brown", "Primary Care", true);

        // Create two objects of the Cardiology Specialist class
        Cardiologist card1 = new Cardiologist(201, "Dr. Wilson", "Cardiology", "Interventional Cardiology");
        Cardiologist card2 = new Cardiologist(202, "Dr. Davis", "Cardiology", "Electrophysiology");

        // Print all the information of health professionals
        gp1.printHealthProfessionalDetails();
        gp2.printHealthProfessionalDetails();
        gp3.printHealthProfessionalDetails();
        card1.printHealthProfessionalDetails();
        card2.printHealthProfessionalDetails();

        System.out.println("---");

        // Part 5 – Collection of appointments
        System.out.println("=== Part 5 – Collection of appointments ===");

        // Create an appointment
        createAppointment("John Doe", "0412345678", "09:00", gp1);
        createAppointment("Jane Smith", "0498765432", "10:30", gp2);
        createAppointment("Bob Wilson", "0432145698", "14:00", card1);
        createAppointment("Alice Brown", "0456781234", "15:30", card2);

        //Print existing reservations.
        printExistingAppointments();

        // Cancel an appointment
        cancelBooking("0498765432");

        // Reprint the reservation again to show the update
        printExistingAppointments();

        System.out.println("---");
    }

    /**
     * Create a new appointment and add it to the ArrayList
     * Use polymorphism to handle different types of health professionals */
    public static void createAppointment(String patientName, String patientMobile,
                                         String timeSlot, HealthProfessional doctor) {
        // Verify the necessary information
        if (patientName == null || patientName.trim().isEmpty() ||
                patientMobile == null || patientMobile.trim().isEmpty() ||
                timeSlot == null || timeSlot.trim().isEmpty() ||
                doctor == null) {
            System.out.println("Error: All appointment information must be provided.");
            return;
        }

        // Create a new appointment
        Appointment newAppointment = new Appointment(patientName, patientMobile, timeSlot, doctor);
        appointments.add(newAppointment);
        System.out.println("Appointment created successfully for " + patientName + " with Dr. " + doctor.getName());
    }

    public static void printExistingAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No existing appointments.");
            return;
        }

        System.out.println("Existing Appointments (" + appointments.size() + "):");
        System.out.println("======================");
        for (Appointment appointment : appointments) {
            appointment.printAppointmentDetails();
        }
    }


    public static void cancelBooking(String mobile) {
        if (mobile == null || mobile.trim().isEmpty()) {
            System.out.println("Error: Mobile number must be provided.");
            return;
        }

        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getPatientMobile().equals(mobile)) {
                String patientName = appointments.get(i).getPatientName();
                appointments.remove(i);
                System.out.println("Appointment for " + patientName + " (Mobile: " + mobile + ") has been cancelled.");
                return;
            }
        }

        System.out.println("Error: No appointment found with mobile number: " + mobile);
    }
}