/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chatapppoe;
import javax.swing.JOptionPane;
import org.json.simple.parser.ParseException;

/**
 *
 * @author RC_Student_Lab
 */
public class ChatAPPpoe {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Login login = new Login();

        login.FirstName(JOptionPane.showInputDialog(null, "Enter first name:"));
        login.LastName(JOptionPane.showInputDialog(null, "Enter last name:"));
        login.Username(JOptionPane.showInputDialog(null, "Enter username:"));
        login.Password(JOptionPane.showInputDialog(null, "Enter password:"));
        login.CellPhoneNumber(JOptionPane.showInputDialog(null, "Enter cell phone number (+27_):"));

        String regMsg = login.registerUser();
        JOptionPane.showMessageDialog(null, regMsg);

        if (!regMsg.startsWith("Welcome")) {
            JOptionPane.showMessageDialog(null, "Registration failed. Exiting...");
            System.exit(0);
        }

        String inputUser = JOptionPane.showInputDialog(null, "Please log in:\nUsername:");
        String inputPass = JOptionPane.showInputDialog(null, "Password:");

        boolean loginSuccess = login.loginUser(inputUser, inputPass);
        if (!loginSuccess) {
            JOptionPane.showMessageDialog(null, "Login failed. Please restart.");
            System.exit(0);
        }

        JOptionPane.showMessageDialog(null,
                "Login successful! Welcome to QuickChat Messaging, " + login.firstName + "!");

        // === PART 2: MESSAGE FEATURES ===
        Message msgApp = new Message();

        String menu;
        do {
            menu = JOptionPane.showInputDialog("""
                                               --- QuickChat Menu ---
                                               1. Create and Send Messages
                                               2. Show Stored Messages
                                               3. Exit""");

            if (menu == null) break;

            switch (menu) {
                case "1" -> msgApp.runMessageFeature();
                case "2" -> msgApp.showStoredMessages();
                case "3" -> {
                    JOptionPane.showMessageDialog(null, "Goodbye " + login.firstName + "!");
                    System.exit(0);
                }
                default -> JOptionPane.showMessageDialog(null, "Invalid choice. Try again.");
            }
        } while (true);
    }
  }
    

