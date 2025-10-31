package Application.test;

import Pages.HomePage;
import Pages.LoginPage;
import Pages.SignUpPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageAndSignUPTest extends BaseClassTest {

     WebDriver driver=super.driver;
//    private HomePage home;
//    private LoginPage login;
//    private SignUpPage signup;

     HomePage home=new HomePage(driver);
     LoginPage login=new LoginPage(driver);
     SignUpPage signup=new SignUpPage(driver);

    @Test
    public void checkLoginWithValidCredential(){
        //home = new HomePage(driver);
        //login = new LoginPage(driver);
        //signup = new SignUpPage(driver);
        home.clickSignupORLoginButton();
        Assert.assertTrue(login.loginHeaderTextIsDisplayed(), "Login header not displayed!");
      login.enterEmail("validuser@gmail.com");
      login.enterPassword("validpassword");
      login.clickOnLoginButton();
      Assert.assertTrue(login.getLoginTextIsDisplayed(),"Logged in as username message not displayed");
    }

    @Test
    public void checkLoginWithInValidCredential(){
//        home = new HomePage(driver);
//        login = new LoginPage(driver);
//        signup = new SignUpPage(driver);
        home.clickSignupORLoginButton();
        Assert.assertTrue(login.loginHeaderTextIsDisplayed(), "Login header not displayed!");
        login.enterEmail("123@gmail.com");
        login.enterPassword("validpassword");
        login.clickOnLoginButton();
        Assert.assertEquals(login.errorMessageText(),"Your email or password is incorrect!");
    }

    @Test
    public void SignUpWithNewCredentials(){
//        home = new HomePage(driver);
//        login = new LoginPage(driver);
//        signup = new SignUpPage(driver);
        home.clickSignupORLoginButton();
        Assert.assertTrue(signup.signUpTextIsDisplayed(),"New User Signup!");
        signup.EnterName("hussain123");
        signup.EnterEmail("hussain123@gmail.com");
        signup.clickSignUp();
        Assert.assertEquals(signup.getAccountText(),"Enter Account Information");
        signup.selectGender("male");
        signup.enterPassword("validuser");
        signup.selectDateOfBirth("01","may","1995");
        signup.checkOnNewsLetter();
        signup.checkOnSpecialOffers();
        signup.fillAddressDetails("hussain","shaik","axess","cousrt Street","Hyderabad","India","Telangana","Hyderabad","523001","9878684523");
        signup.clickOnCreateAccount();
        Assert.assertTrue(signup.verifyAccountCreatedIsDisplayed(),"'Account Created!' message not displayed!");

    }


}