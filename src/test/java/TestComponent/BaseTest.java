package TestComponent;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//import PageObject.LandingPage;

public class BaseTest {
	public static  WebDriver driver;
	
	public WebDriver initializeDriver() {
		 driver = new ChromeDriver();
		driver.manage().window().maximize();
		return driver;
	}
	
	public String getScreenshot(String TestName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		String filePath = System.getProperty("user.dir") + "\\reports\\" + TestName + ".png";
		FileUtils.copyFile(source, new File(filePath));
		return filePath;
	}
	
}
