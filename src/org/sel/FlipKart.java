package org.sel;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipKart {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(5));
		
		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys("Apple",Keys.ENTER);
		WebElement iphone = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Black, 128 GB)']"));
		iphone.click();
		
		String parentwindowID = driver.getWindowHandle();
		System.out.println("ParentWindowID ;"+parentwindowID);
		
		Set<String> allwindowsID = driver.getWindowHandles();
		System.out.println("AllwindowsID ;"+allwindowsID);
		
		for (String x:allwindowsID) {
			if(!parentwindowID.equals(x)) {
				driver.switchTo().window(x);
				System.out.println("ChildwindowsID ;"+x);
			
			}
		}
		
		Thread.sleep(4000);
		
		WebElement addtocart = driver.findElement(By.xpath("//button[contains(text(),'Add to cart')]"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", addtocart);
		System.out.println("order Confirmed !");
		
		
		
		
	
	}

}
