
import java.util.*;

public abstract class User {

    protected String name;
    protected String id;
    protected String username;
    protected String password;
    protected String phoneNumber;

    public static int userCount;
    public static ArrayList<User> users = new ArrayList<>();

    public User(String name, String id, String username, String password, String phoneNumber) {
        if (name == null || name.equals("") || id == null || id.equals("") || username == null || username.equals("") || password == null || password.equals("") || phoneNumber == null || phoneNumber.equals("")) {
            throw new IllegalArgumentException("Error: Wrong data!");
        }
        for (User u : users) {
            if (u.getId().equalsIgnoreCase(id)) {
                throw new IllegalArgumentException("Error: ID is already taken!");
            }
            if (u.getUsername().equalsIgnoreCase(username)) {
                throw new IllegalArgumentException("Error: Username is already taken!");
            }
        }
        this.name = name;
        this.id = id;
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;
        users.add(this);
        userCount++;
    }

    @Override
    public String toString() {
        return name + "," + id + "," + username + "," + password + "," + phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void displayProfile() {
        System.out.println("Name: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("Phone Number: " + getPhoneNumber());
    }
}
