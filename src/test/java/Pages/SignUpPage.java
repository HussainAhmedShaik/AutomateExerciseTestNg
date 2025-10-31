package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class SignUpPage {


    WebDriver driver;
    public SignUpPage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(this.driver,this);
    }

    private By signUpText=By.xpath("//h2[normalize-space()='New User Signup!']");
    private By signUpName=By.xpath("//input[@placeholder='Name']");
    private By signUpMail=By.xpath("//input[@data-qa='signup-email']");
    private By signUpButton=By.xpath("//button[normalize-space()='Signup']");
    private By accountInformationHeader=By.xpath("//b[normalize-space()='Enter Account Information']");
    private By titleMr = By.id("id_gender1");
    private By titleMrs = By.id("id_gender2");
    private By passwordField = By.xpath("//input[@id=\"password\"]");
    private By daysDropDown=By.xpath("//select[@id='days']");
    private By monthDropDown=By.xpath("//select[@id='months']");
    private By yearDropDown=By.xpath("//select[@id='years']");
    private By newsletterCheckbox = By.id("newsletter");
    private By specialOffersCheckbox = By.id("optin");
    private By firstNameField = By.id("first_name");
    private By lastNameField = By.id("last_name");
    private By companyField = By.id("company");
    private By address1Field = By.id("address1");
    private By address2Field = By.id("address2");
    private By countryDropdown = By.id("country");
    private By stateField = By.id("state");
    private By cityField = By.id("city");
    private By zipcodeField = By.id("zipcode");
    private By mobileNumberField = By.id("mobile_number");
    private By createAccountButton = By.xpath("//button[@data-qa='create-account']");
    private By successMessage = By.xpath("//b[normalize-space()='Account Created!']");

    public Boolean signUpTextIsDisplayed(){
        WebElement signupTextField= driver.findElement(signUpText);
        return signupTextField.isDisplayed();
    }


    public void EnterName(String Name){
        WebElement signUpNameField= driver.findElement(signUpName);
        signUpNameField.sendKeys(Name);
    }

    public void EnterEmail(String Email){
        WebElement signUpMailField=driver.findElement(signUpMail);
        signUpMailField.sendKeys(Email);
    }

    public void clickSignUp(){
        WebElement signUpField= driver.findElement(signUpButton);
        signUpField.click();
    }

    public String getAccountText(){
        WebElement getAccountFiled= driver.findElement(accountInformationHeader);
        return getAccountFiled.getText();
    }

    public void selectGender(String gender){
        if(gender.equalsIgnoreCase("male")){
            WebElement MaleFieldButton=driver.findElement(titleMr);
            MaleFieldButton.click();
        }else{
            WebElement FemaleFieldButton=driver.findElement(titleMrs);
            FemaleFieldButton.click();
        }
    }

    public void enterPassword(String password) {
       WebElement passwordFiled= driver.findElement(passwordField);
       passwordFiled.sendKeys(password);
    }
    public void selectDateOfBirth(String day,String Month,String Year){
        WebElement Day= driver.findElement(daysDropDown);
        Select scDay=new Select(Day);
        for(WebElement option:scDay.getOptions()){
            if(option.getText().trim().equalsIgnoreCase(day)){
                scDay.selectByVisibleText(option.getText().trim());
                break;
            }
        }


        WebElement month= driver.findElement(monthDropDown);
        Select scMonth=new Select(month);
        for(WebElement option:scMonth.getOptions()){
            if(option.getText().trim().equalsIgnoreCase(Month)){
                scMonth.selectByVisibleText(option.getText().trim());
                break;
            }
        }

        WebElement year= driver.findElement(yearDropDown);
        Select scYear=new Select(year);
        for(WebElement option:scYear.getOptions()){
            if(option.getText().trim().equalsIgnoreCase(Year)){
                scYear.selectByVisibleText(option.getText().trim());
                break;
            }
        }

    }

    public void checkOnNewsLetter(){
        WebElement newsletter=driver.findElement(newsletterCheckbox);
        newsletter.click();
    }

    public void checkOnSpecialOffers(){
        WebElement specialOffers=driver.findElement(specialOffersCheckbox);
        specialOffers.click();
    }

    public void fillAddressDetails(String firstName, String lastName, String company,
                                   String address1, String address2, String country,
                                   String state, String city, String zipcode, String mobile){
        WebElement FirstName=driver.findElement(firstNameField);
        FirstName.sendKeys(firstName);

        WebElement LastName=driver.findElement(lastNameField);
        LastName.sendKeys(lastName);

        WebElement Company=driver.findElement(companyField);
        Company.sendKeys(company);

        WebElement Address1=driver.findElement(address1Field);
        Address1.sendKeys(address1);

        WebElement Address2=driver.findElement(address2Field);
        Address2.sendKeys(address2);

        WebElement Country=driver.findElement(countryDropdown);
        Select scCountry=new Select(Country);
        scCountry.selectByVisibleText(country);
        //Country.sendKeys(country);

        WebElement State=driver.findElement(stateField);
        State.sendKeys(state);

        WebElement City=driver.findElement(cityField);
        City.sendKeys(city);

        WebElement ZipCode=driver.findElement(zipcodeField);
        ZipCode.sendKeys(zipcode);

        WebElement Mobile=driver.findElement(mobileNumberField);
        Mobile.sendKeys(mobile);

    }

    public void clickOnCreateAccount(){
        WebElement createAccount= driver.findElement(createAccountButton);
        createAccount.click();
    }

    public boolean verifyAccountCreatedIsDisplayed(){
        WebElement successMessageFiled= driver.findElement(successMessage);
        return successMessageFiled.isDisplayed();
    }







}
