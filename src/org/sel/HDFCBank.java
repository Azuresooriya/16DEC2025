package org.sel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HDFCBank {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://netbanking.hdfcbank.com/netbanking/");
	
//	String pageSource = driver.getPageSource();
//	System.out.println(pageSource);
	
	List<WebElement> findElements = driver.findElements(By.tagName("frame"));
	System.out.println("Total List of frame;"+findElements.size());
	
	//driver.switchTo().frame(0);
	driver.switchTo().frame(driver.findElement(By.xpath("//frame[@name='login_page']")));
	
	
	WebElement userId = driver.findElement(By.xpath("//input[@type='text']"));
	userId.sendKeys("Sooriya");
	
	
}
}
