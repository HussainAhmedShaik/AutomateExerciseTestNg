package Application.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseClassTest {
    WebDriver driver;


    @BeforeClass
    public void launchBrowser(){
        // Initialize the WebDriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }
    @BeforeMethod
    public void lunchURL(){
        driver.get("https://automationexercise.com/");
    }

    @AfterMethod
    public void printLogout(){
        System.out.println("print logout");
    }

    @AfterClass
    public void tearDown() throws InterruptedException {
        if(driver != null){
            Thread.sleep(3000);
            driver.quit();
        }
    }


}
