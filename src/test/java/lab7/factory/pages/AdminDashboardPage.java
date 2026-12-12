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

    public boolean isRoomsListDisplayed() {
        Waiters.waitForElementVisible(getDriver(), Duration.ofSeconds(5), firstRoom);
        return firstRoom.isDisplayed();
    }

}
