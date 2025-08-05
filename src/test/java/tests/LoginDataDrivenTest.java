package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import utils.BaseTest;
import utils.DataProviderUtil;

public class LoginDataDrivenTest extends BaseTest {

    @Test(dataProvider = "datosLogin", dataProviderClass = DataProviderUtil.class)
    public void loginConDatosMultiples(String usuario, String contrasena) {
        driver.get("https://the-internet.herokuapp.com/login");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername(usuario);
        loginPage.enterPassword(contrasena);
        loginPage.clickLogin();

        String mensaje = loginPage.getMessage();
        Assert.assertTrue(mensaje.contains("You logged into a secure area!")
                       || mensaje.contains("Your username is invalid!")
                       || mensaje.contains("Your password is invalid!"));
    }
}

