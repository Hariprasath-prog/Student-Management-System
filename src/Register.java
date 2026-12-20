import java.util.*;
import java.io.*;
import java.nio.file.Files;    
import java.util.regex.Pattern;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
public class Register {

    protected String email;
    protected String password;
    protected String name;
    protected String dob, roll_no, department;
    protected static final String FILE_NAME = "student_details.txt";

    public void registration(Scanner scanner){
        String emailRegex = "^[a-z0-9._%+-]+@kongu.edu$";
        
        String passwordRegex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$";
        
        System.out.print("Enter your roll number: ");
        roll_no = scanner.nextLine();
        System.out.print("Enter name: ");
        name = scanner.nextLine();
        System.out.print("Enter College Email ID: ");
        email = scanner.nextLine();
        System.out.print("Enter DOB (DD-MM-YYYY): ");
        dob = scanner.nextLine();
        System.out.print("Enter Department: ");
        department = scanner.nextLine();
        System.out.print("Enter Password: ");
        password = scanner.nextLine();
        boolean isEmailValid = Pattern.matches(emailRegex, email);
        boolean isPasswordValid = Pattern.matches(passwordRegex, password);
        boolean isDobValid = validateDob(dob);

        
        try{
            if (isEmailValid && isPasswordValid && isDobValid) {
                System.out.println("Login credentials format is valid!");
                validateName(name);
                validateRollNumber(roll_no);
                saveDetails();
                System.out.println("Registration successful!");
                System.out.println("Student registeration completed successfully.");
            } 
            else {
                if (!isEmailValid) {
                    System.out.println("Invalid College Email! Must end with @kongu.edu");
            }
                if (!isPasswordValid) {
                    System.out.println("Weak Password! Must be 8+ chars with uppercase, lowercase, and a number.");
            }
            if (!isDobValid) {
                System.out.println("Invalid Date of Birth! Must be in DD-MM-YYYY format.");
            }
    
            }
            
        }
        catch(NameAlreadyExistsException e){
            System.out.println("Error during registration: " + e.getMessage());
        }
        catch(RollNumberAlreadyExistsException e){
            System.out.println("Error during registration: " + e.getMessage());
        }
        catch(IOException e){
            System.out.println("Error during registration: " + e.getMessage());
        }
        catch(Exception e){
            System.out.println("Error during registration: " + e.getMessage());
        }
        
    }

    static class NameAlreadyExistsException extends Exception {
        public NameAlreadyExistsException(String message) {
            super(message);
        }
    }
    public void validateName(String name) throws NameAlreadyExistsException, IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            file.createNewFile();
        }
        List<String> records = Files.readAllLines(file.toPath());
        for (String record : records) {
            String[] details = record.split("\\|", -1);

            if (details[0].equalsIgnoreCase(name)) {
                throw new NameAlreadyExistsException("Student name is already registered!");
            }
        }
      
    }
    public void saveDetails() throws IOException {
         BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true));
        writer.write(name + "|" + email + "|" + dob + "|" + roll_no + "|" + department + "|"  + password + "\n");
        writer.close();
    }
    public static boolean validateDob(String dob){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        try {
            LocalDate date = LocalDate.parse(dob, formatter);
            if(date.isAfter(LocalDate.now())) {
                return false; 
            }
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
    public static class RollNumberAlreadyExistsException extends Exception {
        public RollNumberAlreadyExistsException(String message) {
            super(message);
        }
    }
    public void validateRollNumber(String roll_no) throws RollNumberAlreadyExistsException, IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            file.createNewFile();
        }
        List<String> records = Files.readAllLines(file.toPath());
        for (String record : records) {
            String[] details = record.split("\\|", -1);
                if (details.length >= 6 &&details[3].trim().equalsIgnoreCase(roll_no)) {
                    throw new RollNumberAlreadyExistsException("Roll number is already registered!");
                }
        }
    }
}
