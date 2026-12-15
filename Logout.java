package service;

public class Logout {

    public boolean logout() {

        if (Login.isLoggedIn()) {

            Login.endSession();

            return true;
        }

        return false;
    }
}