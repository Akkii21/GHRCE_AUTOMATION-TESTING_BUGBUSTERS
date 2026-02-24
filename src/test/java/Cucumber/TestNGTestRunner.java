package Cucumber;

//import org.testng.annotations.Listeners

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
//@Listeners(Utils.Listeners.class)
@CucumberOptions(features="src/test/java/Cucumber", glue = "StepDefinition",
monochrome= true, plugin = {"html:target/cucumber.html"})
public class TestNGTestRunner extends AbstractTestNGCucumberTests{
		
}
