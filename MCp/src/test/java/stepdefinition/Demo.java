package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import  org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;

public class Demo {
	public static WebDriver driver;
	
	@Given("open browser")
	public  void open_browser() {
		
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.rediff.com");
	
	
	    
	}

	@When("user click create account")
	public WebElement  user_click_create_account() {
		
		WebElement create=	driver.findElement(By.linkText("Create Account"));
		  create.click();
		
		return create;
	  
	}

	@And("user enter fullname")
	public WebElement user_enter_fullname() {
		
    WebElement name= driver.findElement(By.xpath("//input[@placeholder='Enter your full name']"));
    name.sendKeys("rajveer");
		
		return name;
	    
	}

	@And("user enter email")
	public WebElement user_enter_email() {
		
      WebElement email=driver.findElement(By.xpath("//input[@placeholder='Enter Rediffmail ID']"));
               email.sendKeys("Dgh555ddE");
		
		return email;
	   
	}

	@And("user click check avaibility")
	public void user_click_check_avaibility() {
		
		driver.findElement(By.xpath("//input[@value='Check availability']")).click();
		
	}

	@Then("user validate message")
	public void user_validate_message() {
		
		 String excepted =" Yippie! The ID you've chosen is available.";
		 
		 String actual=driver.findElement(By.xpath("//span[@className='success']")).getText();
		Assert.assertEquals(actual,excepted);
		
	   
	}
	
	@Then("user close browser")
	public void user_close_browser() {
	    
		driver.close();
	}


}
