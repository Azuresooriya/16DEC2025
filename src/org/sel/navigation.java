package org.sel;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class navigation {
public static void main(String[] args) throws AWTException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
//	driver.get("https://www.greenstechnologys.com/");
	Actions ac=new Actions(driver);
//	WebElement courses = driver.findElement(By.xpath("//a[text()='COURSES']"));
//	ac.moveToElement(courses).perform();
//	WebElement nocourses = driver.findElement(By.xpath("//span[text()='NO Coding Courses']"));
//	ac.moveToElement(nocourses).perform();
//	driver.get("https://demo.guru99.com/test/drag_drop.html");
//	WebElement sourcefile = driver.findElement(By.id("credit2"));
//	WebElement targetfile = driver.findElement(By.id("bank"));
//	
//	ac.dragAndDrop(sourcefile,targetfile).perform();
	driver.get("https://www.facebook.com/");
	WebElement email = driver.findElement(By.id("email"));
	email.sendKeys("Sooriya123");
	ac.doubleClick(email).perform();
	ac.contextClick(email).perform();
	
	Robot r=new Robot();
	r.keyPress(KeyEvent.VK_DOWN);
	r.keyRelease(KeyEvent.VK_DOWN);
	
	r.keyPress(KeyEvent.VK_DOWN);
	r.keyRelease(KeyEvent.VK_DOWN);
	
	r.keyPress(KeyEvent.VK_DOWN);
	r.keyRelease(KeyEvent.VK_DOWN);
	
	r.keyPress(KeyEvent.VK_ENTER);
	r.keyPress(KeyEvent.VK_ENTER);
	
	r.keyPress(KeyEvent.VK_CONTROL);
	r.keyPress(KeyEvent.VK_V);
	
	r.keyRelease(KeyEvent.VK_CONTROL);
	r.keyRelease(KeyEvent.VK_V);
	
	
}
}
