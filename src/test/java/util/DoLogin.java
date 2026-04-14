package util;

import org.testng.annotations.BeforeClass;
import pages.Login;

public class DoLogin extends OpenURL {


    @BeforeClass
    public void doLogin()
    {
        Login login = new Login(driver);
        login.setUsername("amolujagare@gmail.com");
        login.setPassword("admin123");
        login.clickLogin();
    }
}
