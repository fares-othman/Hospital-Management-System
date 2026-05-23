
import java.util.*;

public class Appointment {

    private String AppointmentID;
    private String DoctorID;
    private String PatientID;
    private String date;
    private String time;
    private String status;

    public static int appointmentCount;
    public static ArrayList<Appointment> appointments = new ArrayList<>();

    public Appointment(String AppointmentID, String DoctorID, String PatientID, String date, String time, String status) {
        Doctor d = Admin.searchDoctor(DoctorID);
        Patient p = Admin.searchPatient(PatientID);
        if (d == null || p == null || p.assignedDoctor != d) {
            throw new IllegalArgumentException("Error: Could not find Patient Assigned to Doctor with the provided IDs!");
        }
        if (date == null || time == null || date.equals("") || time.equals("")) {
            throw new IllegalArgumentException("Error: Wrong data!");
        }
        if (!(status.equals("Confirmed") || status.equals("Completed") || status.equals("Cancelled"))) {
            throw new IllegalArgumentException("Error: Wrong data!");
        }
        Appointment A = Admin.getAppointment(AppointmentID);
        if (A != null) {
            throw new IllegalArgumentException("Error: ID is already taken!");
        }
        Appointment PA = Admin.searchAppointment(date, time, p.assignedAppointments);
        Appointment DA = Admin.searchAppointment(date, time, d.assignedAppointments);
        if (DA != null || PA != null) {
            throw new IllegalArgumentException("Error: This time is busy!");
        }
        this.AppointmentID = AppointmentID;
        this.DoctorID = DoctorID;
        this.PatientID = PatientID;
        this.date = date;
        this.time = time;
        this.status = status;
        d.assignedAppointments.add(this);
        p.assignedAppointments.add(this);
        appointments.add(this);
        appointmentCount++;
    }

    @Override
    public String toString() {
        return "Appointment," + AppointmentID + "," + DoctorID + "," + PatientID + "," + date + "," + time + "," + status;
    }

    public void displayAppointment() {
        System.out.println("Appointment ID: " + getAppointmentID());
        System.out.println("Doctor ID: " + getDoctorID());
        System.out.println("Patient ID: " + getPatientID());
        System.out.println("Date: " + getDate());
        System.out.println("Time: " + getTime());
        System.out.println("Status: " + getstatus());
    }

    public String getAppointmentID() {
        return AppointmentID;
    }

    public String getDoctorID() {
        return DoctorID;
    }

    public String getPatientID() {
        return PatientID;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getstatus() {
        return status;
    }

    public void setStatus(String status) {
        if (!(status.equals("Confirmed") || status.equals("Completed") || status.equals("Cancelled"))) {
            throw new IllegalArgumentException("Error: Wrong data!");
        }
        if (this.status.equals("Completed") || this.status.equals("Cancelled")) {
            throw new IllegalArgumentException("Error: Wrong data!");
        }
        this.status = status;
        System.out.println("Appointment is " + this.getstatus());
        FileManager.saveAll();
    }

}
