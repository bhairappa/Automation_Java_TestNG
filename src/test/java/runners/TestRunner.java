package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import utilities.DriverFactory;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;


@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "stepDefinitions",
                "hooks"
        },
        	plugin = {
        		        "pretty",
        		        "html:target/cucumber-report.html",
        		        "json:target/cucumber.json",
        		        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
        		        "rerun:target/failed_scenarios.txt"
        		},
        tags = "not @skip",
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

@BeforeClass(alwaysRun = true)
@Parameters("browser")
public void setBrowser(@Optional("chrome") String browser) {
//    System.setProperty("browser", browser);
    DriverFactory.setBrowser(browser);
    System.out.println("Selected browser: " + browser);
}
//Add inside TestRunner.java
//@Override
//@DataProvider(parallel = true)
//public Object[][] scenarios() {
// return super.scenarios();
//}
}