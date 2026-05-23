
import java.util.*;

public class HospitalSystem {

    HospitalSystem() {
        FileManager.readAll();
        Admin a1 = new Admin("Fares", "A001", "fares_othman", "fares123", "01500800740");
    }

    public Admin loginAdmin(String username, String password) {
        for (Admin A : Admin.admins) {
            if (A.getUsername().equals(username) && A.getPassword().equals(password)) {
                return A;
            }
        }
        return null;
    }

    public Doctor loginDoctor(String username, String password) {
        for (Doctor D : Doctor.doctors) {
            if (D.getUsername().equals(username) && D.getPassword().equals(password)) {
                return D;
            }
        }
        return null;
    }

    public Patient loginPatient(String username, String password) {
        for (Patient P : Patient.patients) {
            if (P.getUsername().equals(username) && P.getPassword().equals(password)) {
                return P;
            }
        }
        return null;
    }

    public void admin(Admin a, Scanner read) {
        System.out.println("Login Successfuly. Welcome " + a.getName());
        while (true) {
            adminMenu();
            int input;
            try {
                String line = read.next();
                input = Integer.parseInt(line);
                read.nextLine();
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input! Please enter a number (1-12).");
                read.nextLine();
                continue;
            }
            if (input == 1) {
                System.out.println("Enter Doctor Details\nname,id,username,password,phoneNumber,Specialization,Department: ");
                String Details = read.nextLine();
                String[] data = Details.split(",");
                if (data.length == 7) {
                    try {
                        a.addDoctor(data[0], data[1], data[2], data[3], data[4], data[5], data[6]);
                        System.out.println("Doctor " + data[0] + " has been added successfully and saved to file");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                } else {
                    System.out.println("Incomplete data fields.");
                }
            } else if (input == 2) {
                System.out.println("Enter Patient Details\nname,id,username,password,phoneNumber,age,gender: ");
                String Details = read.nextLine();
                String[] data = Details.split(",");
                if (data.length == 7) {
                    try {
                        a.addPatient(data[0], data[1], data[2], data[3], data[4], Integer.parseInt(data[5]), data[6]);
                        System.out.println("Patient " + data[0] + " has been added successfully and saved to file");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                } else {
                    System.out.println("Incomplete data fields.");
                }
            } else if (input == 3) {
                System.out.println("Input Patient Id: ");
                String patientId = read.next();
                System.out.println("Input Doctor Id: ");
                String doctorId = read.next();
                try {
                    a.AssignPatientToDoctor(patientId, doctorId);
                    System.out.println("Patient has been Assigned to the Doctor successfully");
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (input == 4) {
                System.out.println("Enter Appointment Details\nAppointmentID,DoctorID,PatientID,date,time: ");
                String Details = read.nextLine();
                String[] data = Details.split(",");
                if (data.length == 5) {
                    try {
                        a.addAppointment(data[0], data[1], data[2], data[3], data[4]);
                        System.out.println("Appointment " + data[0] + " has been added successfully and saved to file");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                } else {
                    System.out.println("Incomplete data fields.");
                }
            } else if (input == 5) {
                try {
                    a.viewAllDoctors();
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (input == 6) {
                try {
                    a.viewAllPatients();
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (input == 7) {
                try {
                    a.viewAllAppointments();
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (input == 8) {
                System.out.println("Input Patient ID: ");
                String id = read.next();
                Patient p = a.searchPatient(id);
                if (p != null) {
                    p.displayProfile();
                } else {
                    System.out.println("Error: Could not find Patient with the provided ID!");
                }
            } else if (input == 9) {
                System.out.println("Input Doctor ID: ");
                String id = read.next();
                Doctor d = a.searchDoctor(id);
                if (d != null) {
                    d.displayProfile();
                } else {
                    System.out.println("Error: Could not find Doctor with the provided ID!");
                }
            } else if (input == 10) {
                a.generateReports();
            } else if (input == 11) {
                try {
                    a.saveData();
                    System.out.println("Data have been saved sucssesfuly.");
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (input == 12) {
                System.out.println("Exit the program sucssesfuly.");
                break;
            } else {
                System.out.println("Invalid input. Try again.");
            }
        }
    }

    public void doctor(Doctor d, Scanner read) {
        System.out.println("Login Successfuly. Welcome " + d.getName());
        while (true) {
            doctorMenu();
            int input;
            try {
                String line = read.next();
                input = Integer.parseInt(line);
                read.nextLine();
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input! Please enter a number (1-5).");
                read.nextLine();
                continue;
            }
            if (input == 1) {
                d.displayProfile();
            } else if (input == 2) {
                try {
                    d.viewDoctorPatients();
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (input == 3) {
                try {
                    d.viewDoctorAppointments();
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (input == 4) {
                System.out.println("Input Appointment ID: ");
                String AppointmentID = read.next();
                System.out.println("Input new status: ");
                String status = read.next();
                try {
                    d.updateStatus(AppointmentID, status);
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (input == 5) {
                System.out.println("Exit the program sucssesfuly.");
                break;
            } else {
                System.out.println("Invalid input. Try again.");
            }
        }
    }

    public void patient(Patient p, Scanner read) {
        System.out.println("Login Successfuly. Welcome " + p.getName());
        while (true) {
            patientMenu();
            int input;
            try {
                String line = read.next();
                input = Integer.parseInt(line);
                read.nextLine();
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input! Please enter a number (1-6).");
                read.nextLine();
                continue;
            }
            if (input == 1) {
                p.displayProfile();
            } else if (input == 2) {
                try {
                    p.viewAssignedDoctor();
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (input == 3) {
                try {
                    p.viewPatientAppointments();
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (input == 4) {
                System.out.println("Enter Appointment Details\nAppointmentID,date,time: ");
                String Details = read.nextLine();
                String[] data = Details.split(",");
                if (data.length == 3) {
                    try {
                        p.book(data[0], data[1], data[2]);
                        System.out.println("Appointment " + data[0] + " has been added successfully and saved to file");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                } else {
                    System.out.println("Incomplete data fields.");
                }
            } else if (input == 5) {
                System.out.println("Input Appointment ID: ");
                String id = read.next();
                try {
                    p.cancelAppointment(id);
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (input == 6) {
                System.out.println("Exit the program sucssesfuly.");
                break;
            } else {
                System.out.println("Invalid input. Try again.");
            }
        }
    }

    public void adminMenu() {
        System.out.println("1. Add Doctor");
        System.out.println("2. Register Patient");
        System.out.println("3. Assign Patient to Doctor");
        System.out.println("4. Create Appointment");
        System.out.println("5. View All Doctors");
        System.out.println("6. View All Patients");
        System.out.println("7. View All Appointments");
        System.out.println("8. Search Patient by ID");
        System.out.println("9. Search Doctor by ID");
        System.out.println("10. Generate Reports");
        System.out.println("11. Save Data");
        System.out.println("12. Logout");
    }

    public void doctorMenu() {
        System.out.println("1. View My Profile");
        System.out.println("2. View Assigned Patients");
        System.out.println("3. View My Appointments");
        System.out.println("4. Update Appointment Status");
        System.out.println("5. Logout");
    }

    public void patientMenu() {
        System.out.println("1. View My Profile");
        System.out.println("2. View Assigned Doctor");
        System.out.println("3. View My Appointments");
        System.out.println("4. Book Appointment");
        System.out.println("5. Cancel Appointment");
        System.out.println("6. Logout");
    }
}
