package runnertest;



import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests; // Note the correct class name

// Specifies configuration options for Cucumber
@CucumberOptions(
    features = "src//main//resources//feature", // Path to your feature files
    glue = {"stepdefinition"},          // Package name for your step definitions
    plugin = {
        "pretty",
        "html:target/cucumber-reports.html"                   // Report formats and locations
       
    },
    monochrome = true, // Makes console output more readable
    tags = "@first" // Filters scenarios by tags
)


public class Test extends AbstractTestNGCucumberTests{

}
