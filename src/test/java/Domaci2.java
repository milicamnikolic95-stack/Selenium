import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Domaci2 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.saucedemo.com/");

        WebElement username = driver.findElement(By.id("user-name"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));
        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");

        loginButton.click();
        Thread.sleep(2000);

        // Asertacija
        String expectedUrl = "https://www.saucedemo.com/inventory.html";
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl, expectedUrl);


        // NEVALIDNI KREDENCIJALI
        driver.navigate().to("https://www.saucedemo.com/");
        Thread.sleep(2000);
        WebElement username2 = driver.findElement(By.id("user-name"));
        WebElement password2 = driver.findElement(By.id("password"));
        WebElement loginButton2 = driver.findElement(By.id("login-button"));
        username2.sendKeys("milica");
        password2.sendKeys("12345");
        loginButton2.click();

        Thread.sleep(2000);

        WebElement errorMessage = driver.findElement(By.tagName("h3"));
        String expectedMessage = "Epic sadface: Username and password do not match any user in this service";
        String actualMessage = errorMessage.getText();
        Assert.assertEquals(actualMessage, expectedMessage);

    }
}