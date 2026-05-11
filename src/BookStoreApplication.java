import com.viji.kathaiyagam.features.auth.signin.SignInView;
import com.viji.kathaiyagam.features.auth.signup.SignUpView;
import com.viji.kathaiyagam.features.util.ConsoleInput;

import javax.sound.midi.SysexMessage;
import java.util.Scanner;

public class BookStoreApplication {
    public static void main(String[] args) {
        System.out.println();
        System.out.println("Welcome To Kathaiyagam");
        showingMenu();
    }

    private static void showingMenu() {
        Scanner scanner = ConsoleInput.getConsoleInput();
        while (true) {
            System.out.println("1. Sign Up");
            System.out.println("2. Sign In");
            System.out.println("3. Exit ");
            System.out.print("Choose On Option:  ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    new SignUpView().init();
                    break;
                case "2":
                    new SignInView().init();
                    break;
                case "3":
                    System.out.println("Thank You Visit for the Kathaiyagam");
                    return;
                default:
                    System.out.println("Invalid  Option. Please try again");
            }
        }
    }
}
