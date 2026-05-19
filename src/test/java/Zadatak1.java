import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.webdriver.WebDriverBrowser;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Zadatak1 {
    public static void main(String[] args) {
//Zadatak 1
//Pokrenite browser, idite na Linkedin sajt, uradite refresh, idite na Joberty sajt
//vratite se nazad i odstampajte poslednji URL na kom se nalazite
//na kraju zatvorite driver

        WebDriverManager.chromedriver().setup();
        WebDriver novidriver = new ChromeDriver();
        novidriver.manage().window().maximize();

        novidriver.navigate().to("https://rs.linkedin.com/");
        novidriver.navigate().refresh();
        novidriver.navigate().to("https://www.joberty.com/");
        novidriver.navigate().back();
        System.out.println(novidriver.getCurrentUrl());
        novidriver.quit();








    }
}