import java.util.Scanner;
import java.io.*;
import java.util.regex.Pattern;
public class Login extends Register{
    public void loginpage(Scanner scanner){
        while(true){
            System.out.print("Enter Your College Email Id: ");
            String email = scanner.nextLine();
            System.out.print("Enter Your Password: ");
            String password = scanner.nextLine();
            boolean isEmailValid = Pattern.matches("^[a-z0-9._%+-]+@kongu.edu$", email);
            boolean isPasswordValid = Pattern.matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$", password);
            
        
            if (!isEmailValid) {
                    System.out.println("Invalid College Email! Must end with @kongu.edu");
            }
            if (!isPasswordValid) {
                System.out.println("Weak Password! Must be 8+ chars with uppercase, lowercase, and a number.");
            }
            
            boolean loginSuccessful = false;
            try (BufferedReader reader = new BufferedReader(new FileReader("student_details.txt"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] details = line.split("\\|", -1);
                    
                    if (details.length >= 5 && details[1].trim().equalsIgnoreCase(email) && details[4].trim().equals(password.trim())) {
                        loginSuccessful = true;
                        break;
                    }
                }
            } 
            catch(FileNotFoundException e) {
                System.out.println("Error during login: Invalid Email or Password. Please register first." );
            }
            catch(IOException e) {
                System.out.println("Error during login: " + e.getMessage());
            }
            
            if(loginSuccessful) {
                System.out.println("Login successful!");
                break;
            } 
            else{
                System.out.println("Invalid Email or Password");
                System.out.print("Forgot Password? (yes/no): ");
                String forgotPassword = scanner.nextLine();

                if(forgotPassword.equalsIgnoreCase("yes")) {
                    System.out.print("Enter Your College Email Id: ");
                    String forgotEmail = scanner.nextLine();
                    boolean found = false;
                    try (BufferedReader reader = new BufferedReader(new FileReader("student_details.txt"))) {
                        String line;
                        while ((line = reader.readLine()) != null) {
                            String[] details = line.split("\\|", -1);
                            if (details.length >= 5 && details[1].trim().equalsIgnoreCase(forgotEmail)) {
                                found = true;
                                break;
                            }
                        }
                    } catch (IOException e) {
                        System.out.println("Error during password reset: " + e.getMessage());
                    }
                    if (found) {
                        resetPassword(forgotEmail, scanner);
                    } else {
                        System.out.println("Email not found.Register first.");
                        registration(scanner);
                    }
                }
                if(forgotPassword.equalsIgnoreCase("no")) {
                    System.out.println("Please try logging in again.");
                }
            }
        }
    }
    public void resetPassword(String email, Scanner scanner) {
        boolean emailFound = false;
        StringBuilder updatedContent = new StringBuilder();
        
        try (BufferedReader reader = new BufferedReader(new FileReader("student_details.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split("\\|", -1);
                if (details.length >= 5 && details[1].trim().equalsIgnoreCase(email)) {
                    emailFound = true;
                    System.out.print("Enter New Password: ");
                    String newPassword = scanner.nextLine();
                    boolean isPasswordValid = Pattern.matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$", newPassword);
                    
                    if (!isPasswordValid) {
                        System.out.println("Weak Password! Must be 8+ chars with uppercase, lowercase, and a number.");
                        return;
                    }
                    
                    details[4] = newPassword; 
                    line = String.join("|", details); 
                }
                updatedContent.append(line).append(System.lineSeparator());
            }
        } catch (IOException e) {
            System.out.println("Error during password reset: " + e.getMessage());
            return;
        }
        
        if (emailFound) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("student_details.txt"))) {
                writer.write(updatedContent.toString());
                System.out.println("Password reset successful!");
            } catch (IOException e) {
                System.out.println("Error during password reset: " + e.getMessage());
            }
        } else {
            System.out.println("Email not found. Please register first.");
        }
    }
}
