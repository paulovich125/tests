package lab7.factory.pages;

import lab7.framework.utils.Waiters;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static lab7.framework.urls.ImmotionPageURLs.ADMIN_LOGIN_PAGE_PATH;
import static lab7.framework.urls.ImmotionPageURLs.ADMIN_URL;

public class AdminLoginPage extends FactoryPage {

    @FindBy(id = "username")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "doLogin")
    private WebElement loginButton;

    @FindBy(xpath = "//div[contains(@class, 'alert-danger')]")
    private WebElement errorMessage;

    public AdminLoginPage open() {
        getDriver().get(ADMIN_URL);
        return this;
    }

    public boolean isLoginFormDisplayed() {
        Waiters.waitForPath(getDriver(), Duration.ofSeconds(15), ADMIN_LOGIN_PAGE_PATH);
        Waiters.waitForElementVisible(getDriver(), Duration.ofSeconds(15), usernameInput);
        return usernameInput.isDisplayed() && passwordInput.isDisplayed() && loginButton.isDisplayed();
    }

    public AdminLoginPage enterUsername(String username) {
        Waiters.waitForElementVisible(getDriver(), Duration.ofSeconds(15), usernameInput);
        usernameInput.sendKeys(username);
        return this;
    }

    public AdminLoginPage enterPassword(String password) {
        Waiters.waitForElementVisible(getDriver(), Duration.ofSeconds(15), passwordInput);
        passwordInput.sendKeys(password);
        return this;
    }

    public AdminDashboardPage loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        Waiters.waitForElementClickable(getDriver(), Duration.ofSeconds(15), loginButton).click();
        return new AdminDashboardPage();
    }

    public AdminLoginPage loginWithWrongCredentials(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        Waiters.waitForElementClickable(getDriver(), Duration.ofSeconds(15), loginButton).click();
        return this;
    }

    public boolean isErrorMessageDisplayed() {
        Waiters.waitForElementVisible(getDriver(), Duration.ofSeconds(5), errorMessage);
        return errorMessage.isDisplayed();
    }

    public String getErrorMessageText() {
        return errorMessage.getText();
    }
}
