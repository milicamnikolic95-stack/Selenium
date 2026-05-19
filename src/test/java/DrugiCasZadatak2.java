import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class DrugiCasZadatak2 {
    //Zadatak 4
//Na linku https://practicetestautomation.com/ otici do login stranice, uradite log in i dodajte asertacije
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");

        WebElement practice = driver.findElement(By.id("menu-item-20"));
        practice.click();

        WebElement testLogIn = driver.findElement(By.linkText("Test Login Page"));
        testLogIn.click();

        WebElement logIn = driver.findElement(By.id("username"));
        logIn.sendKeys("student");

        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("Password123");
        Thread.sleep(2000);
        WebElement submit = driver.findElement(By.id("submit"));
        submit.click();

        //ASERTSACIJE
        String expectedURL = "https://practicetestautomation.com/logged-in-successfully/";
        String realURL = driver.getCurrentUrl();
        Assert.assertEquals(realURL, expectedURL);

        WebElement loggedin = driver.findElement(By.className("post-title"));
        Assert.assertEquals(loggedin.getText(), "Logged In Successfully");

        WebElement loggOut = driver.findElement(By.linkText("Log out"));
        Assert.assertEquals(loggOut.getText(), "Log out");
        

    }
}
