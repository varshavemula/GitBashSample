package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase_On_Locators {

	public static void main(String []args)
	{
		//Launch Chrome Browser
		WebDriver driver=new ChromeDriver();
		
		//Navigate to URL
		driver.get("https://demowebshop.tricentis.com/");
		
		//Click on Register Link
		driver.findElement(By.linkText("Register")).click();
		
		//Enter the text in register Page
		//Click on the gender
		driver.findElement(By.id("gender-female")).click();
		
		// Enter text in First name field
		driver.findElement(By.name("FirstName")).sendKeys("Varsha");
		
		//Enter text in Last name field
		driver.findElement(By.id("LastName")).sendKeys("Vemula");
		
		//Enter text in Email field
		driver.findElement(By.id("Email")).sendKeys("varshagowda538@gmail.com");
		
		//Enter text in password field
		driver.findElement(By.name("Password")).sendKeys("secret");
		
		//Enter text in confirmPassword field
		driver.findElement(By.name("ConfirmPassword")).sendKeys("secret");
		
		driver.findElement(By.id("register-button")).click();
		
		driver.quit();
	}
	
}
