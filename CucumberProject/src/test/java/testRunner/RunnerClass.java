package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		
		features = "./src/test/resources/features/orangehrm.feature",
		glue = "stepDefinations",
		plugin = {"pretty" , "html:target/output.html" , "junit:target/output.xml" , "json:target/output.json"},
		publish = true,
		monochrome = true,
		dryRun = false, 
		tags = "@Outline"
		
		)

public class RunnerClass {
	
	

}
