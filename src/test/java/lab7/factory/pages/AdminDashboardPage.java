package lab7.factory.pages;

import lab7.framework.utils.Waiters;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.time.Duration;

import static lab7.framework.urls.ImmotionPageURLs.ADMIN_ROOMS_PAGE_PATH;

public class AdminDashboardPage extends FactoryPage {
    private static final Duration TIMEOUT = Duration.ofSeconds(15);

    @FindBys({
            @FindBy(tagName = "div"),
            @FindBy(css = "[data-testid='roomlisting']")
    })
    private WebElement firstRoom;

    @FindBys({
            @FindBy(tagName = "nav"),
            @FindBy(className = "btn-outline-danger")
    })
    private WebElement logoutButton;

    @FindBy(id = "createRoom")
    private WebElement createRoomButton;

    @FindBy(css = ".alert.alert-danger")
    private WebElement errorAlert;

    @FindBy(css = "a[href='/admin/message']")
    private WebElement messagesLink;

    public boolean isRoomsListDisplayed() {
        Waiters.waitForPath(getDriver(), TIMEOUT, ADMIN_ROOMS_PAGE_PATH);
        Waiters.waitForElementVisible(getDriver(), Duration.ofSeconds(5), firstRoom);
        return firstRoom.isDisplayed();
    }

    public FrontPage logout() {
        Waiters.waitForElementVisible(getDriver(), Duration.ofSeconds(5), logoutButton);
        logoutButton.click();
        return new FrontPage();
    }

    public void clickCreateRoom() {
        Waiters.waitForElementClickable(getDriver(), TIMEOUT, createRoomButton).click();
    }

    public String getErrorAlertText() {
        Waiters.waitForElementVisible(getDriver(), TIMEOUT, errorAlert);
        return errorAlert.getText();
    }

    public String getErrorAlertBackgroundColor() {
        Waiters.waitForElementVisible(getDriver(), TIMEOUT, errorAlert);
        return errorAlert.getCssValue("background-color");
    }

    public MessagesPage clickMessages() {
        Waiters.waitForElementClickable(getDriver(), TIMEOUT, messagesLink).click();
        return new MessagesPage();
    }
}
