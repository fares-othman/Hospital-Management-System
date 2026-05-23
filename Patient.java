
import java.util.*;

public class Patient extends User {

    private int age;
    private final String gender;
    public Doctor assignedDoctor;
    public ArrayList<Appointment> assignedAppointments = new ArrayList<>();

    public static int patientCount;
    public static ArrayList<Patient> patients = new ArrayList<>();

    public Patient(String name, String id, String username, String password, String phoneNumber, int age, String gender, String assignedDoctorID) {
        super(name, id, username, password, phoneNumber);
        this.age = age;
        this.gender = gender;
        if (assignedDoctorID != null && !assignedDoctorID.equals("null") && !assignedDoctorID.equals("")) {
            Doctor d = Admin.searchDoctor(assignedDoctorID);
            if (d != null) {
                this.assignedDoctor = d;
                d.assignedPatients.add(this);
            } else {
                throw new IllegalArgumentException("Error: Could not find Doctor with the provided ID!");
            }
        }
        patients.add(this);
        patientCount++;
    }

    @Override
    public String toString() {
        if (assignedDoctor != null && !assignedDoctor.getId().equals("null")) {
            return "Patient," + super.toString() + "," + age + "," + gender + "," + assignedDoctor.getId();
        }
        return "Patient," + super.toString() + "," + age + "," + gender + "," + "null";
    }

    @Override
    public void displayProfile() {
        super.displayProfile();
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        if (assignedDoctor != null) {
            System.out.println("Assigned Doctor: " + assignedDoctor.getName());
        } else {
            System.out.println("Assigned Doctor: No doctor assigned yet!");
        }
    }

    public void viewAssignedDoctor() {
        if (assignedDoctor != null) {
            System.out.println("Assigned Doctor: ");
            assignedDoctor.displayProfile();
        } else {
            throw new IllegalArgumentException("Error: No doctor assigned yet!");
        }
    }

    public void viewPatientAppointments() {
        if (assignedAppointments.size() < 1) {
            throw new IllegalArgumentException("Error: Empty list.");
        }
        for (Appointment a : assignedAppointments) {
            a.displayAppointment();
        }
    }

    public void cancelAppointment(String id) {
        if (assignedDoctor != null) {
            Appointment a = assignedDoctor.searchAppointment(id);
            if (a != null) {
                a.setStatus("Cancelled");
            } else {
                throw new IllegalArgumentException("Error: Could not find Appointment with the provided ID!");
            }
        } else {
            throw new IllegalArgumentException("Error: Could not find Assigned Doctor!");
        }
    }

    public void book(String appointmentID, String date, String time) {
        if (assignedDoctor != null) {
            Appointment newAppointment = new Appointment(appointmentID, assignedDoctor.getId(), this.getId(), date, time, "Confirmed");
            FileManager.saveAll();
        } else {
            throw new IllegalArgumentException("Error: No doctor assigned yet!");
        }
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }
}
