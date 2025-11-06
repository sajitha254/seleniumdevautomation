package seleniumdev.com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;



public class BaseClass {
public WebDriver driver;
@Parameters("browser")
@BeforeTest
public void setUp(String browser) {
	if(browser.equalsIgnoreCase("Chrome")) {
		
	driver =new ChromeDriver();
	}else if(browser.equalsIgnoreCase("FireFox")) {
		driver=new FirefoxDriver();
		
	} else if (browser.equalsIgnoreCase("Edge")) {
		driver=new EdgeDriver();
	}else {throw new IllegalArgumentException ("browser not supported :" +browser);		
	
	}	
	driver.manage().window().maximize();
}

	@AfterTest
	
@AfterMethod
public void tearDown() {
	driver.quit();

	System.out.println("Browser closed successfully");
}
	
	
}
	
	
	
	
	

