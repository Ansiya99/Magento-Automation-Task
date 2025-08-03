package tests;
import utils.BaseTest;
import org.junit.Test;

import pages.SignInPage;

public class SignInTest extends BaseTest {

    @Test
    public void testValidLogin() {
        SignInPage page = new SignInPage(driver);
        page.navigateToSignInPage();
        page.enterCredentials("ansiyapositivetest@gmail.com", "Ansiya@123");
        page.submitLogin();
    }

    @Test
    public void testInvalidPassword() {
        SignInPage page = new SignInPage(driver);
        page.navigateToSignInPage();
        page.enterCredentials("ansiyapositivetest@gmail.com", "WrongPass");
        page.submitLogin();
    }

    @Test
    public void testEmptyCredentials() {
        SignInPage page = new SignInPage(driver);
        page.navigateToSignInPage();
        page.enterCredentials("", "");
        page.submitLogin();
    }

    @Test
    public void testUnregisteredEmail() {
        SignInPage page = new SignInPage(driver);
        page.navigateToSignInPage();
        page.enterCredentials("notexist@gmail.com", "Ansiya@123");
        page.submitLogin();
    }
}
