package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * Runs all regression scenarios.
 * Execute via: mvn test -Denv=prod -Dbrowser=chrome
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"steps", "hooks"},
        tags = "@regression",
        plugin = {
                "pretty",
                "html:reports/regression-report.html",
                "json:reports/regression-report.json"
        },
        monochrome = true,
        dryRun = false
)
public class RegressionTestRunner {
}
