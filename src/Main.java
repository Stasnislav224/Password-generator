import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        while (true) {
            try {

                int menuItem = Integer.parseInt(menu());

                if (menuItem == 4) {
                    break;
                }

                System.out.print("Enter length your password: ");
                System.out.println("");

                int passwordLength = input.nextInt();


                if (passwordLength <= 0) {
                    System.out.println("Password length must be greater than 0.");
                    throw new IllegalArgumentException("Password length must be greater than 0.");
                }

                System.out.println("Password 1: " + PasswordGenerator.generatePassword(passwordLength, menuItem));
                System.out.println("Password 2: " + PasswordGenerator.generatePassword(passwordLength, menuItem));
                System.out.println("Password 3: " + PasswordGenerator.generatePassword(passwordLength, menuItem));
                System.out.println("");


            } catch (Exception e) {
                System.err.println(e.getMessage());
                input.nextLine();
            }
        }
    }


    static String menu() {
        Scanner input = new Scanner(System.in);

        System.out.println("1. password with a mix of characters and numbers");
        System.out.println("2. password with special characters");
        System.out.println("3. password with all characters and numbers");
        System.out.println("4. exit");
        System.out.print("Enter your choice: ");

        try {
            return input.nextLine();
        } catch (Exception e) {
            System.err.println(e.getMessage());
            input.nextLine();
            return null;
        }
    }
}