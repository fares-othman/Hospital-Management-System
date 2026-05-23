
import java.util.*;

public class Doctor extends User {

    private final String Specialization;
    private final String Department;
    public ArrayList<Patient> assignedPatients = new ArrayList<>();
    public ArrayList<Appointment> assignedAppointments = new ArrayList<>();

    public static int doctorCount;
    public static ArrayList<Doctor> doctors = new ArrayList<>();

    public Doctor(String name, String id, String username, String password, String phoneNumber, String Specialization, String Department) {
        super(name, id, username, password, phoneNumber);
        this.Specialization = Specialization;
        this.Department = Department;
        doctors.add(this);
        doctorCount++;
    }

    @Override
    public String toString() {
        return "Doctor," + super.toString() + "," + Specialization + "," + Department;
    }

    @Override
    public void displayProfile() {
        super.displayProfile();
        System.out.println("Specialization: " + getSpecialization());
        System.out.println("Department: " + getDepartment());
    }

    public void viewDoctorPatients() {
        if (assignedPatients.size() < 1) {
            throw new IllegalArgumentException("Error: Empty list.");
        }
        System.out.println("Assigned Patients: ");
        for (Patient p : assignedPatients) {
            p.displayProfile();
        }
    }

    public void viewDoctorAppointments() {
        if (assignedAppointments.size() < 1) {
            throw new IllegalArgumentException("Error: Empty list.");
        }
        for (Appointment a : assignedAppointments) {
            a.displayAppointment();
        }
    }

    public Appointment searchAppointment(String id) {
        for (Appointment A : assignedAppointments) {
            if (A.getAppointmentID().equals(id)) {
                return A;
            }
        }
        return null;
    }

    public void updateStatus(String AppointmentID, String status) {
        Appointment A = searchAppointment(AppointmentID);
        if (A != null) {
            A.setStatus(status);
        } else {
            throw new IllegalArgumentException("Error: Could not find Appointment with the provided ID!");
        }
    }

    public String getSpecialization() {
        return Specialization;
    }

    public String getDepartment() {
        return Department;
    }
}
