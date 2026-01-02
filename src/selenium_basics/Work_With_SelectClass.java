package selenium_basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Work_With_SelectClass {

	public static void main(String []args) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
    	driver.manage().window().maximize();
    	//driver.findElement(By.partialLinkText("Books")).click();
    	driver.findElement(By.xpath("//ancestor::ul[@class='top-menu']//descendant::a[contains(text(),'Books')]")).click();
    	Thread.sleep(1000);
    	//identify the WebElement
    	WebElement Position=driver.findElement(By.id("products-orderby"));
    	
    	//Create object for select class
     	Select obj=new Select(Position);
     	List<WebElement> sortByValue=obj.getOptions();
     	for(WebElement value:sortByValue)
     	{
     		System.out.println(value.getText());
     	}
     	System.out.println(obj.isMultiple());
    //	obj.selectByValue("https://demowebshop.tricentis.com/books?orderby=6");
    	Thread.sleep(1000);
    	//selectByVisibleText
    //	obj.selectByVisibleText("Price: High to Low");
    	
    	//selectByIndexing
    	obj.selectByIndex(3);
    	
    	WebElement view=driver.findElement(By.id("products-viewmode"));
    	Select ob=new Select(view);
    	List<WebElement> sortbyDisplay=ob.getOptions();
    	for(WebElement display:sortbyDisplay)
    	{
    		System.out.println(display.getText());
    	}
    	ob.selectByValue("https://demowebshop.tricentis.com/books?orderby=10&viewmode=list");
    	
    	WebElement display=driver.findElement(By.id("products-pagesize"));
    	Select o=new Select(display);   
    	List<WebElement> sortByView=o.getOptions();
    	for(WebElement views:sortByView)
    	{
    		System.out.println(views.getText());
    	}
    	o.selectByIndex(2);
    	
    	Thread.sleep(1000);
    	driver.quit();
    	
    	//
	}
}
