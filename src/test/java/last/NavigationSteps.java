package last;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lab7.factory.pages.AdminDashboardPage;
import lab7.factory.pages.AdminLoginPage;
import lab7.factory.pages.FrontPage;
import lab7.factory.pages.MessagesPage;
import lab7.framework.drivers.MyDriver;
import lab7.framework.utils.Waiters;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import java.time.Duration;
import java.util.Set;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class NavigationSteps {
    private static final Duration TIMEOUT = Duration.ofSeconds(15);

    private FrontPage frontPage;
    private AdminLoginPage loginPage;
    private AdminDashboardPage dashboard;
    private MessagesPage messagesPage;
    private Set<String> originalWindows;
    private String originalWindow;

    private static WebDriver driver() {
        return MyDriver.getDriver();
    }

    @Given("I open the front page")
    public void openFrontPage() {
        frontPage = new FrontPage().open();
    }

    @When("I scroll to the bottom and click the privacy policy link")
    public void openPrivacyPolicy() {
        originalWindows = driver().getWindowHandles();
        originalWindow = driver().getWindowHandle();
        frontPage.clickPrivacyPolicyLink();
    }

    @Then("the privacy policy opens at {string} in the same window")
    public void checkPrivacy(String path) {
        Waiters.waitForPath(driver(), TIMEOUT, path);
        assertEquals(driver().getWindowHandle(), originalWindow);
        assertEquals(driver().getWindowHandles(), originalWindows);
    }

    @When("I go back using the browser")
    public void goBack() {
        driver().navigate().back();
    }

    @Then("the front page is displayed at the top")
    public void checkFrontAtTop() {
        checkFrontPage();
        assertEquals(((Number) ((JavascriptExecutor) driver()).executeScript("return window.scrollY")).longValue(),
                0L, "The browser did not return to the top of the front page");
    }

    @When("I click the admin link")
    public void clickAdmin() {
        loginPage = frontPage.clickAdminLink();
    }

    @Then("the admin login form is displayed")
    public void checkLogin() {
        assertTrue(loginPage.isLoginFormDisplayed(), "The admin login form is not displayed");
    }

    @When("I log in as the administrator")
    public void login() {
        dashboard = loginPage.loginAs("admin", "password");
        assertTrue(dashboard.isRoomsListDisplayed(), "The rooms page is not displayed");
    }

    @When("I click Create without filling in the room form")
    public void createEmptyRoom() {
        dashboard.clickCreateRoom();
    }

    @Then("a red error alert contains {string}")
    public void checkAlert(String message) {
        String alertText = dashboard.getErrorAlertText();
        assertTrue(alertText.contains(message), "Unexpected alert message: " + alertText);
        assertEquals(dashboard.getErrorAlertBackgroundColor(), "rgba(248, 215, 218, 1)",
                "Unexpected alert background color");
    }

    @When("I click Messages")
    public void clickMessages() {
        messagesPage = dashboard.clickMessages();
    }

    @Then("the messages page is displayed at {string}")
    public void checkMessages(String path) {
        Waiters.waitForPath(driver(), TIMEOUT, path);
        assertTrue(messagesPage.isDisplayed(), "The messages page is not displayed");
    }

    @When("I click Front Page")
    public void clickFrontPage() {
        frontPage = messagesPage.clickFrontPage();
    }

    @Then("the front page is displayed")
    public void checkFrontPage() {
        assertTrue(frontPage.isDisplayed(), "The front page is not displayed");
    }

    @After
    public void closeBrowser() {
        MyDriver.quit();
    }
}
