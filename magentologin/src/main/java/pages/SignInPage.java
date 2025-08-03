package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignInPage {
    private WebDriver driver;

    public SignInPage(WebDriver driver) {
        this.driver = driver;
    }

    private By signInLink = By.xpath("/html/body/div[2]/header/div[1]/div/ul/li[2]/a");
    private By email = By.id("email");
    private By password = By.id("pass");
    private By signInButton = By.id("send2");

    public void navigateToSignInPage() {
        driver.get("https://magento.softwaretestingboard.com/");
        driver.findElement(signInLink).click();
    }

    public void enterCredentials(String userEmail, String userPassword) {
        driver.findElement(email).sendKeys(userEmail);
        driver.findElement(password).sendKeys(userPassword);
    }

    public void submitLogin() {
        driver.findElement(signInButton).click();
    }
}