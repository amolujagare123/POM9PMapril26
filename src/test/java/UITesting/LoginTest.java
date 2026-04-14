package UITesting;

import org.openqa.selenium.support.Color;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.Login;
import util.OpenURL;

import static util.UIUtil.*;

public class LoginTest extends OpenURL  {

    Login login;

    @BeforeClass
    public void initLogin()
    {
        login = new Login(driver);
    }

   /* @Test
    public void checkTxtUsernameVisibility()
    {
        boolean expected = true ;
        boolean actual = false;
        try {
             actual = login.txtUser.isDisplayed(); // true
        }
        catch (Exception e)
        {

        }
        Assert.assertEquals(actual,expected,"element not present");
    }*/


    @Test
    public void checkTxtUsernameVisibility()
    {
        boolean expected = true ;
        boolean actual = checkVisibility(login.txtUser);
        Assert.assertEquals(actual,expected,"element not present");
    }

    @Test
    public void checkTxtPasswordVisibility()
    {
        boolean expected = true ;
        boolean actual = checkVisibility(login.txtPassword);
        Assert.assertEquals(actual,expected,"element not present");
    }

    @Test
    public void checkLogoVisibility()
    {
        boolean expected = true;
        boolean actual = checkVisibility(login.logo);
        Assert.assertEquals(actual, expected, "Logo not visible");
    }

    @Test
    public void checkEmailLabelVisibility()
    {
        boolean expected = true;
        boolean actual = checkVisibility(login.emailLabel);
        Assert.assertEquals(actual, expected, "Email label not visible");
    }

    @Test
    public void checkPasswordLabelVisibility()
    {
        boolean expected = true;
        boolean actual = checkVisibility(login.passwordLabel);
        Assert.assertEquals(actual, expected, "Password label not visible");
    }

    @Test
    public void checkLoginButtonVisibility()
    {
        boolean expected = true;
        boolean actual = checkVisibility(login.btnLogin);
        Assert.assertEquals(actual, expected, "Login button not visible");
    }

    @Test
    public void checkForgotPasswordVisibility()
    {
        boolean expected = true;
        boolean actual = checkVisibility(login.forgotPassword);
        Assert.assertEquals(actual, expected, "Forgot Password link not visible");
    }

    @Test
    public void checkTxtUsernameEnability()
    {
        boolean expected = true;
        boolean actual = checkEnability(login.txtUser);
        Assert.assertEquals(actual, expected, "Username field not enabled");
    }

    @Test
    public void checkTxtPasswordEnability()
    {
        boolean expected = true;
        boolean actual = checkEnability(login.txtPassword);
        Assert.assertEquals(actual, expected, "Password field not enabled");
    }

    @Test
    public void checkLoginButtonEnability()
    {
        boolean expected = true;
        boolean actual = checkEnability(login.btnLogin);
        Assert.assertEquals(actual, expected, "Login button not enabled");
    }

    @Test
    public void checkForgotPasswordEnability()
    {
        boolean expected = true;
        boolean actual = checkEnability(login.forgotPassword);
        Assert.assertEquals(actual, expected, "Forgot Password link not enabled");
    }

    @Test
    public void checkEmailLabelSpelling()
    {
        String expected = "Email";
        String actual = checkSpelling(login.emailLabel).trim();
        Assert.assertEquals(actual, expected, "Email label spelling mismatch");
    }

    @Test
    public void checkPasswordLabelSpelling()
    {
        String expected = "Password";
        String actual = checkSpelling(login.passwordLabel).trim();
        Assert.assertEquals(actual, expected, "Password label spelling mismatch");
    }

    @Test
    public void checkLoginButtonSpelling()
    {
        String expected = "Login";
        String actual = checkSpelling(login.btnLogin).trim();
        Assert.assertEquals(actual, expected, "Login button text mismatch");
    }

    @Test
    public void checkForgotPasswordSpelling()
    {
        String expected = "I forgot my password";
        String actual = checkSpelling(login.forgotPassword).trim();
        Assert.assertEquals(actual, expected, "Forgot Password text mismatch");
    }

    @Test
    public void checkEmailWatermark()
    {
        String expected = "Email";
        String actual = checkWatermark(login.txtUser).trim();
        Assert.assertEquals(actual, expected, "Email watermark mismatch");
    }

    @Test
    public void checkPasswordWatermark()
    {
        String expected = "Password";
        String actual = checkWatermark(login.txtPassword).trim();
        Assert.assertEquals(actual, expected, "Password watermark mismatch");
    }

    @Test
    public void checkEmailLabelFontSize()
    {
        String expected = "14px";
        String actual = checkStyle(login.emailLabel, "font-size");
        Assert.assertEquals(actual, expected, "Email label font size mismatch");
    }

    @Test
    public void checkPasswordLabelFontSize()
    {
        String expected = "14px";
        String actual = checkStyle(login.passwordLabel, "font-size");
        Assert.assertEquals(actual, expected, "Password label font size mismatch");
    }

    @Test
    public void checkEmailLabelFontFamilyExact()
    {
        String expected = "-apple-system, system-ui, BlinkMacSystemFont, \"Segoe UI\", Roboto, \"Helvetica Neue\", Arial, sans-serif";

        String actual = checkStyle(login.emailLabel, "font-family");

        Assert.assertEquals(actual, expected, "Email label font-family mismatch");
    }

    @Test
    public void checkEmailLabelFontFamilyExact2()
    {
        String expected = "-apple-system,system-ui,BlinkMacSystemFont,SegoeUI,Roboto,Helvetica Neue,Arial,sans-serif";

        String actual = checkStyle(login.emailLabel, "font-family");

        // Normalize (remove quotes and spaces)
        actual = actual.replace("\"", "").replace(" ", "");




        Assert.assertEquals(actual, expected, "Email label font-family mismatch");
    }


    @Test
    public void checkEmailLabelFontFamilyExact3()
    {
        String expected = "sans-serif";

        String actual = checkStyle(login.emailLabel, "font-family");

        boolean result = actual.contains(expected);
        Assert.assertTrue(result,"the expected font is not present in the font family");
       // Assert.assertEquals(actual, expected, "Email label font-family mismatch");
    }

    @Test
    public void checkBtnBackgroundLoginColor()
    {
        String expected = "#2C8EDD";
        String rgbColor = checkStyle(login.btnLogin, "background-color");

        String actual = Color.fromString(rgbColor).asHex().toUpperCase();

        Assert.assertEquals(actual, expected, "Email label font size mismatch");
    }


}
