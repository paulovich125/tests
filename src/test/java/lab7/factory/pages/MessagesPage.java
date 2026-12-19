package lab7.factory.pages;

import lab7.framework.utils.Waiters;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

public class MessagesPage extends FactoryPage {
    private static final Duration TIMEOUT = Duration.ofSeconds(15);

    @FindBy(css = "a[href='/admin/message']")
    private WebElement messagesLink;

    @FindBy(id = "frontPageLink")
    private WebElement frontPageLink;

    public boolean isDisplayed() {
        Waiters.waitForElementVisible(getDriver(), TIMEOUT, messagesLink);
        return messagesLink.isDisplayed();
    }

    public FrontPage clickFrontPage() {
        Waiters.waitForElementClickable(getDriver(), TIMEOUT, frontPageLink).click();
        return new FrontPage();
    }
}
