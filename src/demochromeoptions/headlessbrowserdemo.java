package demochromeoptions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.edge.EdgeOptions;

import liabrary.Reuseability;

public class headlessbrowserdemo {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./chrome browser driver/chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		
		options.addArguments("headless");
		options.addArguments("window-size-1366x768");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		Reuseability.capturedScreenShot(driver, "1.launch the application");
		System.out.println("browser title is: " + driver.getTitle());
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("log_email")).sendKeys("9898989898");
		Reuseability.capturedScreenShot(driver, "2. Enter the username");
		
		driver.findElement(By.id("log_password")).sendKeys("tanya70111");
		Reuseability.capturedScreenShot(driver, "3. Enter the password");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		Reuseability.capturedScreenShot(driver, "4. Click submit application");
		
		driver.quit();

	}

}
