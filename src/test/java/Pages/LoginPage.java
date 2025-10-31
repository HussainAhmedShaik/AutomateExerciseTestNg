package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
      WebDriver driver;

      public LoginPage(WebDriver driver){
          this.driver=driver;
          PageFactory.initElements(this.driver,this);
      }

    private By loginHeader = By.xpath("//h2[normalize-space()='Login to your account']");
    private By eMail= By.xpath("//input[@data-qa='login-email']");
    private By password = By.xpath("//input[@placeholder='Password']");
    private By loginButton = By.xpath("//button[normalize-space()='Login']");
    private By loggedInText = By.xpath("//a[contains(text(),'Logged in as')]");
    private By errorMessage = By.xpath("//p[contains(text(),'Your email or password is incorrect!')]");

    public boolean loginHeaderTextIsDisplayed(){
        WebElement loginHeaderElement= driver.findElement(loginHeader);
        return loginHeaderElement.isDisplayed();
    }

    public void enterEmail(String EmailText){
        WebElement eMailFiled= driver.findElement(eMail);
        eMailFiled.sendKeys(EmailText);
    }

    public void enterPassword(String PasswordText){
        WebElement passwordFiled= driver.findElement(password);
        passwordFiled.sendKeys(PasswordText);
    }

    public void clickOnLoginButton(){
        WebElement LoginButton= driver.findElement(loginButton);
        LoginButton.click();
    }

    public String errorMessageText(){
        WebElement errorMessageElement= driver.findElement(errorMessage);
        return errorMessageElement.getText();
    }

    public Boolean getLoginTextIsDisplayed(){
        WebElement loginText= driver.findElement(loggedInText);
        return loginText.isDisplayed();
    }







}
