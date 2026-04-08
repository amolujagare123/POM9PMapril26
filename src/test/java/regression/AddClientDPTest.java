package regression;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.AddClient;
import pages.Login;
import pages.Menu;

import java.io.IOException;
import java.time.Duration;

import static util.ForDataProvider.getMyData;

public class AddClientDPTest {

    WebDriver driver ;
    @BeforeClass
    public void doLogin()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://localhost/ip");

        Login login = new Login(driver);
        login.setUsername("amolujagare@gmail.com");
        login.setPassword("admin123");
        login.clickLogin();
    }

    @Test(dataProvider = "getData")
    public void addCustomer(
            String name,
            String surname,
            String language,
            String address1,
            String address2,
            String city,
            String state,
            String zip,
            String country,
            String gender,
            String birthDate,
            String phone,
            String fax,
            String mobile,
            String email,
            String website,
            String vat,
            String tax,
            String expected,
            String xpathActual
    ) {

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        Menu menu = new Menu(driver);
        menu.clickAddClient();

        AddClient clientPage = new AddClient(driver);

        // Client Info
        clientPage.enterClientName(name);
        clientPage.enterClientSurname(surname);

        clientPage.setLanguage(language);

        // Address
        clientPage.enterAddress(
                address1,
                address2,
                city,
                state,
                zip
        );

        // Other Fields
        clientPage.setCountry(country);
        clientPage.setGender(gender);
        clientPage.setBirthDate(birthDate);

        // Contact Details
        clientPage.enterContactDetails(
                phone,
                fax,
                mobile,
                email,
                website
        );

        // Tax Details
        clientPage.enterTaxDetails(
                vat,
                tax
        );

        // Save
          clientPage.clickSave();

        String actual = "";
        try {
            actual = driver.findElement(By.xpath(xpathActual)).getText();
        }
        catch (Exception e)
        {

        }
        System.out.println("Expected="+expected);
        System.out.println("Actual="+actual);

        Assert.assertEquals(actual,expected,"Incorrect or No error message");

    }


    @DataProvider
    public Object[][] getData() throws IOException {
        return getMyData("Data/AddClientData.xlsx","ClientData");
    }
}
