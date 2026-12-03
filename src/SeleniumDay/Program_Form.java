package SeleniumDay;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Program_Form {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(2000);
		WebElement  inputBox= driver.findElement(By.id("input_text"));
		inputBox.clear();	
		Thread.sleep(2000);
		
		
		
		WebElement countryTag= driver.findElement(By.id("country"));
		
		Select countrySelect = new Select(countryTag);
		
		countrySelect.selectByValue("china");
		
		Thread.sleep(2000);
		
		countrySelect.selectByVisibleText("France");
		
		Thread.sleep(2000);
		
		
		countrySelect.selectByIndex(12);
		
		Thread.sleep(2000);
		
		driver.quit();
		
	}

}
