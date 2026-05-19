import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import java.time.Duration;

public class DomaciRegistracijaLogin {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();

    }

    @BeforeMethod
    public void pageSetUp() {

        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.navigate().to("https://practice.expandtesting.com/login");
    }

    @Test(priority = 1)
    public void userCanRegister() throws InterruptedException {

        WebElement registerLink = driver.findElement(By.cssSelector("a[href='/register']"));
        registerLink.click();
        Thread.sleep(4000);
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement confirmPasswordField = driver.findElement(By.id("confirmPassword"));
        WebElement registerButton = driver.findElement(By.cssSelector("button[type='submit']"));
        Thread.sleep(4000);

        usernameField.sendKeys("milicaaaaa1234");
        passwordField.sendKeys("Milica123!");
        confirmPasswordField.sendKeys("Milica123!");

        registerButton.click();
        Thread.sleep(4000);
        WebElement successMessage = driver.findElement(By.className("alert"));

        Assert.assertTrue(successMessage.isDisplayed());
    }

    @Test
    public void userCanLogIn() throws InterruptedException {

        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));

        usernameField.sendKeys("practice");
        passwordField.sendKeys("SuperSecretPassword!");
        loginButton.click();
        // Provera URL-a
        Assert.assertEquals(driver.getCurrentUrl(), "https://practice.expandtesting.com/secure");

        // Provera poruke
        WebElement successMessage = driver.findElement(By.id("flash"));
        Assert.assertTrue(successMessage.isDisplayed());
    }

    @AfterMethod
        public void tearDown() {
        driver.manage().deleteAllCookies();
        driver.quit();
    }
}
