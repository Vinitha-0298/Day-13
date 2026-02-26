package demo;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandlee {

	public static void main(String[] args) throws InterruptedException {
		
     String url="https://www.tutorialspoint.com/selenium/practice/alerts.php";
     WebDriver driver=new ChromeDriver();
     driver.manage().window().maximize();
     driver.get(url);
     Thread.sleep(2000);
     driver.findElement(By.xpath("//button[@onclick=\"showAlert()\"]")).click();
     Alert alt=driver.switchTo().alert();
     Thread.sleep(2000);
     alt.accept();  
     driver.findElement(By.xpath("//button[@onclick='myPromp()']")).click();
     Alert al=driver.switchTo().alert();
     al.sendKeys("Hi");
     Thread.sleep(2000);
     al.accept();
    }

}
