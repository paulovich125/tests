package lab7.factory.pages;

import lab7.framework.utils.Waiters;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.time.Duration;

public class AdminDashboardPage extends FactoryPage {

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

    public boolean isRoomsListDisplayed() {
        Waiters.waitForElementVisible(getDriver(), Duration.ofSeconds(5), firstRoom);
        return firstRoom.isDisplayed();
    }

    public FrontPage logout() {
        Waiters.waitForElementVisible(getDriver(), Duration.ofSeconds(5), logoutButton);
        logoutButton.click();
        return new FrontPage();
    }

}
