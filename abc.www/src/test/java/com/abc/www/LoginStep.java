package com.abc.www;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStep {
	
	WebDriver driver;
	@Given("User navigate to the login page")
	public void user_navigate_to_the_login_page() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		Thread.sleep(3000);
	}

	@When("User enters correct email and password")
	public void user_enters_correct_email_and_password() throws InterruptedException {

		WebElement etxt = driver.findElement(By.xpath("//input[@id='Email']"));
		etxt.sendKeys("joshkumar567@gmail.com");
		Thread.sleep(3000);
		
		WebElement epass = driver.findElement(By.xpath("//input[@id='Password']"));
		epass.sendKeys("jkumar567");
		Thread.sleep(3000);
	}
	@And("Clicks on login button")
	public void clicks_on_login_button() throws InterruptedException {
		WebElement login = driver.findElement(By.xpath("//input[@value='Log in']"));
		login.click();
		Thread.sleep(3000);
	}
	@Then("User is redirect to home page")
	public void user_is_redirect_to_home_page() {	
		String cur_page = driver.getCurrentUrl();
		if (! cur_page.equals("https://demowebshop.tricentis.com")) {
			System.out.println("Login successful");
		}
	}
	
	
	@When("User navigates to books page")
	public void book_navigate() throws InterruptedException {
		WebElement e1 = driver.findElement(By.xpath("(//a[normalize-space()='Books'])[1]"));
		e1.click();
		Thread.sleep(3000);
	}
	 
    @When("User clicks on first books")
    public void book_click() throws InterruptedException {
    	WebElement e1 = driver.findElement(By.xpath("//body[1]/div[4]/div[1]/div[4]/div[2]/div[2]/div[2]/div[3]/div[1]/div[1]/div[2]/div[3]/div[2]/input[1]"));
    	e1.click();
    	Thread.sleep(3000);
    	
    }
    
    @And("Books should be added to cart") 
    public void book_cart() throws InterruptedException {
    	String content = driver.getPageSource();
    	if(content.contains("Shopping cart(1)")) {
    		System.out.println("Product added successfully");
    	}
    	Thread.sleep(3000);
    }
    
    @Then("User should log out")
    public void user_logout() throws InterruptedException {
    	WebElement e1 = driver.findElement(By.xpath("//a[normalize-space()='Log out']"));
    	e1.click();
    	Thread.sleep(3000);
    	driver.close();
    }
	
	
    
	@When("User navigates to apparels page")
	public void apparel_navigate() throws InterruptedException {
		WebElement e1 = driver.findElement(By.xpath("/html[1]/body[1]/div[4]/div[1]/div[2]/ul[1]/li[4]/a[1]"));
		e1.click();
		Thread.sleep(3000);
	}
	
    @When("User clicks on forth apparel")
    public void apprel_click() throws InterruptedException {
    	WebElement e1 = driver.findElement(By.xpath("//body[1]/div[4]/div[1]/div[4]/div[2]/div[2]/div[2]/div[3]/div[4]/div[1]/div[2]/div[3]/div[2]/input[1]"));
    	e1.click();
    	Thread.sleep(3000);
    }
	
    @And("Apparel should be added to cart")
    public void apprel_cart() throws InterruptedException {
    	String content = driver.getPageSource();
    	if(content.contains("Shopping cart(2)")) {
    		System.out.println("Product added successfully");
    	}
    	Thread.sleep(3000);
    }
}
