
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        HospitalSystem hs = new HospitalSystem();
        System.out.println("Welcome to Hospital System");
        while (true) {
            System.out.println("1. Login as Admin");
            System.out.println("2. Login as Doctor");
            System.out.println("3. Login as Patient");
            System.out.println("4. Exit ");
            int input;
            try {
                String line = read.next();
                input = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input! Please enter a number (1-4).");
                read.nextLine();
                continue;
            }
            if (input == 1) {
                System.out.println("Input your username: ");
                String username = read.next();
                System.out.println("Input your password: ");
                String password = read.next();
                Admin a = hs.loginAdmin(username, password);
                if (a != null) {
                    hs.admin(a, read);
                    break;
                } else {
                    System.out.println("Error: Invalid username or password!");
                }
            } else if (input == 2) {
                System.out.println("Input your username: ");
                String username = read.next();
                System.out.println("Input your password: ");
                String password = read.next();
                Doctor d = hs.loginDoctor(username, password);
                if (d != null) {
                    hs.doctor(d, read);
                    break;
                } else {
                    System.out.println("Error: Invalid username or password!");
                }
            } else if (input == 3) {
                System.out.println("Input your username: ");
                String username = read.next();
                System.out.println("Input your password: ");
                String password = read.next();
                Patient p = hs.loginPatient(username, password);
                if (p != null) {
                    hs.patient(p, read);
                    break;
                } else {
                    System.out.println("Error: Invalid username or password!");
                }
            } else if (input == 4) {
                System.out.println("Exit the program sucssesfuly.");
                break;
            } else {
                System.out.println("Invalid input. Try again.");
            }
        }
    }
}
