/**
 * PROG5121POE - Registration and Login Feature
 * Login class with all required methods for the assignment
 *
 * Cell phone regex research:
 * South African numbers in international format: +27 followed by 9 digits
 */
public class Login {

    // Stored user details after successful registration
    private String username;
    private String password;
    private String phoneNumber;

    // ==================== REQUIRED METHODS ====================

    /**
     * Boolean: checkUserName(String userName)
     * Ensures username contains an underscore (_) and is no more than 5 characters long.
     */
    public boolean checkUserName(String userName) {
        if (userName == null || userName.isEmpty()) {
            return false;
        }
        return userName.contains("_") && userName.length() <= 5;
    }

    /**
     * Boolean: checkPasswordComplexity(String passWord)
     * Password must be:
     * - At least 8 characters long
     * - Contain at least 1 capital letter
     * - Contain at least 1 number
     * - Contain at least 1 special character
     * @param passWord
     * @return 
     */
    public boolean checkPasswordComplexity(String passWord) {
        if (passWord == null || passWord.length() < 8) {
            return false;
        }

        boolean hasCapital = passWord.matches(".*[A-Z].*");
        boolean hasNumber = passWord.matches(".*[0-9].*");
        boolean hasSpecial = passWord.matches(".*[^a-zA-Z0-9].*");

        return hasCapital && hasNumber && hasSpecial;
    }

    /**
     * Boolean: checkCellPhoneNumber(String cellPhoneNumber)
     * Uses regular expression to ensure:
     * - Starts with international country code +27
     * - Followed by exactly 9 digits (total 12 characters)
     * @param cellPhoneNumber
     * @return 
     */
    public boolean checkCellPhoneNumber(String cellPhoneNumber) {
        if (cellPhoneNumber == null) {
            return false;
        }
        // Regex for South African international format: +27 followed by 9 digits
        return cellPhoneNumber.matches("^\\+27[0-9]{9}$");
    }

    /**
     * String: registerUser(String userName, String passWord, String cellPhoneNumber)
     * Returns appropriate message based on validation results
     * @param userName
     * @param passWord
     * @param cellPhoneNumber
     * @return 
     */
    public String registerUser(String userName, String passWord, String cellPhoneNumber) {
        if (!checkUserName(userName)) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }

        if (!checkPasswordComplexity(passWord)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number and a special character.";
        }

        if (!checkCellPhoneNumber(cellPhoneNumber)) {
            return "Cell phone number is incorrectly formatted or does not contain an international code; please correct the number and try again.";
        }

        // All checks passed - register the user
        this.username = userName;
        this.password = passWord;
        this.phoneNumber = cellPhoneNumber;

        return "Username and password successfully captured. Cell number successfully added. User has been registered successfully.";
    }

    /**
     * Boolean: loginUser(String userName, String passWord)
     * Verifies that entered credentials match the registered ones
     */
    public boolean loginUser(String userName, String passWord) {
        if (this.username == null) {
            return false;
        }
        return this.username.equals(userName) && this.password.equals(passWord);
    }

    /**
     * String: returnLoginStatus(boolean isSuccessful)
     * Returns welcome message or error message
     */
    public String returnLoginStatus(boolean isSuccessful) {
        if (isSuccessful && username != null) {
            // Note: Assignment shows <user first name>, <user last name> but we only have one username field.
            // Using the registered username as per common practice in such tasks.
            return "Welcome " + username + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // ==================== GETTERS (Helpful for testing) ====================
    public String getUsername() {
        return username;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}