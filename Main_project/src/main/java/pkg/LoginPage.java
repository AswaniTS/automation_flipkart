package pkg;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    // locators
    By LoginClick = By.xpath("/html/body/div[5]/div/div/div/div[2]/div/form/div[1]/input");
    By RequestOtp = By.xpath("//button[contains(text(),'Request OTP')]");
    By VerifyOtp = By.xpath("//button[contains(text(),'Verify')]");

    // constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // actions
    public void clicklogin(String mnum) {
        wait.until(ExpectedConditions.elementToBeClickable(LoginClick)).sendKeys(mnum);
    }

    public void requestotp() {
        wait.until(ExpectedConditions.elementToBeClickable(RequestOtp)).click();
    }

    public void verifyotp() {
        wait.until(ExpectedConditions.elementToBeClickable(VerifyOtp)).click();
    }
}