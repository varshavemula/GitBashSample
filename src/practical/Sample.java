package practical;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Sample {

	@Test
	public void search()
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=17662730291903430968&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9062135&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	//	driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
	    WebElement searchfield=driver.findElement(By.name("field-keywords"));
	    searchfield.sendKeys("Perfumes");
		driver.findElement(By.name("field-keywords")).click();
		List<WebElement> searchtxt=driver.findElements(By.xpath("//ancestor::div[@id='sac-autocomplete-results-container']/descendant::div[@role='button']"));
		//Actions action=new Actions(driver);
		for(WebElement txt:searchtxt)
		{
			String text=txt.getText();
			System.out.println(text);
			if(text.equals("Perfumes"))
				txt.click();
			else
				System.out.println("searchtext not matching");

			//action.moveToElement(txt).sendKeys(Keys.DOWN).build().perform();
		}
		driver.quit();
	}
}
