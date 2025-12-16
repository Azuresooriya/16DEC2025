package org.sel;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class facebooklogin {
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https://www.facebook.com/");
		
		//WebElement mail = driver.findElement(By.id("email"));
		//mail.sendKeys("Sooriya");
		
		//WebElement pass = driver.findElement(By.id("pass"));
		//pass.sendKeys("sooriya123");
		
		//driver.findElement(By.name("login")).click();
		
		//driver.findElement(By.cssSelector("input#email")).sendKeys("Sooriya");
		
		//driver.findElement(By.cssSelector("#pass")).sendKeys("sooriya");
		
		//WebElement logo = driver.findElement(By.cssSelector("img.fb_logo"));
		////boolean displayed = logo.isDisplayed();
		//System.out.println(displayed);
		//String text = logo.getText();
		//System.out.println(text);
		
		////boolean enabled = driver.findElement(By.cssSelector("input[data-testid=\"royal-email\"]")).isEnabled();
		//System.out.println(enabled);
		
		//WebElement text = driver.findElement(By.tagName("h2"));
		//String text2 = text.getText();
		//System.out.println(text2);
		
		//driver.findElement(By.linkText("Forgotten password?")).click();
		//driver.findElement(By.partialLinkText("Forgotten")).click();
		
		//driver.findElement(By.xpath("/html/body/div/div/div/div/div/div/div/div/div/form/div/div/input")).sendKeys("sooriya");
		//driver.get("https://www.greenstechnologys.com/");
		//driver.findElement(By.xpath("//input[@data-testid='royal-email']")).sendKeys("sooriya");
		//driver.findElement(By.xpath("//input[@class='inputtext _55r1 _6luy _9npi']")).sendKeys("sooriya321");
		
//		WebElement txt = driver.findElement(By.xpath("//h1[text()='No 1 Software Training Institutes in Chennai with Placements']"));
//		String text = txt.getText();
//		System.out.println(text);
//		WebElement txt = driver.findElement(By.xpath("//p[contains(text(),'leading Training and Placements company in Chennai.')]"));
//		String text = txt.getText();
//		System.out.println(text);
		
//		WebElement text = driver.findElement(By.xpath("//span[contains(@class,'blue_text')]"));
//		String text2 = text.getText();
//		System.out.println(text2);
		
		driver.get("https://www.amazon.in/");
		
		WebElement searchBox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox'and@type='text']"));
		searchBox.sendKeys("Mobile");
		
		WebElement searchBox1 = driver.findElement(By.xpath("//input[@type='text' or @name='field-keywords']"));
		searchBox1.sendKeys("accessories",Keys.ENTER);
		
		
	}
	
}
