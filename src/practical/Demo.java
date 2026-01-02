package practical;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String []args) throws Exception {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.flipkart.com/");
	driver.manage().window().maximize();
	List<WebElement> a=driver.findElements(By.xpath("//a"));
	
	for(WebElement anchor:a)
	{
		String link=anchor.getAttribute("href");
		if(link==null || link.isEmpty())
		{
			System.out.println("we cant check");
			continue;
		}
		URL u=new URL(link);
	    HttpURLConnection c=(HttpURLConnection)u.openConnection();
	    c.connect();
	    if(c.getResponseCode()>=400)
	    {
	    	System.out.println(link+"----------->"+c.getResponseCode()+" is a broken link"+c);
	    }
	    else
	    {
	    	System.out.println(link+" is not a broken link");
	    }
   }
	
	driver.quit();
	
}
}
