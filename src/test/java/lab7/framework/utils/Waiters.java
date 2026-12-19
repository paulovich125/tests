package lab7.framework.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.time.Duration;

public class Waiters {

    public static void waitForElementVisible(WebDriver driver, Duration duration, WebElement webElement) {
        new WebDriverWait(driver, duration)
                .pollingEvery(Duration.ofSeconds(2))
                .until(ExpectedConditions.visibilityOf(webElement));
    }

    public static WebElement waitForElementClickable(WebDriver driver, Duration duration, WebElement webElement) {
        return new WebDriverWait(driver, duration)
                .pollingEvery(Duration.ofSeconds(2))
                .until(ExpectedConditions.elementToBeClickable(webElement));
    }

    public static void waitForPath(WebDriver driver, Duration duration, String path) {
        new WebDriverWait(driver, duration)
                .pollingEvery(Duration.ofSeconds(2))
                .until(d -> path.equals(URI.create(d.getCurrentUrl()).getPath()));
    }
}
