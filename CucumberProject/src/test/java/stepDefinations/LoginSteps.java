package stepDefinations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginSteps {
	WebDriver driver;

@Given("user launches the fb url")
public void user_launches_the_fb_url() {
    WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();
    driver.get("https://www.facebook.com/");
    driver.manage().window().maximize();
}

@When("user enters the username")
public void user_enters_the_username() {
   driver.findElement(By.id("email")).sendKeys("Laxminarayana");
}

@When("user enters the password")
public void user_enters_the_password() {
   driver.findElement(By.id("pass")).sendKeys("laxminarayana");
}

@When("user clicks the login button")
public void user_clicks_the_login_button() {
    driver.findElement(By.name("login")).click();
}

@Then("user should be on facebook page")
public void user_should_be_on_facebook_page() throws InterruptedException {
	Thread.sleep(3000);
    driver.close();
}


}
