
import java.util.*;
import java.io.*;

public class FileManager {

    private static void save(String fileName, ArrayList<? extends Object> list) {
        try {
            FileWriter file = new FileWriter(fileName);
            for (Object op : list) {
                file.write(op.toString() + "\n");
            }
            file.close();
        } catch (IOException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void read(String fileName, String type) {
        File f = new File(fileName);
        if (!f.exists()) {
            System.out.println("Error: File " + fileName + " not found. Starting with empty list.");
            return;
        }

        try (Scanner reader = new Scanner(f)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    String[] data = line.split(",");

                    if (type.equals("Admin")) {
                        if (data.length >= 6) {
                            Admin newAdmin = new Admin(data[1], data[2], data[3], data[4], data[5]);
                        } else {
                            throw new Exception("Incomplete data fields");
                        }
                    } else if (type.equals("Doctor")) {
                        if (data.length >= 8) {
                            Doctor newDoctor = new Doctor(data[1], data[2], data[3], data[4], data[5], data[6], data[7]);
                        } else {
                            throw new Exception("Incomplete data fields");
                        }
                    } else if (type.equals("Patient")) {
                        if (data.length >= 9) {
                            Patient newPatient = new Patient(data[1], data[2], data[3], data[4], data[5], Integer.parseInt(data[6]), data[7], data[8]);
                        } else {
                            throw new Exception("Incomplete data fields");
                        }
                    } else if (type.equals("Appointment")) {
                        if (data.length >= 7) {
                            Appointment newAppointment = new Appointment(data[1], data[2], data[3], data[4], data[5], data[6]);
                        } else {
                            throw new Exception("Incomplete data fields");
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Skipping line in " + fileName + ": " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.out.println("Error: Could not open file " + fileName);
        }
    }

    public static void readAll() {
        User.users.clear();
        Doctor.doctors.clear();
        Patient.patients.clear();
        Appointment.appointments.clear();
        read("doctors.txt", "Doctor");
        read("patients.txt", "Patient");
        read("appointments.txt", "Appointment");
    }

    public static void saveAll() {
        save("users.txt", User.users);
        save("doctors.txt", Doctor.doctors);
        save("patients.txt", Patient.patients);
        save("appointments.txt", Appointment.appointments);
    }
}
