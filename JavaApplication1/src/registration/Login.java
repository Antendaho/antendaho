package registration;

public class Login {
    private String enteredUsername;
    private String enteredPassword;

    
    // Rule check for usernames:
    // Accepts only short identifiers (max 5 chars) that include an underscore.
    public static boolean checkUserName(String userName) {
        return userName != null && userName.contains("_") && userName.length() <= 5;
    }

    
    // Password policy enforcement:
    // A strong password must be at least 8 characters and contain
    // a capital letter, a numeric digit, and a non-alphanumeric symbol.
    public static boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) return false;
        boolean hasNum = false, hasCap = false, hasSchar = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasCap = true;
            if (Character.isDigit(c)) hasNum = true;
            if (!Character.isLetterOrDigit(c)) hasSchar = true;
        }
        return hasNum && hasCap && hasSchar;
    }

    
    // South African mobile number validation:
    // Must start with +27 and contain exactly nine numeric digits after it.
    public static boolean checkCellPhoneNumber(String num) {
        return num != null && num.matches("^\\+27[0-9]{9}$");
    }

    
    // Registration workflow:
    // Ensures that username, password, and phone number all satisfy their rules.
    // Returns a feedback message indicating the first issue found, or success if all checks pass.
    public String registerUser(String username, String password, String phoneNumber) {
        boolean usernameValid = checkUserName(username);
        boolean passwordValid = checkPasswordComplexity(password);
        boolean phoneValid = checkCellPhoneNumber(phoneNumber);

        if (!usernameValid) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        } else if (!passwordValid) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        } else if (!phoneValid) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        } else {
            return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.\nUser registered successfully.";
        }
    }

    
    // Authentication process:
    // Confirms that the provided login details match the stored registration records.
    public boolean loginUser() {
        return enteredUsername != null && enteredPassword != null &&
                enteredUsername.equals(Registration.getUserName()) &&
                enteredPassword.equals(Registration.getPassword());
    }
    
    
    // Login outcome:
    // Returns a personalized greeting on success, or an error message on failure.
    public String returnLoginStatus() {
        if (loginUser()) {
            return "Welcome " + Registration.getFirstName() + ", " +
                   Registration.getLastName() + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    
    // Capture user input for login credentials
    public void setEnteredUsername(String username) { this.enteredUsername = username; }
    public void setEnteredPassword(String password) { this.enteredPassword = password; }
}