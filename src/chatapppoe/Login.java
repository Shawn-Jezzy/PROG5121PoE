/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapppoe;

/**
 *
 * @author RC_Student_Lab
 */
public class Login {
   
    public String firstName;
    public String lastName;
    public String username;
    public String password;
    public String cellPhoneNumber;
    
    String FirstName;

    public void FirstName(String FirstName) { this.FirstName = FirstName; }
    public void LastName(String lastName) { this.lastName = lastName; }
    public void Username(String username) { this.username = username; }
    public void Password(String password) { this.password = password; }
    public void CellPhoneNumber(String cellPhoneNumber) { this.cellPhoneNumber = cellPhoneNumber; }

    public String checkUserNameMessage() {
        if (username != null && username.contains("_") && username.length() <= 5) {
            return "Username successfully captured.";
        } else {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
    }

    public boolean checkUserName() {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    public String checkPassword() {
        if (checkPasswordMs()) {
            return "Password successfully captured.";
        } else {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
    }

    public boolean checkPasswordMs() {
        if (password == null) return false;
        boolean length = password.length() >= 8;
        boolean capital = password.matches(".*[A-Z].*");
        boolean number = password.matches(".*[0-9].*");
        boolean special = password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*");
        return length && capital && number && special;
    }

    public String checkCellPhoneNumberMessage() {
        if (checkCellPhoneNumber()) {
            return "Cell number successfully captured.";
        } else {
            return "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.";
        }
    }

    public boolean checkCellPhoneNumber() {
        if (cellPhoneNumber == null) return false;
        return cellPhoneNumber.matches("^\\+27[6-8][0-9]{8}$");
    }

    public String registerUser() {
        String userMsg = checkUserNameMessage();
        if (!checkUserName()) return userMsg;

        String passMsg = checkPassword();
        if (!checkPasswordMs()) return passMsg;

        String cellMsg = checkCellPhoneNumberMessage();
        if (!checkCellPhoneNumber()) return cellMsg;

        return "Welcome " + firstName + ", " + lastName + " it is great to see you.";
    }

    public boolean loginUser(String inputUsername, String inputPassword) {
        return username != null && password != null &&
               username.equals(inputUsername) && password.equals(inputPassword);
    }
}
    

