package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static util.TestUtil.formatProperCase;

public class AddClient {
     WebDriver driver;

    public AddClient(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@id='client_birthdate']")
    WebElement txtBirthdate;

    public void setBirthDate(String birthDate)
    {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].setAttribute('value','"+birthDate+"')" , txtBirthdate);
    }


    @FindBy (id = "select2-client_language-container")
    WebElement containerLanguage;

    @FindBy(xpath = "//input[@aria-label='Search']")
    WebElement searchBox;

    public void setLanguage(String language)
    {
        language = formatProperCase(language);

        containerLanguage.click();
        searchBox.sendKeys(language);
        driver.findElement(By.xpath("//li[normalize-space()='"+language+"']")).click();
    }

    @FindBy (id = "select2-client_country-container")
    WebElement containerCountry;

    public void setCountry(String country)
    {
        country = formatProperCase(country);
        containerCountry.click();
        searchBox.sendKeys(country);
        driver.findElement(By.xpath("//li[normalize-space()='"+country+"']")).click();
    }

    @FindBy (id = "select2-client_gender-container")
    WebElement containerGender;

    public void setGender(String gender)
    {
        gender = formatProperCase(gender);
        containerGender.click();
        driver.findElement(By.xpath("//li[normalize-space()='"+gender+"']")).click();
    }

    // HEADER
    @FindBy(id = "btn-submit")
    WebElement saveButton;

    @FindBy(id = "btn-cancel")
    WebElement cancelButton;

    // PERSONAL INFO
    @FindBy(id = "client_name")
    WebElement clientName;

    @FindBy(id = "client_surname")
    WebElement clientSurname;

    @FindBy(id = "client_active")
    WebElement activeCheckbox;

    // ADDRESS
    @FindBy(id = "client_address_1")
    WebElement address1;

    @FindBy(id = "client_address_2")
    WebElement address2;

    @FindBy(id = "client_city")
    WebElement city;

    @FindBy(id = "client_state")
    WebElement state;

    @FindBy(id = "client_zip")
    WebElement zipCode;

    // CONTACT INFO
    @FindBy(id = "client_phone")
    WebElement phone;

    @FindBy(id = "client_fax")
    WebElement fax;

    @FindBy(id = "client_mobile")
    WebElement mobile;

    @FindBy(id = "client_email")
    WebElement email;

    @FindBy(id = "client_web")
    WebElement webAddress;

    // TAX INFO
    @FindBy(id = "client_vat_id")
    WebElement vatId;

    @FindBy(id = "client_tax_code")
    WebElement taxCode;

    // ACTION METHODS

    public void enterClientName(String name) {
        clientName.sendKeys(name);
    }

    public void enterClientSurname(String surname) {
        clientSurname.sendKeys(surname);
    }

    public void setActive(boolean status) {
        if (activeCheckbox.isSelected() != status) {
            activeCheckbox.click();
        }
    }

    public void enterAddress(String addr1, String addr2, String cityName, String stateName, String zip) {
        address1.sendKeys(addr1);
        address2.sendKeys(addr2);
        city.sendKeys(cityName);
        state.sendKeys(stateName);
        zipCode.sendKeys(zip);
    }

    public void enterContactDetails(String phoneNo, String faxNo, String mobileNo, String emailId, String website) {
        phone.sendKeys(phoneNo);
        fax.sendKeys(faxNo);
        mobile.sendKeys(mobileNo);
        email.sendKeys(emailId);
        webAddress.sendKeys(website);
    }

    public void enterTaxDetails(String vat, String tax) {
        vatId.sendKeys(vat);
        taxCode.sendKeys(tax);
    }

    public void clickSave() {
        saveButton.click();
    }

    public void clickCancel() {
        cancelButton.click();
    }
}
