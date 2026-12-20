package lab8;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"lab8/features/logout.feature"},
        glue = {"lab8"}
)
public class LogoutRunBddTest extends AbstractTestNGCucumberTests {
}
