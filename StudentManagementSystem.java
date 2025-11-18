import java.sql.*;
import java.util.Scanner;

public class StudentManagementSystem {

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/sms", "root", "Modi@3006");

            while (true) {
                System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        viewStudents();
                        break;
                    case 3:
                        updateStudent();
                        break;
                    case 4:
                        deleteStudent();
                        break;
                    case 5:
                        System.out.println("Exiting...");
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice!");
                }
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private static void addStudent() throws Exception {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Course: ");
        String course = sc.next();

        System.out.print("Enter City: ");
        String city = sc.next();

        System.out.print("Enter Total Marks: ");
        int marks = sc.nextInt();

        System.out.print("Enter Phone: ");
        String phone = sc.next();

        String sql = "INSERT INTO students VALUES (?,?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, course);
        ps.setString(4, city);
        ps.setInt(5, marks);
        ps.setString(6, phone);

        int result = ps.executeUpdate();

        if (result > 0)
            System.out.println("Student added successfully!");
        else
            System.out.println("Insert failed!");
    }

    private static void viewStudents() throws Exception {
        String sql = "SELECT * FROM students";
        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        System.out.println("\nID\tName\tCourse\tCity\tMarks\tPhone");
        System.out.println("--------------------------------------------------");

        while (rs.next()) {
            System.out.println(
                    rs.getInt(1) + "\t"
                            + rs.getString(2) + "\t"
                            + rs.getString(3) + "\t"
                            + rs.getString(4) + "\t"
                            + rs.getInt(5) + "\t"
                            + rs.getString(6));
        }
    }

    private static void updateStudent() throws Exception {

        System.out.print("Enter Student ID to Update: ");
        int id = sc.nextInt();

        System.out.println("1. Update Name");
        System.out.println("2. Update Course");
        System.out.println("3. Update City");
        System.out.println("4. Update Marks");
        System.out.println("5. Update Phone");
        System.out.print("Enter field to update: ");
        int ch = sc.nextInt();

        String field = "";
        String newValue = "";
        int newMarks = 0;

        switch (ch) {
            case 1:
                field = "name";
                System.out.print("Enter new name: ");
                newValue = sc.next();
                break;

            case 2:
                field = "course";
                System.out.print("Enter new course: ");
                newValue = sc.next();
                break;

            case 3:
                field = "city";
                System.out.print("Enter new city: ");
                newValue = sc.next();
                break;

            case 4:
                field = "total_marks";
                System.out.print("Enter new marks: ");
                newMarks = sc.nextInt();
                break;

            case 5:
                field = "phone";
                System.out.print("Enter new phone: ");
                newValue = sc.next();
                break;

            default:
                System.out.println("Invalid option");
                return;
        }

        String sql = "UPDATE students SET " + field + "=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        if (field.equals("total_marks"))
            ps.setInt(1, newMarks);
        else
            ps.setString(1, newValue);

        ps.setInt(2, id);

        int result = ps.executeUpdate();

        if (result > 0)
            System.out.println("Student updated successfully!");
        else
            System.out.println("Update failed!");
    }

    private static void deleteStudent() throws Exception {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM students WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int result = ps.executeUpdate();

        if (result > 0)
            System.out.println("Student deleted successfully!");
        else
            System.out.println("Delete failed!");
    }
}
