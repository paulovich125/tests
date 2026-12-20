package lab7.factory.pages;

import lab7.framework.utils.Waiters;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static lab7.framework.urls.ImmotionPageURLs.FRONT_PAGE_PATH;
import static lab7.framework.urls.ImmotionPageURLs.START_URL;

public class FrontPage extends FactoryPage {
    private static final Duration TIMEOUT = Duration.ofSeconds(15);

    @FindBy(css = "nav a[href='/admin']")
    private WebElement adminLink;

    @FindBy(css = "a[href='/privacy']")
    private WebElement privacyPolicyLink;

    public FrontPage open() {
        getDriver().get(START_URL);
        Waiters.waitForElementVisible(getDriver(), TIMEOUT, adminLink);
        return this;
    }

    public boolean isAdminLinkDisplayed() {
        Waiters.waitForElementVisible(getDriver(), TIMEOUT, adminLink);
        return adminLink.isDisplayed();
    }

    public boolean isDisplayed() {
        Waiters.waitForPath(getDriver(), TIMEOUT, FRONT_PAGE_PATH);
        return isAdminLinkDisplayed();
    }

    public AdminLoginPage clickAdminLink() {
        Waiters.waitForElementClickable(getDriver(), TIMEOUT, adminLink).click();
        return new AdminLoginPage();
    }

    public void clickPrivacyPolicyLink() {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Waiters.waitForElementVisible(getDriver(), TIMEOUT, privacyPolicyLink);
        js.executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'instant'})", privacyPolicyLink);
        Waiters.waitForElementClickable(getDriver(), TIMEOUT, privacyPolicyLink).click();
    }
}
