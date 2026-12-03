package SeleniumDay;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_IFrame {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(2000);
		WebElement frame1= driver.findElement(By.tagName("iframe"));
		driver.switchTo().frame(frame1);
		driver.findElement(By.name("username")).sendKeys("GSIT");
		
		//driver.quit();
		
		driver.switchTo().defaultContent();
		
		WebElement textInputField= driver.findElement(By.id("input_text"));
		textInputField.clear();
		
		Thread.sleep(2000);
		
		textInputField.sendKeys("Hello");
		
		WebElement outerFrame= driver.findElement(By.id("outer"));
		driver.switchTo().frame(outerFrame);
		
		
		WebElement innerFrame= driver.findElement(By.id("inner"));
		driver.switchTo().frame(innerFrame);
		driver.findElement(By.id("input2")).sendKeys("GSIT");
		System.out.println("Its Done Bro");
		
		driver.quit();
		}

}
