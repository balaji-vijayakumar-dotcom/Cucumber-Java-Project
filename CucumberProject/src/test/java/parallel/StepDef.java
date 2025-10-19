package parallel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.BeforeStep;
import io.cucumber.java.en.Given;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StepDef {
	
	@Given("Step from {string} in {string} feature file")
	public void step_from_in_feature_file(String scenario, String file) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		System.out.format("Thread ID - %2d - %s from %s feature file.\n",
		        Thread.currentThread().getId(), scenario,file);
	}

}
