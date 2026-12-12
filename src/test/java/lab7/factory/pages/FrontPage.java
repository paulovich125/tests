package lab7.factory.pages;

import lab7.framework.utils.Waiters;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

public class FrontPage extends FactoryPage {
    @FindBy(css = "nav a[href='/admin']")
    private WebElement adminLink;

    public boolean isAdminLinkDisplayed() {
        Waiters.waitForElementVisible(getDriver(), Duration.ofSeconds(5), adminLink);
        return adminLink.isDisplayed();
    }
}
