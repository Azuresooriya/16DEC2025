package org.sel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Instapage {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		//Thread.sleep(2000);
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(5));
		
		//WebElement email = driver.findElement(By.xpath("//input[@type='text']"));
		//email.sendKeys("sooriya");
	
		//WebDriverWait wait=new WebDriverWait(driver, Duration.ofMinutes(5));
		//WebElement until = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='text']")));
		//until.sendKeys("sooriya");
		Wait<WebDriver> wait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofMinutes(10))
											.pollingEvery(Duration.ofSeconds(2)).ignoring(Throwable.class);
		WebElement until = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='text']")));
		until.sendKeys("sooriya");
	}

}
