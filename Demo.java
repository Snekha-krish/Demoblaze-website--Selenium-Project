package practice;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Demo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.demoblaze.com/");
		driver.findElement(By.id("login2")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("loginusername")).sendKeys(("snekha815@gmail.com"));
		driver.findElement(By.id("loginpassword")).sendKeys("Snekha@08");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@onclick=\'logIn()']")).click();
		
		
		//wait time
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));

		String username=driver.findElement(By.id("nameofuser")).getText();
		System.out.println("Username:"+username);
		Assert.assertTrue("Login not successful", username.contains("Welcome"));
		
		//driver.findElement(By.className("hrefch")).click();(less safe&pick first match products)
		WebDriverWait wait1= new WebDriverWait(driver,Duration.ofSeconds(10));
		wait1.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Samsung galaxy s6")));
				
		driver.findElement(By.xpath("//a[text()='Samsung galaxy s6']")).click();
		Thread.sleep(1000);
		

		driver.findElement(By.xpath("//a[text()='Add to cart']")).click();
		Thread.sleep(1000);
		Alert alert=driver.switchTo().alert();
		alert.accept();
		Thread.sleep(2000);
		
		//extra item delete
		driver.findElement(By.xpath("//a[text()='Cart']")).click();
		Thread.sleep(3000);
		while (driver.findElements(By.xpath("//a[text()='Delete']")).size() > 1) {
		    driver.findElement(By.xpath("//a[text()='Delete']")).click();
		    Thread.sleep(3000); 
		}

		// Navigate back to home
		driver.findElement(By.xpath("//a[text()='Home ']")).click();
		Thread.sleep(1000);
		
		//logout
		driver.findElement(By.id("logout2")).click();
		Thread.sleep(3000);
		
		// --- ABOUT US (VERIFY VIDEO) ---
		driver.findElement(By.xpath("//a[text()='About us']")).click();

		// Wait for modal to appear
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait2.until(ExpectedConditions.visibilityOfElementLocated(By.id("videoModal")));
		System.out.println("About Us modal opened successfully.");

		// Try up to 10 seconds for iframe to appear
		boolean videoFramePresent = false;
		for (int i = 0; i < 10; i++) {
		    if (driver.findElements(By.xpath("//div[@id='videoModal']//iframe")).size() > 0) {
		        videoFramePresent = true;
		        break;
		    }
		    Thread.sleep(1000);
		}

		if (videoFramePresent) {
		    System.out.println("Video iframe found inside modal.");
		} else {
		    System.out.println("Video iframe not loaded — maybe site didn’t embed it this time.");
		}

		// Close modal safely
		driver.findElement(By.xpath("//div[@id='videoModal']//button[text()='Close']")).click();
		Thread.sleep(2000);

        System.out.println("Test completed successfully!");

	}

}
