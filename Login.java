package service;

public class Login implements LoginOperations {

    private static boolean loggedIn = false;

    @Override
    public boolean login(String username, String password) {

        loggedIn = false;

        User user = Registration.getRegisteredUser();

        if (user != null
                && user.getUsername().equals(username)
                && user.getPassword().equals(password)) {

            loggedIn = true;
            return true;
        }

        return false;
    }

    public static boolean isLoggedIn() {
        return loggedIn;
    }

    public static void endSession() {
        loggedIn = false;
    }

    static void resetLoginState() {
        loggedIn = false;
    }
}