package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class LoginPage extends CommonPage {

    private By byTxtEmailLogin = By.id("email");
    private By byTxtPasswordLogin = By.id("password");
    private By byBtnLogin = By.xpath("//button[@type='submit']");
    private By byBtnRegister = By.xpath("(//button[text()='Đăng ký'])[2]");

    public LoginPage (WebDriver driver){
        super(driver);
    }

    /**
     * Enter value on account textbox
     * @param email
     */
    public void enterAccount (String email) {
      sendKeys(byTxtEmailLogin, email);
    }

    public void enterPassword (String password) {
       sendKeys(byTxtPasswordLogin, password);
    }

    public void clickRegister() {
        click(byBtnRegister);
    }

    public void clickLogin () {
       click(byBtnLogin);
    }

    public void login (String username, String password) {
        enterAccount(username);
        enterPassword(password);
        clickLogin();
    }
}
