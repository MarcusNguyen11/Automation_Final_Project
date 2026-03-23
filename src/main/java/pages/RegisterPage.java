package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class RegisterPage extends CommonPage {

    private By byTxtFullName = By.id("name");
    private By byTxtEmail = By.xpath("//input[@name='email']");
    private By byTxtPassword = By.xpath("//input[@name='password']");
    private By byTxtPhoneNumber = By.xpath("//input[@name='phone']");
    private By byTxtBirthday = By.xpath("//input[@name='birthday']");
    private By byTxtGender = By.xpath("//div[@name='gender']");
    private By byBtnRegister = By.xpath("//div[@class= 'mt-9']/button");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }



    public void enterPassword(String password) {
        sendKeys(byTxtPassword, password);
    }
    public void enterPasswordRegister(String password) {
        By byTxtPasswordRegister = By.xpath("(//input[@name='password'])[2]");
        sendKeys(byTxtPasswordRegister, password);
    }

    public void enterFullName(String fullName) {
        sendKeys(byTxtFullName, fullName);
    }

    public void enterEmail(String email) {
        sendKeys(byTxtEmail, email);
    }
    public void enterEmailRegister(String email) {
        By byTxtEmailRegister = By.xpath("(//input[@name='email'])[2]");
        sendKeys(byTxtEmailRegister, email);
    }

    public void enterPhoneNumber(String phoneNumber) {
        sendKeys(byTxtPhoneNumber, phoneNumber);
    }
    public void enterBirthday (String birthday) {
        sendKeys(byTxtBirthday, birthday);
    }
    public void enterGender (String gender) {
        click(byTxtGender);
    }

    public void clickRegister() {
        click(byBtnRegister);
    }
}
