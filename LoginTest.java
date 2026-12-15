
package service;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {

    @BeforeMethod
    public void setup() {

        Registration.resetRegistration();
        Login.resetLoginState();

        Registration registration = new Registration();

        registration.register(
                "Anu",
                "12345",
                "anu@gmail.com"
        );
    }

    @Test
    public void validLoginTest() {

        Login login = new Login();

        boolean result = login.login("Anu", "12345");

        Assert.assertTrue(result);
        Assert.assertTrue(Login.isLoggedIn());
    }

    @Test
    public void invalidLoginTest() {

        Login login = new Login();

        boolean result = login.login("Anu", "wrong");

        Assert.assertFalse(result);
        Assert.assertFalse(Login.isLoggedIn());
    }
}
