package stepDefinations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class orangehrmLogin {
	WebDriver driver;
	
	@Before("@Outline")
	public void setup() {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
	}
//	@Before(order = 2)
//	public void launchurl() {
//		
//		
//	}

	@Given("user launches the orangeHRM url")
	public void user_launches_the_orange_hrm_url() {

		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
	}

	@When("user enter the username")
	public void user_enter_the_username() {

		driver.findElement(By.name("username")).sendKeys("Admin");
	}

	@When("user enter the password")
	public void user_enter_the_password() {

		driver.findElement(By.name("password")).sendKeys("admin123");
	}

	@When("user click the login button")
	public void user_click_the_login_button() {

		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}

	@Then("user should be on homepage page")
	public void user_should_be_on_homepage_page() {

		boolean displayed = driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed();
		System.out.println(displayed);
	}

	@When("user enter the username {string}")
	public void user_enter_the_username(String uname) {

		driver.findElement(By.name("username")).sendKeys(uname);
	}

	@When("user enter the password {string}")
	public void user_enter_the_password(String pass) {

		driver.findElement(By.name("password")).sendKeys(pass);
	}
//	@After(order = 2)
//	public void beforequite() {
//		
//		System.out.println("This method will execute before quite method");
//	}
	@After("@Outline")
	public void quite() {
		
		driver.quit();
	}

}
