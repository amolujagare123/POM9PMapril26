package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Menu {

   // WebDriver driver;

    public Menu(WebDriver driver) {
       // this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // DASHBOARD
    @FindBy(xpath = "//a[contains(@href,'dashboard')]")
    WebElement dashboard;

    public void clickDashboard() {
        dashboard.click();
    }

    // CLIENTS
    @FindBy(xpath = "//span[text()='Clients']")
    WebElement clientsMenu;

    @FindBy(xpath = "//a[contains(@href,'clients/form')]")
    WebElement addClient;

    @FindBy(xpath = "//a[contains(@href,'clients/index')]")
    WebElement viewClients;

    public void clickAddClient() {
        clientsMenu.click();
        addClient.click();
    }

    public void clickViewClients() {
        clientsMenu.click();
        viewClients.click();
    }

    // QUOTES
    @FindBy(xpath = "//span[text()='Quotes']")
    WebElement quotesMenu;

    @FindBy(xpath = "//a[contains(@class,'create-quote')]")
    WebElement createQuote;

    @FindBy(xpath = "//a[contains(@href,'quotes/index')]")
    WebElement viewQuotes;

    public void clickCreateQuote() {
        quotesMenu.click();
        createQuote.click();
    }

    public void clickViewQuotes() {
        quotesMenu.click();
        viewQuotes.click();
    }

    // INVOICES
    @FindBy(xpath = "//span[text()='Invoices']")
    WebElement invoicesMenu;

    @FindBy(xpath = "//a[contains(@class,'create-invoice')]")
    WebElement createInvoice;

    @FindBy(xpath = "//a[contains(@href,'invoices/index')]")
    WebElement viewInvoices;

    public void clickCreateInvoice() {
        invoicesMenu.click();
        createInvoice.click();
    }

    public void clickViewInvoices() {
        invoicesMenu.click();
        viewInvoices.click();
    }

    // LOGOUT
    @FindBy(xpath = "//a[contains(@class,'logout')]")
    WebElement logout;

    public void clickLogout() {
        logout.click();
    }
}
