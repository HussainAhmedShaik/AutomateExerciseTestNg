package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    WebDriver driver;

    public HomePage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(this.driver,this);
    }

    private By signupLoginButton=By.xpath("//a[normalize-space()='Signup / Login']");
    private By product=By.xpath("//a[@href='/products']");
    private By cart=By.xpath(" //a[normalize-space(text())='Cart']");
    private By testCases=By.xpath("//a[contains(text(),'Test Cases')]");
    private By apiTesting=By.xpath("//a[normalize-space(text())='API Testing']");
    private By videoTutorials=By.xpath("//a[normalize-space()='Video Tutorials']");
    private By contactUs=By.xpath("//a[@href=\"/contact_us\"]");
    private By logo=By.xpath("//img[@alt='Website for automation practice']");


    public void clickSignupORLoginButton(){
        WebElement signUpORLoginButton= driver.findElement(signupLoginButton);
        signUpORLoginButton.click();
    }

    public void clickOnProduct(){
        WebElement productElement= driver.findElement(product);
        productElement.click();
    }
    public void clickOnTestcases(){
        WebElement testCasesElement= driver.findElement(testCases);
        testCasesElement.click();
    }

    public void clickOnCart(){
        WebElement cartElement= driver.findElement(cart);
        cartElement.click();
    }
    public void ClickOnApiTesting(){
        WebElement apiTestingElement=driver.findElement(apiTesting);
        apiTestingElement.click();
    };
    public void ClickOnVideoTutorials(){
        WebElement videoTutorialsElement= driver.findElement(videoTutorials);
        videoTutorialsElement.click();
    };
    public void ClickOnContactUs(){
        WebElement contactUSElement= driver.findElement(contactUs);
        contactUSElement.click();
    };
    public boolean getLogoDisplay(){
        WebElement logoElement= driver.findElement(logo);
        return logoElement.isDisplayed();

    }

}
