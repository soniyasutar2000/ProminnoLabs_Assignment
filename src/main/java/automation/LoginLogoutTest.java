package automation;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LoginLogoutTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open Website
        driver.get("https://passport.passport365ct.shop/");

        // Login
        driver.findElement(By.name("username")).sendKeys("indigo@yopmail.com");
        driver.findElement(By.id("password")).sendKeys("Pa$$w0rd!");

        driver.findElement(By.cssSelector("button[data-testid='login-submit-button-test']")).click();

        Thread.sleep(5000);

        System.out.println("Login Successful");

        // Click Profile
        WebElement profile = driver.findElement(By.cssSelector("div.user-toggle"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", profile);

        Thread.sleep(3000);

        // Click Sign Out
        WebElement signOut = driver.findElement(By.xpath("//span[text()='Sign Out']"));
        js.executeScript("arguments[0].click();", signOut);

        Thread.sleep(3000);

        System.out.println("Logout Successful");

        driver.quit();
    }
}