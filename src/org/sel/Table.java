package org.sel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Table {
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		WebElement table = driver.findElement(By.id("customers"));
		List<WebElement> rows = table.findElements(By.xpath("//table[@id='customers']/tbody/tr"));
		System.out.println("Total number of Rows ;"+rows.size());
	for (WebElement row:rows) {
		List<WebElement> cells = row.findElements(By.tagName("td"));
	for (WebElement cell:cells) {
		System.out.print(cell.getText());
	}
	System.out.println();
	}
	}

}
