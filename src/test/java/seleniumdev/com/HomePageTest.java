package seleniumdev.com;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class HomePageTest extends BaseClass {
	@Test 
	public void verifyhomepagetitle() {
		driver.get("https://www.selenium.dev/");
		driver.manage().window().maximize();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds (10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@id='navbarDropdown']")));	
	
		WebElement Aboutfield=driver.findElement(By.xpath("//a[@id='navbarDropdown']"));
		Aboutfield.click();
	}
	public void downloadloadtittle()	{
		
		WebElement downloadfield=driver.findElement(By.xpath("//span[text()='Downloads']"));
	downloadfield.click();
	driver.navigate().to("selenium.dev/downloads/");
	WebElement SeleniumClientsandWebDriverLanguageBindings= driver.findElement(By.linkText("//h2[@id='bindings']"));
	SeleniumClientsandWebDriverLanguageBindings.click();
	WebElement developmentpartnerasfield=driver.findElement(By.xpath("//h2[@id='h2']"));
	 developmentpartnerasfield.click();
	}
	
	public void documentationtittle() {
		
	WebElement documentationfield=driver.findElement(By.xpath("//span[text()='Documentation']"));
		
	documentationfield.click();
	}
	public void englihlanguagetittle() {
		
	WebElement englishlanguage=driver.findElement(By.xpath("//a[text()='English']"));
	englishlanguage.click();
	}
	
	public void gettingstartedfield() {
		
	WebElement GettingStartedfield=driver.findElement(By.xpath("//h2[text()='Getting Started']"));	
		
	GettingStartedfield.click();	
	}
	public void searchfield() {
		
	WebElement Searchfield=driver.findElement(By.className( "DocSearch-Button-Placeholder')]"));		
	 Searchfield.click();
	 WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	 WebElement searchInput=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='search]")));
	   
	 searchInput.sendKeys("WebDriver");
	 searchInput.submit();
	 System.out.println("Search executed successfully");
	 
	}
public void aboutselenium() {
	WebElement Learnmorefield=driver.findElement(By.linkText("//a[contains(text(),'Learn')]"));
	Learnmorefield.click();
}
public void captureLearnMoreScreenshot() throws IOException {
	WebElement Learnmore=driver.findElement(By.linkText("Learnmore"));
	
File src=Learnmore.getScreenshotAs(OutputType.FILE);
FileHandler.copy(src, new File("C://screenshot//learnmore.png"));
System.out.println(" 'Learn more' element screenshot captured!");
	
	
}

public void quitbrower() {
	driver.quit();
}
}	
	
	
	
	
	
	
	
	
	
	
	
	
	


