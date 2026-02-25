package automationPractice_GenericUtility;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class BaseTest {
WebDriver driver;
public static ExtentReports extents;
@BeforeSuite
public void beforeSuiteAnnotation()
{
	ExtentSparkReporter spark=new ExtentSparkReporter("reports/extentreports.html");
	spark.config().setReportName("Testcase Report");
	//spark.config().setTheme(Theme)
	extents=new ExtentReports();
	extents.attachReporter(spark);
	extents.setSystemInfo("environment", "QA");
	
	}
@BeforeTest
public void beforetestMethod()
{
	
}
@AfterTest
public void aftertestMethod()
{
	
}
@BeforeClass
public void beforeClassMethod()
{
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://www.coolblue.nl/en");
	
	
}
@AfterClass
public void afterClassMethod()
{
	driver.quit();
}
@BeforeMethod
public void beforeMethod()
{
	
}
@AfterMethod
public void afterMethod()
{
	
}
@AfterSuite
public void afterSuitmethod()
{
	System.out.println("suite execution ended");
	if(extents!=null)
	{
		extents.flush();
	}
}
}
