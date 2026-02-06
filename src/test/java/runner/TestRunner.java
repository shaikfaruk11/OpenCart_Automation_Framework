package runner;


import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import base.DriverFactory;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(
        features = "/Users/shaikfaruk/eclipse-workspace/OpenCart_Automation_Framework/src/test/resources/features",
        glue = "Stepdefinitions"
//        plugin = {
//                "pretty",
//                "html:target/cucumber-report.html",
//                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
//        }
)
public class TestRunner extends AbstractTestNGCucumberTests{
//    @Parameters("browser")
    @BeforeClass
    public void setup() {
        DriverFactory.initDriver("chrome");
    }

    @AfterMethod
	@AfterClass
    public void tearDown() {
        DriverFactory.quitDriver();
}
}