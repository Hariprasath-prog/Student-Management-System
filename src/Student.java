import java.util.*;
import java.io.*;
import java.util.regex.Pattern;
public class Student{
    protected String email, password;
    public void studentDetails(Scanner scanner) {
        System.out.print("Enter Your College Email Id: ");
        email = scanner.nextLine();
        System.out.print("Enter Your Password: ");
        password = scanner.nextLine();
        boolean isEmailValid = Pattern.matches("^[a-z0-9._%+-]+@kongu.edu$", email);
        boolean isPasswordValid = Pattern.matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$", password);
        if (!isEmailValid) {
            System.out.println("Invalid College Email! Must end with @kongu.edu");
            return;
        }
        if (!isPasswordValid) {
            System.out.println("Invalid Password! Must be 8+ chars with uppercase, lowercase, and a number.");
            return;
        }
        
        boolean studentFound = false;
        try (BufferedReader reader = new BufferedReader(new FileReader("student_details.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split("\\|", -1);
                if (details.length >= 6 && details[1].trim().equalsIgnoreCase(email) && details[5].trim().equalsIgnoreCase(password)) {
                    studentFound = true;
                    System.out.println("Student Details:");
                    System.out.println("Roll Number: " + details[3]);
                    System.out.println("Name: " + details[0]);
                    System.out.println("Email: " + details[1]);
                    System.out.println("Department: " + details[4]);
                    break;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Student details file not found.");
        } catch (IOException e) {
            System.out.println("Error reading student details: " + e.getMessage());
        }
        
        if (!studentFound) {
            System.out.println("No student found with the provided email.");
        }
    }
}
