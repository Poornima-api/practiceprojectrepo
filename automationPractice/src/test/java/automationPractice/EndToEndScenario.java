package automationPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class EndToEndScenario {
 @Test
	public void addToProduct()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.coolblue.nl/en");
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@name='accept_cookie']"))).click();
		//driver.findElement(By.xpath("//button[@name='accept_cookie']")).click();
		WebElement searchbx=driver.findElement(By.xpath("//input[@id='search']"));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='search']")));
		driver.findElement(By.xpath("//input[@id='search']")).sendKeys("computer"+Keys.ENTER);
		driver.findElement(By.xpath("(//div[@class='visual-entrance__title-container'])[1]")).click();
		driver.findElement(By.xpath("//a[contains(@aria-label,'Order the CORSAIR RM1000x ')]")).click();
		driver.findElement(By.xpath("//a[text()='View my shopping cart']")).click();
		
		driver.close();
	}
	
}
