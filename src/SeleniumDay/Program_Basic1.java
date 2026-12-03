package SeleniumDay;
import org.openqa.selenium.chrome.*;

public class Program_Basic1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		System.out.println("Hello Browser is opened");
		driver.quit();

	}

}
