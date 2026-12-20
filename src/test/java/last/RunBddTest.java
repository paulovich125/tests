package last;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "last/super.feature", glue = "last")
public class RunBddTest extends AbstractTestNGCucumberTests {
}
