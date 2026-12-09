import java.util.Scanner;
import java.io.*;
import java.util.regex.Pattern;
public class Login extends Register{
    public void loginpage(Scanner scanner){
        System.out.print("Enter Your College Email Id: ");
        String email = scanner.nextLine();
        System.out.print("Enter Your Password: ");
        String password = scanner.nextLine();
        boolean isEmailValid = Pattern.matches("^[a-z0-9._%+-]+@kongu.edu$", email);
        boolean isPasswordValid = Pattern.matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$", password);
        
        
    }
}
