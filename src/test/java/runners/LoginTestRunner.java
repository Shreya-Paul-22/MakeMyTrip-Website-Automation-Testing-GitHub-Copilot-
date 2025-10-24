package runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features/login.feature",
    glue = {"stepdefs"},
    plugin = {"pretty", "html:target/cucumber-reports/login.html"},
    monochrome = true, tags="@roundtrip"
    
)
public class LoginTestRunner {
}
