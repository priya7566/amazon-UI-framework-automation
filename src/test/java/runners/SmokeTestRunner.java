package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * Runs all scenarios tagged @smoke.
 * Execute via: mvn test -Dcucumber.filter.tags="@smoke"
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"steps", "hooks"},
        tags = "@smoke",
        plugin = {
                "pretty",
                "html:reports/smoke-report.html",
                "json:reports/smoke-report.json"
        },
        monochrome = true,
        dryRun = false
)
public class SmokeTestRunner {
    // Entry point only — no test logic here
}
