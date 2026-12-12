package lab7.factory;

import lab7.factory.pages.AdminDashboardPage;
import lab7.factory.pages.AdminLoginPage;
import lab7.framework.drivers.MyDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class AdminLoginTest {

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        MyDriver.quit();
    }

    @Test
    public void loginWithValidCredentials() {
        AdminDashboardPage dashboard = new AdminLoginPage()
                .open()
                .loginAs("admin", "password");

        assertTrue(dashboard.isRoomsListDisplayed(), "The rooms page is not displayed");
    }

    @Test
    public void loginWithInvalidCredentials() {
        AdminLoginPage loginPage = new AdminLoginPage()
                .open()
                .loginWithWrongCredentials("admin", "wrongpass");

        assertTrue(loginPage.isErrorMessageDisplayed(), "The error message is not displayed");
        assertEquals(loginPage.getErrorMessageText(), "Invalid credentials");
    }
}
