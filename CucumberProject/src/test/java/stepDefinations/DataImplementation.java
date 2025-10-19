package stepDefinations;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;

public class DataImplementation {
	
	@Given("user is sending the datas at the step level")
	public void user_is_sending_the_datas_at_the_step_level(DataTable data) throws InterruptedException {
		
		List<List<String>> asLists = data.asLists();
		for(int i=0; i<asLists.size();i++) {
			for(int j=0; j<asLists.get(i).size();j++) {
				
				System.out.println(asLists.get(i).get(j));
			}
		}
		
//		List<String> list = asLists.get(3);
//		
//		for (String i : list) {
//			
//			System.out.println(i);
//			
//		}
		
		
		
		
		
		
//		------single list handle------------------------
		
//		WebDriver driver =  new ChromeDriver();
//		driver.get("https://www.facebook.com/");
//		driver.manage().window().maximize();
//		
//		WebElement uname = driver.findElement(By.id("email"));
////		driver.findElement(By.id("pass"));
//	   
//		List<String> asList = data.asList();
//		for(int i=0; i<asList.size(); i++) {
//			
//			uname.sendKeys(asList.get(i));
//			Thread.sleep(2000);
//			uname.clear();
//		}
		
		
		
		
//		System.out.println(asList.get(2));
//		
//		for(int i = 0; i<asList.size(); i++) {
//			System.out.println(asList.get(i));
//		}
	}

}
