import java.util.Random;

public class PasswordGenerator {
    static Random random = new Random();
    static StringBuilder password = new StringBuilder();
    static StringBuilder values = new StringBuilder();



    static String generatePassword(int length, int menuItem) {
        if (menuItem == 1) {
            values.append("1234567890qwertyuiopasdfghjklzxcvbnm");
        }
        else if (menuItem == 2) {
            values.append("~`!@#$%^&*()_+|?/:");
        }
        else if (menuItem == 3) {
            values.append("1234567890qwertyuiopasdfghjklzxcvbnm~`!@#$%^&*()_+|?/:");
        }
        else  {
            throw new Error("This menu item is not working");
        }


        for (int i = 0; i < length; i++) {
            password.append(values.charAt(random.nextInt(values.length())));
        }

        values = new StringBuilder();
        return password.toString();
    }
}
