package lab8;

import lab7.factory.pages.AdminDashboardPage;
import lab7.factory.pages.AdminLoginPage;
import lab7.factory.pages.FrontPage;
import lab7.framework.drivers.MyDriver;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertTrue;

public class LogoutSteps {
    private AdminDashboardPage dashboard;
    private FrontPage frontPage;

    @Given("I am logged in to the admin panel")
    public void login() {
        dashboard = new AdminLoginPage().open().loginAs("admin", "password");
        assertTrue(dashboard.isRoomsListDisplayed(), "The rooms page is not displayed");
    }

    @When("I press the Logout button")
    public void logout() {
        frontPage = dashboard.logout();
    }

    @Then("I am returned to the front page")
    public void checkFrontPage() {
        assertTrue(frontPage.isAdminLinkDisplayed(), "The front page is not displayed");
    }

    @After
    public void closeBrowser() {
        MyDriver.quit();
    }
}
