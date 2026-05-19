import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
public class Domaci {
//Domaci
//• Otvoriti Google
//• Otvorite 4 nova taba (ukupno 5 tabova sa početnim)
//• Navigacija: Na svakom tabu otvorite po jedan od sledećih sajtova:
//
//https://www.wikipedia.org/
//https://www.github.com/
//https://www.reddit.com/
//https://www.bbc.com/
//https://www.joberty.com/
//
//Prođite kroz sve otvorene tabove
//
//Na svakom tabu ispišite naslov stranice (Title) u konzoli
//Ako naslov stranice sadrži reč "GitHub" ili "Reddit", taj tab ostavite otvoren
//Sve ostale tabove zatvorite
//driver.getTitle() -> vraća title
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.wikipedia.org/");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");

        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

        driver.switchTo().window(tabs.get(1));
        driver.navigate().to("https://www.github.com/");

        driver.switchTo().window(tabs.get(2));
        driver.navigate().to("https://www.reddit.com/");

        driver.switchTo().window(tabs.get(3));
        driver.navigate().to("https://www.bbc.com/");

        driver.switchTo().window(tabs.get(4));
        driver.navigate().to("https://www.joberty.com/");

        for (int i = 0; i < tabs.size(); i++) {
            driver.switchTo().window(tabs.get(i));
            String title = driver.getTitle();
            System.out.println("Title: " + title);

            if (!(title.contains("GitHub") || title.contains("Reddit"))) {
                driver.close();
            }
        }
    }
}
