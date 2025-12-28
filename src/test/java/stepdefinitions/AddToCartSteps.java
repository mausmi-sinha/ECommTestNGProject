package stepdefinitions;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AddToCartSteps {
	 WebDriver driver;

	    @Given("User opens the application")
	    public void open_application() {
	        WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();
	        driver.get("http://localhost:80/ecomm");
	    }

	    @When("User clicks on Add to Cart")
	    public void click_add_to_cart() {
	        driver.findElement(By.linkText("Add to cart")).click();
	    }

	    @When("User clicks on Checkout")
	    public void click_checkout() {
	        driver.findElement(By.linkText("Checkout")).click();
	    }

	    @When("User enters billing details")
	    public void enter_billing_details() {
	        driver.findElement(By.id("billing_name")).sendKeys("John Doe");
	        driver.findElement(By.id("billing_address")).sendKeys("New York");
	        driver.findElement(By.id("billing_city")).sendKeys("NY");
	        driver.findElement(By.id("billing_zip")).sendKeys("10001");
	    }
	    @Then("User clicks on Place Order")
	    public void place_order() {
	        driver.findElement(By.name("place_order")).click();
	        driver.quit();
	    }
}
