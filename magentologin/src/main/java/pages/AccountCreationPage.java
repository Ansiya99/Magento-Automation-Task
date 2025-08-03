package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountCreationPage {
    private WebDriver driver;

    public AccountCreationPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By firstName = By.id("firstname");
    private By lastName = By.id("lastname");
    private By emailAddress = By.id("email_address");
    private By password = By.id("password");
    private By confirmPassword = By.id("password-confirmation");
    private By createButton = By.xpath("//*[@id=\"form-validate\"]/div/div[1]/button/span");

    
    public void navigateToCreateAccountPage() {
        driver.get("https://magento.softwaretestingboard.com/customer/account/create/");
    }

    public void fillAccountForm(String fName, String lName, String email, String pwd, String confirmPwd) {
        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(emailAddress).sendKeys(email);
        driver.findElement(password).sendKeys(pwd);
        driver.findElement(confirmPassword).sendKeys(confirmPwd);
    }

    public void submitAccountForm() {
        driver.findElement(createButton).click();
    }
}