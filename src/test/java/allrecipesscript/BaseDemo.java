package allrecipesscript;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class BaseDemo {
	WebDriver driver;

	@Test

	public void browserInitialization() {
		
		driver=new EdgeDriver();
		
		driver.get("https://www.allrecipes.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.manage().window().maximize();
			
		
	}

	@AfterTest
	public void quitBrowser() {
		
		driver.quit();
	}

}
