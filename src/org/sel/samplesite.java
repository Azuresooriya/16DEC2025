package org.sel;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class samplesite {
	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://www.amazon.in/");
//		
//		TakesScreenshot ts=(TakesScreenshot)driver;
//		File Sourcefile = ts.getScreenshotAs(OutputType.FILE);
//		File desirefile=new File("C:\\Users\\User01\\Pictures\\Saved Pictures\\java.jpeg");
//		FileUtils.copyFile(Sourcefile, desirefile);
		
//		driver.get("https://www.facebook.com/");
//		
//		
//		WebElement email = driver.findElement(By.id("email"));
//		WebElement pass = driver.findElement(By.id("pass"));
//		WebElement login = driver.findElement(By.name("login"));
//		
		JavascriptExecutor js =(JavascriptExecutor)driver;
//		js.executeScript("arguments[0].setAttribute('value','sooriya')", email);
//		js.executeScript("arguments[0].setAttribute('value','12345')", pass);
//		js.executeScript("argument[0].click()", login);
		
		driver.get("https://www.greenstechnologys.com/");
		//js.executeScript("window.scrollBy(0,700)");
		//js.executeScript("window.scrollBy(0,-500)" );
		//js.executeScript("window.scrollTo(0,document.body.scrollHeight);");
		
		//js.executeScript("window.scrollTo(0,0);");		
		
		WebElement greens = driver.findElement(By.xpath("//span[text()='Greens Technologies Porur']"));
		js.executeScript("arguments[0].scrollIntoView(true)", greens);
		
		
		
		
		
		
		
		
	}
	

}
