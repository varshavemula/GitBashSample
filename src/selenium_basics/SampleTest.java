package selenium_basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SampleTest {

	public static void main(String args[]) throws InterruptedException
	{
		//System.out.println("Hi, Welcome to Selenium Training");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://www.nykaa.com/?utm_content=ads&utm_source=GooglePaid&utm_medium=search&utm_campaign=Search_Nykaa_NCA&gad_source=1&gad_campaignid=17456562941&gbraid=0AAAAADo9oc-gtGd0GiVUkE5zVPp3cqBpB&gclid=Cj0KCQiAoZDJBhC0ARIsAERP-F_6YTyUfJxplBjV3ZkCs68BI8dE1_JrdPNDfxYZ-d73_ujtfWEm3c8aAoffEALw_wcB");	
		
		driver.findElement(By.xpath("//input[@name='search-suggestions-nykaa']")).sendKeys("shoes");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@name='search-suggestions-nykaa']")).click();
		driver.findElement(By.xpath("//div[contains(@class,'suggestionQuery  css-1efdeby')]//ancestor::div[contains(@class,'css-1onnv7q')]//descendant::span[text()=' women']")).click();
	}
}
