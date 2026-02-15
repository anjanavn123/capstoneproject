package allrecipesscript;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Categories extends BaseDemo {
	@Test
	public void categorySelection() throws IOException{
		WebElement dinnerMenu=driver.findElement(By.xpath("//li[contains(@class,'header-nav')]/a[normalize-space()='Dinners']"));
	    Actions actions =new Actions(driver);
	    actions.moveToElement(dinnerMenu).build().perform();
	    WebElement option=driver.findElement(By.xpath("//ul[@class='mntl-header-nav__sublist']//a[normalize-space()='5-Ingredient Dinners']"));
	    option.click();
	    JavascriptExecutor js = (JavascriptExecutor) driver;//obj creation 
	    js.executeScript("window.scrollBy(0, 500);");
	    File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\Dr Venugopal\\OneDrive\\Documents\\screenshots\\screenshots.png");
		FileHandler.copy(src, destination);
	    driver.findElement(By.xpath("//img[@data-src='https://www.allrecipes.com/thmb/hCI1qiGLD7w_2PuE9cDttF-GvFs=/364x242/filters:no_upscale():max_bytes(150000):strip_icc():focal(1965x1488:1967x1490):format(webp)/11894382-3-Ingredient-pancakes-PICS-Beauty-4x3-cde7a9a56aa04e21adccf028bd5255bc.jpg']")).click();
	    js.executeScript("window.scrollBy(0, 600);");
	    driver.findElement(By.xpath("//button[@id='mm-recipes-rate-print__rate-button_1-0']")).click();
	    WebElement star4 = driver.findElement(By.xpath("//label[@for='star-4']"));
	    js.executeScript("arguments[0].click();", star4);
	    WebElement textRating=driver.findElement(By.xpath("//span[@class='mm-recipes-ugc-threaded-star-rating-input__text']"));
	    String text=textRating.getText();
	    System.out.println(text);
	    driver.findElement(By.xpath("//textarea[@id='feedback-user-review']")).sendKeys("I tried out the recipie and did quite a few tweaks and to my surprise it turned out to be amazing!!");
        driver.findElement(By.xpath("//button[@class='mm-recipes-ugc-threaded-feedback-form__submit-button']")).click();
        
        
	}  

}
