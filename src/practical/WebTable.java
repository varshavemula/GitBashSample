package practical;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable {

	public static void main(String args[])
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/table?scenario=1");
		driver.manage().window().maximize();
		List<WebElement> tr=driver.findElements(By.xpath("//td[1]"));
		
		//	for(WebElement table:tr) {
//			System.out.println(table.getText());
//		}
		
//		for(int i=0;i<tr.size();i++)
//		{
//			String td=tr.get(i).getText();
//			System.out.println(td);
//		}
		
		Iterator<WebElement> itr = tr.iterator();

		while (itr.hasNext()) {
		    WebElement row = itr.next();
		    System.out.println(row.getText());
		}

	}
}
