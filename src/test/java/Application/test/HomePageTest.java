package Application.test;

import Pages.HomePage;
import Pages.LoginPage;
import Pages.SignUpPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class HomePageTest extends BaseClassTest {
     WebDriver driver=super.driver;
     HomePage home;


    @Test
     public void HomepageLinks(){
        home = new HomePage(driver);
        home.ClickOnVideoTutorials();
    }
}
