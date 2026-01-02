package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Work_With_Locators {

	public static void main(String []args) throws InterruptedException
	{
		//Launch a Chrome Browser
		WebDriver driver=new ChromeDriver();
		
		//Navigate to URL 
	// driver.get("https://demowebshop.tricentis.com/");

	//	driver.manage().window().maximize();
		
		//Enter the Text in Search text field
//		WebElement searchfield=driver.findElement(By.id("small-searchterms"));
	//	searchfield.sendKeys("Mobiles");
		
		//LinkText Locator(text of the link)
		//Click on Register Link
		//driver.findElement(By.linkText("Register")).click();
	//	driver.findElement(By.partialLinkText("Regi")).click();
		//click on Login Link
		//driver.findElement(By.linkText("Log in")).click();
	//	driver.findElement(By.partialLinkText("Log")).click();
		
		//Partial Link Text
	//	driver.findElement(By.partialLinkText("Shopping")).click();
		//Thread.sleep(2000);
		//Tagname locator
		//Enter text in subscribe text field
		//driver.findElement(By.tagName("input")).sendKeys("Varsha@123");
	//	driver.findElement(By.id("newsletter-email")).sendKeys("Varsha@123.com");
		
		//Classname Locator
		//Enter text in Search text field
	//	driver.findElement(By.className("search-box-text")).sendKeys("Mobiles");
		
		//css selector Locator
		//driver.findElement(By.cssSelector("input[id='small-searchterms']")).sendKeys("phones");
	//	driver.findElement(By.cssSelector(".search-box-text.ui-autocomplete-input")).sendKeys("phones");
	//	driver.findElement(By.cssSelector("input[class=\"button-1 search-box-button\"]")).click();
		
		//xpath Locator
		//absolute xpath
		//driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[1]/div[3]/form/input[1]")).sendKeys("Cameras");
		//driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[1]/div[2]/div[1]/ul/li/a")).click();
		
		//Relative xpath
	//	driver.findElement(By.xpath("//a[@class='ico-register']")).click();
		//identify the WebElement using text
	//	driver.findElement(By.xpath("//a[text()='Log in']")).click();
		
		//contains method in Relative xpath-----to ignore white spaces
		//for text attribute
	//	driver.findElement(By.xpath("(//a[contains(text(),'Books')])[1]")).click();
		//other than text attribute
	//	driver.findElement(By.xpath("//input[contains(@id,'search')]")).sendKeys("Electronics");
	//	driver.findElement(By.xpath("(//input[contains(@class,'button-1')])[1]")).click();
		
		//starts-with method in Relative xpath
	//	driver.findElement(By.xpath("(//a[starts-with(text(),'Electro')])[1]")).click();
		//Enter the text in subscriber field
	//	driver.findElement(By.xpath("(//input[starts-with(@id,'news')])[1]")).sendKeys("varshagowda538@gmail.com");
	//	driver.findElement(By.xpath("(//input[starts-with(@value,'Subscribe')]")).click();
		//combination of AN and AV
	//	driver.findElement(By.xpath("//input[@type='button' and @value='Vote']")).click();
	//	driver.findElement(By.xpath("//span[@class='cartlabel' or text()='Shopping cart']")).click();
		
		//ancestor 
	//	driver.findElement(By.xpath("//input/../../body/input")).sendKeys("Vemula");
		//preceding-sibling, following-sibling, parent
		//driver.findElement(By.xpath("(//input)[2]/preceding-sibling::input")).sendKeys("vemula");
	//	driver.findElement(By.xpath("(//input)[1]/following-sibling::input")).sendKeys("varsha");
		//driver.get("file:///C:/Users/varsh/OneDrive/Desktop/EmployeeDetails.html");
	//	driver.manage().window().maximize();
	//	Thread.sleep(2000);
//		driver.findElement(By.xpath("(//input)[6]/parent::body/input[1]")).sendKeys("Varsha");
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//*[local-name()='svg'])[1]")).click();
		
	}
}
