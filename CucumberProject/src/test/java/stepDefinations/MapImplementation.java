package stepDefinations;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.github.bonigarcia.wdm.WebDriverManager;

public class MapImplementation {
	WebDriver driver ;
	
	
	@Given("passing the values for header and values")
	public void passing_the_values_for_header_and_values(DataTable datas) {
		
		List<Map<String,String>> asMaps = datas.asMaps();
		for (Map<String, String> a : asMaps) {
			for(Entry<String, String> entries:a.entrySet()) {
				
				if(entries.getKey().equalsIgnoreCase("mobile number")) {
					System.out.println(entries.getValue());
				}
			}
			
		}
		
	}
	
	@Given("header with single value")
	public void header_with_single_value(DataTable data) {
		
//		WebDriverManager.chromedriver().setup();
//		driver = new ChromeDriver();
//		driver.get("https://www.facebook.com/");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.manage().window().maximize();
		
		Map<String, String> asMap = data.asMap();
		String value = asMap.get("College");
//		driver.findElement(By.id("email")).sendKeys(value);
		System.out.println(value);
	}

}
