package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_With_MultipleIframes {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/varsh/OneDrive/Desktop/webtech/structure/Selenium/iframe.html");
	    driver.manage().window().maximize();
		Thread.sleep(1000);
//    	//frame by index
//    	driver.switchTo().frame(0);
//    	driver.findElement(By.id("small-searchterms")).sendKeys("Mobiles");
//    	driver.findElement(By.xpath("//input[@type='submit']")).click();
//        Thread.sleep(1000);
        
//        //frame by name
//        driver.switchTo().frame("frame1");
//        driver.findElement(By.linkText("Register")).click();
//        Thread.sleep(1000);
//        
   
        //frame by web element
        driver.switchTo().frame(driver.findElement(By.id("FR1")));
        driver.findElement(By.id("newsletter-email")).sendKeys("asdfg@gh.com");
        driver.findElement(By.id("newsletter-subscribe-button")).click();
        Thread.sleep(2000);
        
      //switch back to main page
        driver.switchTo().defaultContent();
        driver.findElement(By.linkText("Google")).click();
        
        
	}

}
