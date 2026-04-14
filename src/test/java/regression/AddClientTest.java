package regression;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.AddClient;
import pages.Login;
import pages.Menu;
import util.DoLogin;

import java.time.Duration;

public class AddClientTest extends DoLogin {


    @Test
    public void addCustomer()
    {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        Menu menu = new Menu(driver);
        menu.clickAddClient();

        AddClient clientPage = new AddClient(driver);

        



        // Fill Client Details
        clientPage.enterClientName("Amol");
        clientPage.enterClientSurname("Ujagare");
        clientPage.setActive(true);
        clientPage.setLanguage("spanish");
        // Address
        clientPage.enterAddress(
                "Pune Street",
                "Near IT Park",
                "Pune",
                "Maharashtra",
                "411033"
        );

        clientPage.setCountry("China");
        clientPage.setGender("Female");
        clientPage.setBirthDate("05-Sep-1985");

        // Contact Details
        clientPage.enterContactDetails(
                "1234567890",
                "020123456",
                "9876543210",
                "amol@test.com",
                "www.scriptinglogic.com"
        );

        // Tax Details
        clientPage.enterTaxDetails(
                "VAT12345",
                "TAX67890"
        );


        // Save
      //  clientPage.clickSave();
    }
}
