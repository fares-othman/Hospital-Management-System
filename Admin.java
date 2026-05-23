
import java.util.*;

public class Admin extends User {

    public static int adminCount;
    public static ArrayList<Admin> admins = new ArrayList<>();

    public Admin(String name, String id, String username, String password, String phoneNumber) {
        super(name, id, username, password, phoneNumber);
        admins.add(this);
        adminCount++;
    }

    @Override
    public String toString() {
        return "Admin," + super.toString();
    }

    public void addDoctor(String name, String id, String username, String password, String phoneNumber, String Specialization, String Department) {
        Doctor newDoc = new Doctor(name, id, username, password, phoneNumber, Specialization, Department);
        saveData();
    }

    public void addPatient(String name, String id, String username, String password, String phoneNumber, int age, String gender) {
        Patient newPatient = new Patient(name, id, username, password, phoneNumber, age, gender, null);
        saveData();
    }

    public void addAppointment(String appointmentID, String doctorID, String patientID, String date, String time) {
        Appointment newAppointment = new Appointment(appointmentID, doctorID, patientID, date, time, "Confirmed");
        saveData();
    }

    public static Patient searchPatient(String id) {
        for (Patient P : Patient.patients) {
            if (P.getId().equals(id)) {
                return P;
            }
        }
        return null;
    }

    public static Doctor searchDoctor(String id) {
        for (Doctor D : Doctor.doctors) {
            if (D.getId().equals(id)) {
                return D;
            }
        }
        return null;
    }

    public static Appointment getAppointment(String id) {
        for (Appointment A : Appointment.appointments) {
            if (A.getAppointmentID().equals(id)) {
                return A;
            }
        }
        return null;
    }

    public static Appointment searchAppointment(String date, String time, ArrayList<Appointment> list) {
        for (Appointment A : list) {
            if (A.getDate().equals(date) && A.getTime().equals(time) && !A.getstatus().equals("Cancelled")) {
                return A;
            }
        }
        return null;
    }

    public void AssignPatientToDoctor(String patientID, String doctorID) {
        Patient p = searchPatient(patientID);
        Doctor d = searchDoctor(doctorID);
        if (p != null && d != null) {
            d.assignedPatients.add(p);
            p.assignedDoctor = d;
            saveData();
        } else {
            throw new IllegalArgumentException("Error: Could not find Patient or Doctor with the provided IDs!");
        }
    }

    public void viewAllAppointments() {
        if (Appointment.appointmentCount < 1) {
            throw new IllegalArgumentException("Error: Empty list.");
        }
        for (Appointment a : Appointment.appointments) {
            a.displayAppointment();
        }
    }

    public void viewAllDoctors() {
        if (Doctor.doctorCount < 1) {
            throw new IllegalArgumentException("Error: Empty list.");
        }
        for (Doctor d : Doctor.doctors) {
            d.displayProfile();
        }
    }

    public void viewAllPatients() {
        if (Patient.patientCount < 1) {
            throw new IllegalArgumentException("Error: Empty list.");
        }
        for (Patient p : Patient.patients) {
            p.displayProfile();
        }
    }

    public void viewAllAdmins() {
        if (Admin.adminCount < 1) {
            throw new IllegalArgumentException("Error: Empty list.");
        }
        for (Admin a : admins) {
            a.displayProfile();
        }
    }

    public void generateReports() {
        int c1, c2, c3;
        c1 = c2 = c3 = 0;
        for (Appointment a : Appointment.appointments) {
            if (a.getstatus().equalsIgnoreCase("Confirmed")) {
                c1++;
            } else if (a.getstatus().equalsIgnoreCase("Completed")) {
                c2++;
            } else if (a.getstatus().equalsIgnoreCase("Cancelled")) {
                c3++;
            }
        }
        Doctor top1 = null;
        Doctor top2 = null;
        Doctor top3 = null;
        for (Doctor d : Doctor.doctors) {
            int dcount = d.assignedAppointments.size();
            if (top1 == null || dcount > top1.assignedAppointments.size()) {
                top3 = top2;
                top2 = top1;
                top1 = d;
            } else if (top2 == null || dcount > top2.assignedAppointments.size()) {
                top3 = top2;
                top2 = d;
            } else if (top3 == null || dcount > top3.assignedAppointments.size()) {
                top3 = d;
            }

        }
        System.out.println("HOSPITAL SYSTEM REPORT");
        System.out.println("Total number of doctors: " + Doctor.doctorCount);
        System.out.println("Total number of patients: " + Patient.patientCount);
        System.out.println("Total number of appointments: " + Appointment.appointmentCount);
        System.out.println("Number of confirmed appointments: " + c1);
        System.out.println("Number of Completed appointments: " + c2);
        System.out.println("Number of Cancelled appointments: " + c3);
        if (top1 != null && top2 != null && top3 != null) {
            System.out.println("Top 3 Doctors");
            top1.displayProfile();
            System.out.println("Numper of appointments: " + top1.assignedAppointments.size());
            top2.displayProfile();
            System.out.println("Numper of appointments: " + top2.assignedAppointments.size());
            top3.displayProfile();
            System.out.println("Numper of appointments: " + top3.assignedAppointments.size());
        } else if (top1 != null && top2 != null) {
            System.out.println("Top 2 Doctors");
            top1.displayProfile();
            System.out.println("Numper of appointments: " + top1.assignedAppointments.size());
            top2.displayProfile();
            System.out.println("Numper of appointments: " + top2.assignedAppointments.size());
        } else if (top1 != null) {
            System.out.println("Top 1 Doctors");
            top1.displayProfile();
            System.out.println("Numper of appointments: " + top1.assignedAppointments.size());
        } else {
            System.out.println("Error: Empty list.");
        }
    }

    public void saveData() {
        FileManager.saveAll();
    }

    public void loadData() {
        FileManager.readAll();
    }
}
