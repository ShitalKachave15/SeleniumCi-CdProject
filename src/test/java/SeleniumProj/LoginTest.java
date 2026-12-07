package SeleniumProj;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {
	
	 WebDriver driver;

	    @BeforeMethod
	    public void setup() {

	       

	        // Run browser without opening a visible window
	      
	        driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.get("https://www.saucedemo.com/");
	    }

	    @Test
	    public void validLogin() {

	        driver.findElement(By.id("user-name"))
	              .sendKeys("standard_user");

	        driver.findElement(By.id("password"))
	              .sendKeys("secret_sauce");

	        driver.findElement(By.id("login-button"))
	              .click();

	        String actualUrl = driver.getCurrentUrl();

	        Assert.assertTrue(
	            actualUrl.contains("inventory"),
	            "Valid login failed"
	        );
	    }

	    @Test
	    public void invalidLogin() {

	        driver.findElement(By.id("user-name"))
	              .sendKeys("wrong_user");

	        driver.findElement(By.id("password"))
	              .sendKeys("wrong_password");

	        driver.findElement(By.id("login-button"))
	              .click();

	        String errorMessage = driver.findElement(
	            By.cssSelector("[data-test='error']")
	        ).getText();

	        Assert.assertTrue(
	            errorMessage.contains("Username and password"),
	            "Expected login error was not displayed"
	        );
	    }

	    @Test
	    public void emptyLogin() {

	        driver.findElement(By.id("login-button"))
	              .click();

	        String errorMessage = driver.findElement(
	            By.cssSelector("[data-test='error']")
	        ).getText();

	        Assert.assertTrue(
	            errorMessage.contains("Username is required"),
	            "Empty login validation failed"
	        );
	    }

	    @AfterMethod
	    public void tearDown() {

	        if (driver != null) {
	            driver.quit();
	        }
	    }

}
