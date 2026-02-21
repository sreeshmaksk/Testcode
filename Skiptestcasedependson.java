package Module4;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;


public class Skiptestcasedependson {
	WebDriver driver;
		@Test
		void  browserlaunch() throws InterruptedException
		 {
			 driver=new ChromeDriver();
				 
				driver.get("in");
				Thread.sleep(2000);
				driver.manage().window().maximize();
				Reporter.log("Welcome to browser test");
				
		 }
		@Test
		 void browsermsearcha() throws InterruptedException
		 {
			WebElement e1=driver.findElement(By.id("twotabsearchtextbox"));
			e1.sendKeys("shoes");
			e1.sendKeys(Keys.ENTER);
			
			List<WebElement> e1list1=driver.findElements(By.xpath("//a[@class='a-link-normal s-no-outline']"));
			
			e1list1.get(0).click();
			
			Reporter.log("shoes searched");
		 }
		@Test(dependsOnMethods="browserlaunch")
		void browsermsearchb() throws InterruptedException
		 {
			WebElement e1=driver.findElement(By.id("twotabsearchtextbox"));
			e1.sendKeys("bags");
			e1.sendKeys(Keys.ENTER);
			
			List<WebElement> e1list1=driver.findElements(By.xpath("//a[@class='a-link-normal s-no-outline']"));
			
			e1list1.get(0).click();
			Reporter.log("bags searched");
		 }
		
		@Test(dependsOnMethods="browserlaunch")
		 void browserquit()
		 {
				driver.quit();
		 }
		
	}


