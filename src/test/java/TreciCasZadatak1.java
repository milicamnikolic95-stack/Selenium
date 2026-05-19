import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class TreciCasZadatak1 {
    // Zadatak 5
    // Ulogovati se na wordpress i proverite da li ste ulogovani na vas nalog

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.navigate().to("https://wordpress.com/");

        WebElement loginButton = driver.findElement(By.linkText("Log in"));
        loginButton.click();

        Thread.sleep(5000);

        WebElement emailentry = driver.findElement(By.id("usernameOrEmail"));
        String email = "milicamnikolic95@gmail.com";
        emailentry.sendKeys(email);

        WebElement continueButton = driver.findElement(By.cssSelector("button[type='submit']"));
        continueButton.click();

        WebElement passwordField = driver.findElement(By.id("password"));
        String password = "Mimikica1995*";
        passwordField.sendKeys(password);
        Thread.sleep(8000);
        WebElement logIn = driver.findElement(By.cssSelector("button[type='submit']"));
        logIn.click();

        //ASERTSACIJE
        String expectedURL = "https://wordpress.com/sites";
        String realURL = driver.getCurrentUrl();
        Assert.assertEquals(realURL, expectedURL);

        WebElement howdy = driver.findElement(By.className("masterbar__item-howdy-howdy"));
        Assert.assertTrue(howdy.isDisplayed());
        Assert.assertTrue(howdy.getText().contains("milicamnikolic95"));

    }
}
