package test;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import org.openqa.selenium.support.ui.Select;

public class First_exam {
  @Test
  
  public void opening() throws Exception {
	  
	  FileReader fr = new FileReader("C:\\Users\\Sridhar.mandava\\eclipse-workspace\\selenium\\LearnTestNg\\src\\test\\input.properties");
	  Properties p = new Properties();
	  p.load(fr);
	  WebDriver d= new ChromeDriver();
	  d.get(p.getProperty("Url"));
		Thread.sleep(1000);
		String s1=d.getWindowHandle();
		d.switchTo().newWindow(WindowType.TAB);
		
		String s2=d.getWindowHandle();
		d.get(p.getProperty("Url1"));  
		d.switchTo().window(s1);
	  
	  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	  
	  d.manage().window().maximize();
	  
	  //d.get(p.getProperty("Url1"));
	  
	  WebElement e1 = d.findElement(By.id("vfb-5"));
	  e1.sendKeys(p.getProperty("F_Name"));
	  
	  WebElement e2 = d.findElement(By.id("vfb-7"));
	  e2.sendKeys(p.getProperty("F_Name"));
	  
	  WebElement e3 = d.findElement(By.id("vfb-31-1"));
	  e3.click();
	  
	  WebElement e4 = d.findElement(By.id("vfb-14"));
	  e4.sendKeys(p.getProperty("Email"));
	  
	  WebElement e5 = d.findElement(By.id("vfb-3"));
	  e5.sendKeys(p.getProperty("Value"));
	  
//	  WebElement countryDropdown = d.findElement(By.xpath("//span[@role=\"combobox\"]"));
//	  
//	  countryDropdown.sendKeys("India");
//	  countryDropdown.click();
	  
	  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.findElement(By.xpath("//span[@aria-controls=\"select2-vfb-13-country-container\"]")).click();
		
		  //d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		Thread.sleep(4000);
	//0	d.findElement(By.xpath("//span[@title=\"Argentina\"]")).click();
		//d.findElement(By.xpath("//li[@id=\"select2-vfb-13-country-result-s9ml-Argentina\"]")).click();  
		d.findElement(By.xpath("//input[@type=\"search\"]")).sendKeys("India");
		Thread.sleep(4000);
		d.findElement(By.xpath("//li[@role=\"option\"]")).click();
		
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		d.findElement(By.xpath("//input[@type=\"submit\"]"));
		
		
		System.out.println(d.getTitle());
		System.out.println(e1.getAttribute("value"  ));

		System.out.println(e5.getAttribute("value"  ));

  }
}
