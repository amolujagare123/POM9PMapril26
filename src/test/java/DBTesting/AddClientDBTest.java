package DBTesting;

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
import java.sql.*;
import java.time.Duration;
import java.util.ArrayList;

import static util.Conversion.getCountry;
import static util.Conversion.getGender;
import static util.ForDataProvider.getMyData;

public class AddClientDBTest {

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
            String tax
    ) throws ClassNotFoundException, SQLException {


        ArrayList<String> expected = new ArrayList<>();
        expected.add(name);
        expected.add(surname);
        expected.add(language.toLowerCase());
        expected.add(address1);
        expected.add(address2);
        expected.add(city);
        expected.add(state);
        expected.add(zip);
        expected.add(country);
        expected.add(gender);
        expected.add(birthDate);
        expected.add(phone);
        expected.add(fax);
        expected.add(mobile);
        expected.add(email);
        expected.add(website);
        expected.add(vat);
        expected.add(tax);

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

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ip",
                "root","root");
        Statement st = con.createStatement();

        String sql = "select * from ip_clients where client_name='"+name+"'";
        ResultSet rs = st.executeQuery(sql);

        ArrayList<String> actual = new ArrayList<>();

        while (rs.next()) {

            actual.add(rs.getString("client_name"));
            actual.add(rs.getString("client_surname"));
            actual.add(rs.getString("client_language"));
            actual.add(rs.getString("client_address_1"));
            actual.add(rs.getString("client_address_2"));
            actual.add(rs.getString("client_city"));
            actual.add(rs.getString("client_state"));
            actual.add(rs.getString("client_zip"));

            actual.add(getCountry(rs.getString("client_country")));

            actual.add(getGender(rs.getString("client_gender")));

            actual.add(rs.getString("client_birthdate"));

            actual.add(rs.getString("client_phone"));
            actual.add(rs.getString("client_fax"));
            actual.add(rs.getString("client_mobile"));
            actual.add(rs.getString("client_email"));
            actual.add(rs.getString("client_web"));
            actual.add(rs.getString("client_vat_id"));
            actual.add(rs.getString("client_tax_code"));
        }

        System.out.println("expected="+expected);
        System.out.println("actual="+actual);

        //Assert.assertEquals(actual,expected,"Incorrect or No error message");

    }


    @DataProvider
    public Object[][] getData() throws IOException {
        return getMyData("Data/AddClientData.xlsx","DBTesting");
    }
}
