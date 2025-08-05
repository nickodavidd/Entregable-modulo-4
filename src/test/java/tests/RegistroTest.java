package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.RegisterPage;
import utils.BaseTest;

public class RegistroTest extends BaseTest {

    @Test(dataProvider = "registroDatos")
    public void testRegistro(String email, String password, String confirmPassword) {
        driver.get("https://practicetestautomation.com/practice-test-login/ "); 
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.registrar(email, password, confirmPassword);
       
    }

    @DataProvider(name = "registroDatos")
    public Object[][] registroDatos() {
        return new Object[][] {
            {"usuario1@email.com", "Pass1234!", "Pass1234!"},
            {"usuario2@email.com", "123", "123"},
            {"usuario3@email.com", "Password!", "Password!"},
            {"", "Password!", "Password!"},
            {"usuario5@email.com", "", ""},
            {"usuario6@email.com", "Pass123!", "Different123!"}
        };
    }
}