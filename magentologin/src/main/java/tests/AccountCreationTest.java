package tests;
import pages.AccountCreationPage;
import utils.BaseTest;
import org.junit.Test;

public class AccountCreationTest extends BaseTest {

    @Test
    public void testValidAccountCreation() {
        AccountCreationPage page = new AccountCreationPage(driver);
        page.navigateToCreateAccountPage();
        page.fillAccountForm("Ansiya", "PA", "ansiyapositivetest@gmail.com", "Ansiya@123", "Ansiya@123");
        page.submitAccountForm();
    }

    @Test
    public void testInvalidEmailFormat() {
        AccountCreationPage page = new AccountCreationPage(driver);
        page.navigateToCreateAccountPage();
        page.fillAccountForm("Ansiya", "PA", "invalid-email", "Ansiya@123", "Ansiya@123");
        page.submitAccountForm();
    }

    @Test
    public void testPasswordMismatch() {
        AccountCreationPage page = new AccountCreationPage(driver);
        page.navigateToCreateAccountPage();
        page.fillAccountForm("Ansiya", "PA", "mismatchtest@gmail.com", "Ansiya@123", "Wrong@123");
        page.submitAccountForm();
    }

    @Test
    public void testEmptyFields() {
        AccountCreationPage page = new AccountCreationPage(driver);
        page.navigateToCreateAccountPage();
        page.fillAccountForm("", "", "", "", "");
        page.submitAccountForm();
    }

    @Test
    public void testWeakPassword() {
        AccountCreationPage page = new AccountCreationPage(driver);
        page.navigateToCreateAccountPage();
        page.fillAccountForm("Ansiya", "PA", "weakpass@gmail.com", "123", "123");
        page.submitAccountForm();
    }
}