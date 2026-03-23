package pages;

import constants.WaitTimeOut;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DashBoardPage extends CommonPage{

    private By byBtnEditUserInfor = By.xpath("//button[@class='w-auto underline font-bold text-sm']");
    private By byTxtFullName = By.id("name");
    private By byTxtEmail = By.id("email");
    private By byTxtPhoneNumber = By.id("phone");
    private By byTxtBirthday = By.id("birthday");
    private By byTxtGender = By.xpath("//div[@name='gender']");
    private By byBtnUpdate = By.xpath("//span[text()='Cập nhật']/..");

    public DashBoardPage(WebDriver driver) {
        super(driver);
    }

    public void clickEditInforUser () {
        waitForPresentOfElementLocated(byBtnEditUserInfor, WaitTimeOut.DEFAULT_TIMEOUT);
        click(byBtnEditUserInfor);
    }

    public void enterFullName(String fullName) {
        sendKeys(byTxtFullName, fullName);
    }

    public void enterEmail(String email) {
        sendKeys(byTxtEmail, email);
    }

    public void enterPhoneNumber(String phoneNumber) {
        sendKeys(byTxtPhoneNumber, phoneNumber);
    }
    public void enterBirthday (String birthday)  {
//        selectDate(byTxtBirthday, birthday);
        // dd/MM/yyyy
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate date = LocalDate.parse(birthday, formatter);

        String day = String.valueOf(date.getDayOfMonth());
        String month = date.getMonth().name().substring(0, 1)
                + date.getMonth().name().substring(1, 3).toLowerCase(); // Jan, Feb...
        int year = date.getYear();

        // Mở date picker
        click(byTxtBirthday);

        // Click vào header để mở year panel
        By headerMonth = By.xpath("//button[@class = 'ant-picker-month-btn']");
        click(headerMonth);
        By headerYear = By.xpath("//button[@class = 'ant-picker-year-btn']");
        click(headerYear);

        // ===== auto next/prev decade =====
        while (true) {
            // Lấy decade hiện tại hiển thị (vd: "1990-1999")
            By byDecadeText = By.xpath("//button[@class ='ant-picker-decade-btn']");
            WebElement lblDecadeText = driver.findElement(byDecadeText);
            String decadeText = lblDecadeText.getText();
            String[] parts = decadeText.split("-");
            int startDecade = Integer.parseInt(parts[0]);
            int endDecade = Integer.parseInt(parts[1]);

            if (year >= startDecade && year <= endDecade) {
                break; // year nằm trong decade hiện tại
            } else if (year < startDecade) {
                // click prev decade
                By btnPrev = By.xpath("//button[@class = 'ant-picker-header-super-prev-btn']");
                click(btnPrev);
            } else {
                // click next decade
                By btnNext = By.xpath("//button[@class ='ant-picker-header-super-next-btn']");
                click(btnNext);
            }
        }

        // Chọn year
        By selectYear = By.xpath(String.format("//div[text()='%d']", year));
        click(selectYear);

        // Chọn month
        By selectMonth = By.xpath((String.format("//div[text()='%s']", month)));
        click(selectMonth);

        // Chọn day
        By selectDay = By.xpath((String.format("//td//div[text()='%s']", day)));
        click(selectDay);
    }
    public void enterGender (String gender) {
        click(byTxtGender);
    }

    public void waitForDashBoard() {
        waitForPresentOfElementLocated(byBtnEditUserInfor, WaitTimeOut.DEFAULT_TIMEOUT);
    }

    public void clickUpdate() {
        click(byBtnUpdate);
    }
}
