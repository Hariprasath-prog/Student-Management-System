import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
         System.out.println("====================================================================");
         System.out.println("                     Student Management System");
         System.out.println("====================================================================");
         boolean running = true;
         while (running) {
            System.out.println("1. Register Student");
            System.out.println("2. Login Student");
            System.out.println("3. Info Student Details");

            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            if(!scanner.hasNextLine()) {
                System.out.println("Input ended.exiting...");
                break;
            }
            String input = scanner.nextLine().trim();
            int choice;

            try{
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }
            switch (choice) {
                case 1:
                        System.out.println("====================================================================");
                        System.out.println("                     Student Registration");
                        System.out.println("====================================================================");
                        Register register = new Register();
                        register.registration(scanner);
                        break;
                case 2:
                        System.out.println("====================================================================");
                        System.out.println("                     Student Login");
                        System.out.println("====================================================================");
                        Login login = new Login();
                        login.loginpage(scanner);
                        break;
                case 3:
                        System.out.println("====================================================================");
                        System.out.println("                     Student Details");
                        System.out.println("====================================================================");
                        Student student = new Student();
                        student.studentDetails(scanner);
                        break;
                case 4:
                        running = false;
                        System.out.println("Exiting...");
                        break;
                default:
                        System.out.println("Invalid choice! Please enter a valid option.");
            }
         }
         scanner.close();
    }
}
