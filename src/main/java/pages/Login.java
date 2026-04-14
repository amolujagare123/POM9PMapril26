package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
   /* WebDriver driver;
    WebElement txtUser = driver.findElement(By.id("email"));
    txtUser.sendKeys("dsds");
    */

    // Logo
    @FindBy(xpath = "//img[contains(@class,'login-logo')]")
    public WebElement logo;

    // Email Label
    @FindBy(xpath = "//label[@for='email']")
    public WebElement emailLabel;

    // Password Label
    @FindBy(xpath = "//label[@for='password']")
    public WebElement passwordLabel;


    @FindBy(id = "email")
    public WebElement txtUser;

    @FindBy(id="password")
    public WebElement txtPassword;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement btnLogin;

    @FindBy(xpath = "//a[@class='btn btn-default']")
    public WebElement forgotPassword;

    public void clickForgotPassword()
    {
        forgotPassword.click();
    }

    public Login(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public void setUsername(String username)
    {
        txtUser.sendKeys(username);
    }

    public void setPassword(String password)
    {
        txtPassword.sendKeys(password);
    }

    public void clickLogin()
    {
        btnLogin.click();
    }

}
