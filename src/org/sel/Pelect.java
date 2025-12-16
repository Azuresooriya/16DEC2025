package org.sel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class Pelect {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https://www.facebook.com/");
		driver.get("https://demoqa.com/select-menu");
		/*
		WebElement createnewacc = driver.findElement(By.xpath("//a[text()='Create new account']"));
		createnewacc.click();
		
		WebElement firstname = driver.findElement(By.name("firstname"));
		firstname.sendKeys("sooriya");
		
		WebElement date = driver.findElement(By.id("day"));
		Select s=new Select(date);
		s.selectByIndex(24);

		WebElement month = driver.findElement(By.id("month"));
		Select s1=new Select(month);
		s1.selectByValue("7");
		/*
		WebElement year = driver.findElement(By.id("year"));
		year.click();
		List<WebElement> alloptions = driver.findElements(By.xpath("//select[@title='Year']//option"));
		for (WebElement y:alloptions) {
			if(y.getText().equals("1989")) {
				y.click();
				break;
			}
		}
	
		List<WebElement> Gender = driver.findElements(By.xpath("//span[@data-type=\"radio\"]//span//label"));
		for(WebElement gender:Gender) {
			if(gender.getText().equals("Female")) {
				gender.click();
				break;
			}
		}
		List<WebElement> options = s1.getOptions();
		System.out.println("Total List of Value ;"+options.size());
		
		for(int i=0;i<options.size();i++) {
			WebElement webElement = options.get(i);
			String text = webElement.getText();
			System.out.println(text);
		
		}
		 System.out.println("***************");
		
		for(WebElement  x:options) {
			String text = x.getText();
			System.out.println(text);
		}
		
		boolean multiple = s1.isMultiple();
		System.out.println("Multiple select possiable or not ;"+multiple);*/
		
		List<WebElement> colors = driver.findElements(By.xpath("(//div[@class=' css-1hwfws3'])[3]//div"));
		for(WebElement color:colors) {
			String text = color.getText();
			if(text.equals("Blue")&& text.equals("Green")) {
				color.click();
			}
		}
		
		
	}
}
