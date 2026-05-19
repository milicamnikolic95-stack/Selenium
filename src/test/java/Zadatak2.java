import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import javax.security.sasl.Sasl;
import java.util.ArrayList;

public class Zadatak2 {
    //Zadatak 2
//Otvoriti browser i jos 5 tabova
//Na svakom tabu otvoriti URL po zelji
//Zatvoriti sve tabove osim onog gde je otvoren Google
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.google.com/");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");

        ArrayList<String> lista = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(lista.get(1));
        driver.navigate().to("https://www.facebook.com/");

        driver.switchTo().window(lista.get(2));
        driver.navigate().to("https://www.kupujemprodajem.com/");

        driver.switchTo().window(lista.get(3));
        driver.navigate().to("https://youtube.com");

        driver.switchTo().window(lista.get(4));
        driver.navigate().to("https://rs.linkedin.com/");

        driver.switchTo().window(lista.get(5));
        driver.navigate().to("https://www.joberty.com/");

       // for (int i = 1; i <= lista.size(); i++) {
        //    driver.switchTo().window(lista.get(i));
        //    driver.close();
       // }
        for (int i = 0; i < lista.size(); i++) {
            driver.switchTo().window(lista.get(i));
            System.out.println(driver.getCurrentUrl());
            if (!driver.getCurrentUrl().equals("https://www.google.com/")) {
                driver.close();
            }
        }
       



    }
}