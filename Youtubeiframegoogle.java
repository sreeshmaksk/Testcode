package Module4;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.OutputType;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Listeners;

public class Youtubeiframegoogle {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[@aria-label='Google apps']")).click();
		Thread.sleep(2000);
		WebElement frame=driver.findElement(By.name("app"));
		driver.switchTo().frame(frame);
		
		
		WebElement youtub=driver.findElement(By.xpath("//span[text()='YouTube']"));
		youtub.click();
		TakesScreenshot ts=        driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File destination=new File("C:\\Users\\Rajeev\\eclipse-workspace\\SeleniumTopics\\Screeshots\\TestCase1.png");
		FileHandler.copy(source, destination);
	}

}
