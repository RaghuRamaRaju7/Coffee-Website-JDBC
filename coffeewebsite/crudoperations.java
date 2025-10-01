package coffeewebsite;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class crudoperations {
    private static final String Driver = "com.mysql.cj.jdbc.Driver";
    private static final String username = "root";
    private static final String password = "root";
    private static final String url = "jdbc:mysql://localhost:3306/raghu?useSSL=false&serverTimezone=UTC";
    private static Connection conn;
    private static PreparedStatement pmst;
    private static Scanner scr = new Scanner(System.in);

    public static void main(String[] args) {
        int ch;
        do {
            getdetails();
            ch = Integer.parseInt(scr.next());
            switch (ch) {
                case 1: login(); break;
                case 2: registration(); break;
                case 3: adduser(); break;
                case 4: deleteuser(); break;
                case 5: modifyuserdetails(); break;
                case 6: getall(); break;
                case 7: getbyemail(); break;
                case 8: System.out.println("Exiting..."); System.exit(0); break;
                default: System.out.println("Invalid operation"); break;
            }
        } while (ch > 0);
    }

    private static void getdetails() {
        System.out.println("\nCoffeeWebsite Operations");
        System.out.println("Choose an Option:");
        System.out.println("\t1. Login");
        System.out.println("\t2. Registration");
        System.out.println("\t3. Add User");
        System.out.println("\t4. Delete User");
        System.out.println("\t5. Modify User Details");
        System.out.println("\t6. Get All User Details");
        System.out.println("\t7. Get User Details by Email");
        System.out.println("\t8. Exit");
        System.out.print("Enter choice: ");
    }


    private static void login() {
        try {
            Class.forName(Driver);
            conn = DriverManager.getConnection(url, username, password);

            System.out.print("Enter email: ");
            String email = scr.next();
            System.out.print("Enter password: ");
            String pass = scr.next();

            String sql = "SELECT * FROM registrationdetails WHERE email=? AND password=?";
            pmst = conn.prepareStatement(sql);
            pmst.setString(1, email);
            pmst.setString(2, pass);
            ResultSet rs = pmst.executeQuery();

            if (rs.next()) {
                System.out.println("Successful login!");
            } else {
                System.out.println("Invalid user.");
            }

            pmst.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void registration() {
        adduser(); 
    }

    private static void adduser() {
        try {
            Class.forName(Driver);
            conn = DriverManager.getConnection(url, username, password);

            String sql = "INSERT INTO registrationdetails(name, email, password) VALUES(?,?,?)";
            pmst = conn.prepareStatement(sql);

            System.out.print("Enter name: ");
            pmst.setString(1, scr.next());
            System.out.print("Enter email: ");
            pmst.setString(2, scr.next());
            System.out.print("Enter password: ");
            pmst.setString(3, scr.next());

            int i = pmst.executeUpdate();
            if (i > 0) System.out.println("Data inserted successfully.");
            else System.out.println("Error inserting data.");

            pmst.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void deleteuser() {
        try {
            Class.forName(Driver);
            conn = DriverManager.getConnection(url, username, password);

            System.out.print("Enter name to delete: ");
            String name = scr.next();

            String sql = "DELETE FROM registrationdetails WHERE name=?";
            pmst = conn.prepareStatement(sql);
            pmst.setString(1, name);

            int i = pmst.executeUpdate();
            if (i > 0) System.out.println("User deleted successfully.");
            else System.out.println("No user found with this name.");

            pmst.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void modifyuserdetails() {
        try {
            Class.forName(Driver);
            conn = DriverManager.getConnection(url, username, password);

            System.out.print("Enter ID to modify: ");
            int id = scr.nextInt();
            System.out.print("Enter new name: ");
            String name = scr.next();
            System.out.print("Enter new email: ");
            String email = scr.next();
            System.out.print("Enter new password: ");
            String pass = scr.next();

            String sql = "UPDATE registrationdetails SET name=?, email=?, password=? WHERE id=?";
            pmst = conn.prepareStatement(sql);
            pmst.setString(1, name);
            pmst.setString(2, email);
            pmst.setString(3, pass);
            pmst.setInt(4, id);

            int i = pmst.executeUpdate();
            if (i > 0) System.out.println("Updated successfully.");
            else System.out.println("No user found with this ID.");

            pmst.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void getall() {
        try {
            Class.forName(Driver);
            conn = DriverManager.getConnection(url, username, password);

            String sql = "SELECT * FROM registrationdetails";
            pmst = conn.prepareStatement(sql);
            ResultSet rs = pmst.executeQuery();

            while (rs.next()) {
                System.out.println("-----------------------");
                System.out.println("ID : " + rs.getInt("id"));
                System.out.println("Name : " + rs.getString("name"));
                System.out.println("Email : " + rs.getString("email"));
                System.out.println("Password : " + rs.getString("password"));
            }

            pmst.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void getbyemail() {
        try {
            Class.forName(Driver);
            conn = DriverManager.getConnection(url, username, password);

            System.out.print("Enter email: ");
            String email = scr.next();

            String sql = "SELECT * FROM registrationdetails WHERE email=?";
            pmst = conn.prepareStatement(sql);
            pmst.setString(1, email);
            ResultSet rs = pmst.executeQuery();

            if (rs.next()) {
                System.out.println("ID : " + rs.getInt("id"));
                System.out.println("Name : " + rs.getString("name"));
                System.out.println("Email : " + rs.getString("email"));
                System.out.println("Password : " + rs.getString("password"));
            } else {
                System.out.println("No user found with this email.");
            }

            pmst.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
