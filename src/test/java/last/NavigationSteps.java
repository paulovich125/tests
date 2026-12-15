package last;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.time.Duration;
import java.util.Map;
import java.util.Set;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class NavigationSteps {
    private static final String BASE_URL = "https://automationintesting.online";
    private WebDriver driver;
    private WebDriverWait wait;
    private Set<String> originalWindows;
    private String originalWindow;

    @Given("I open the front page")
    public void openFrontPage() {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.password_manager_leak_detection", false));
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(BASE_URL);
        visible(By.cssSelector("nav a[href='/admin']"));
    }

    @When("I scroll to the bottom and click the privacy policy link")
    public void openPrivacyPolicy() {
        originalWindows = driver.getWindowHandles();
        originalWindow = driver.getWindowHandle();
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        WebElement link = visible(By.cssSelector("a[href='/privacy']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'instant'})", link);
        wait.until(ExpectedConditions.elementToBeClickable(link)).click();
    }

    @Then("the privacy policy opens at {string} in the same window")
    public void checkPrivacy(String path) {
        waitForPath(path);
        assertEquals(driver.getWindowHandle(), originalWindow);
        assertEquals(driver.getWindowHandles(), originalWindows);
    }

    @When("I go back using the browser")
    public void goBack() {
        driver.navigate().back();
    }

    @Then("the front page is displayed at the top")
    public void checkFrontAtTop() {
        checkFrontPage();
        assertEquals(((Number) ((JavascriptExecutor) driver).executeScript("return window.scrollY")).longValue(),
                0L, "The browser did not return to the top of the front page");
    }

    @When("I click the admin link")
    public void clickAdmin() {
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("nav a[href='/admin']"))).click();
    }

    @Then("the admin login form is displayed")
    public void checkLogin() {
        waitForPath("/admin");
        assertTrue(visible(By.id("username")).isDisplayed());
        assertTrue(visible(By.id("password")).isDisplayed());
        assertTrue(visible(By.id("doLogin")).isDisplayed());
    }

    @When("I log in as the administrator")
    public void login() {
        visible(By.id("username")).sendKeys("admin");
        visible(By.id("password")).sendKeys("password");
        driver.findElement(By.id("doLogin")).click();
        waitForPath("/admin/rooms");
        visible(By.id("createRoom"));
    }

    @When("I click Create without filling in the room form")
    public void createEmptyRoom() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("createRoom"))).click();
    }

    @Then("a red error alert contains {string}")
    public void checkAlert(String message) {
        WebElement alert = visible(By.cssSelector(".alert.alert-danger"));
        assertTrue(alert.getText().contains(message), "Unexpected alert message: " + alert.getText());
        assertEquals(alert.getCssValue("background-color"), "rgba(248, 215, 218, 1)",
                "Unexpected alert background color");
    }

    @When("I click Messages")
    public void clickMessages() {
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/admin/message']"))).click();
    }

    @Then("the messages page is displayed at {string}")
    public void checkMessages(String path) {
        waitForPath(path);
        assertTrue(visible(By.cssSelector("a[href='/admin/message']")).isDisplayed());
    }

    @When("I click Front Page")
    public void clickFrontPage() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("frontPageLink"))).click();
    }

    @Then("the front page is displayed")
    public void checkFrontPage() {
        waitForPath("/");
        assertTrue(visible(By.cssSelector("nav a[href='/admin']")).isDisplayed());
    }

    @After
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    private WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private void waitForPath(String path) {
        wait.until(d -> path.equals(URI.create(d.getCurrentUrl()).getPath()));
    }
}
