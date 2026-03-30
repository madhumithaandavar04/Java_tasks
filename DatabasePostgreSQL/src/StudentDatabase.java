import java.sql.*;
import java.util.concurrent.CompletableFuture;
import java.util.Scanner;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class StudentDatabase {
    private static String URL, USER, PASSWORD;
    static {
        loadConfig();
    }
    private static void loadConfig() {
        Properties prop = new Properties();
        try (FileInputStream input = new FileInputStream("dbconfig.properties")) {
            prop.load(input);
            URL = prop.getProperty("student.db.url");
            USER = prop.getProperty("student.db.user");
            PASSWORD = prop.getProperty("student.db.password");
        } catch (IOException e) {
            System.err.println("Configuration error: dbconfig.properties not found!");
        }
    }
    public static void main(String[] args) {
        boolean running = true;
        try(Scanner scanner = new Scanner(System.in)) {
            while (running) {
                System.out.println("--- STUDENT MANAGEMENT SYSTEM ---");
                System.out.println("1. View Student Report (Marks & Attendance)");
                System.out.println("2. Exit");
                System.out.print("Choice: ");
                int choice = scanner.nextInt();
                if (choice == 1) {
                    System.out.print("Enter Student ID: ");
                    int studentId = scanner.nextInt();
                    generateFullReport(studentId);
                } else if (choice == 2) {
                    running = false;
                    System.out.println("Thank you");
                } else {
                    System.out.println("Invalid Option.");
                }
            }
        }
    }
    private static void generateFullReport(int studentId) {
        /*
         * check if student exists */
        if (!studentExists(studentId)) {
            System.out.println("Error: Student ID " + studentId + " not found!");
            return;
        }
        System.out.println("\n--- Report for ID: " + studentId + " ---");
        /*
         *  mark task to get mark details*/
        CompletableFuture<String> marksTask = CompletableFuture.supplyAsync(() -> {
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
                String sql = "SELECT MAX(marks) as HIGHEST, avg(marks) as AVERAGE FROM student_marks WHERE student_id=?";
                try(PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, studentId);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        return String.format("Marks Report:\n Highest Mark: %d\n Average Score: %.2f",
                                rs.getInt("HIGHEST"), rs.getDouble("AVERAGE"));
                    }
                }
            } catch (SQLException e) {
                return "Error occur in marksTask: " + e.getMessage();
            }
            return "No marks found.";
        });
        /*
         * attendance task to get attendance details */
        CompletableFuture<String> attendanceTask = CompletableFuture.supplyAsync(() -> {
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
                String sql = "SELECT total_days, present_days FROM student_attendance WHERE student_id=?";
                try(PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, studentId);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        int total = rs.getInt("total_days");
                        int present = rs.getInt("present_days");
                        int percent = (present * 100) / total;
                        String status = (percent > 40) ? "Healthy" : "Bad";
                        return String.format("Attendance Report:\n Percentage: %d%%\n Eligibility: %s",
                                percent, status);
                    }
                }
            } catch (SQLException e) {
                return "Attendance Task Error: " + e.getMessage();
            }
            return "No attendance records found.";
        });
        /** waiting for both operations done*/
        CompletableFuture.allOf(marksTask, attendanceTask).join();
        try {
            System.out.println("---------------------------------");
            marksTask.thenAccept(System.out::println);
            System.out.println(attendanceTask.get());
            System.out.println("---------------------------------");
        } catch (Exception e) {
            System.out.println("Error retrieving results : " + e.getMessage());
        }
    }
    private static boolean studentExists(int id) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            try(PreparedStatement ps = conn.prepareStatement("SELECT name FROM student_personal WHERE student_id=?")) {
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    System.out.println("Student Name: " + rs.getString("name"));
                    return true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }
        return false;
    }
}
