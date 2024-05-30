package cz.cvut.fel.ts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProfilePage {

    WebDriver driver;

    @FindBy( className = "loginEmailValue")
    WebElement email;

    @FindBy(className = "phoneValue")
    WebElement phoneNumber;

    @FindBy(className = "boMenu-alz-33")
    List<WebElement> elements;

    @FindBy(xpath = "//*[@id=\"placeholderSectionContainer\"]/div/div/span")
    WebElement addISIC;

    @FindBy(css = "#alzaDialog > div.alzaDialogBody > input.textbox.inpName")
    WebElement isicNameField;

    @FindBy(css = "#alzaDialog > div.alzaDialogBody > input.textbox.inpIsicNumber")
    WebElement isicNumberField;

    @FindBy(css = "#alzaDialog > div.alzaDialogBody > div > span")
    WebElement submitISICButton;

    @FindBy(css = "#content0 > div > div > div.reactPage-alz-37.reactPage-alz-38.reactPage-alz-39.reactPage-alz-40 > div > div:nth-child(3) > button")
    WebElement addButton;

    @FindBy(className = "isicName")
    WebElement outputISICNumber;

    @FindBy(className = "delete")
    WebElement deleteISICButton;

    @FindBy(xpath = "/html/body/div[5]/div/div/div[1]/div[5]/div/div/div/div[1]/div/div[1]/div/button[2]")
    WebElement deleteAddressButton;

    @FindBy(css = "body > div.MuiDialog-root.reactPage-alz-88.reactPage-alz-84.reactPage-alz-85.reactPage-alz-86.undefined.MuiModal-root.react-page-12i68ig > div.MuiDialog-container.MuiDialog-scrollPaper.react-page-ekeie0 > div > div > div > div.MuiGrid-root.MuiGrid-item.MuiGrid-grid-xs-6.reactPage-alz-173.react-page-1s50f5r > button")
    WebElement confirmAddressDeleteButton;

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getMail() {
        return email.getText();
    }

    public String getPhoneNumber() {
        return phoneNumber.getText();
    }

    public void clickIsic() {
        elements.get(4).click();
    }

    public void clickAddress() {
        elements.get(1).click();
    }

    public AddressForm addAddress() {
        addButton.click();
        return new AddressForm(driver);
    }

    public void openForm() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("addNewIsic")));

        addISIC.click();
        // vypiseme celou stranku
    }

    public void setName(String name) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#alzaDialog > div.alzaDialogBody > input.textbox.inpName")));

        isicNameField.clear();
        isicNameField.sendKeys(name);
    }

    public void setISICNumber(String isicNumber) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#alzaDialog > div.alzaDialogBody > input.textbox.inpIsicNumber")));

        isicNumberField.sendKeys(isicNumber);
    }

    public void submitISIC() {
        submitISICButton.click();
    }

    public String getISICNumber() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("isicName")));

        return outputISICNumber.getText();
    }

    public void deleteISIC() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        Actions actions = new Actions(driver);
        actions.moveToElement(outputISICNumber).perform();
        deleteISICButton.click();
    }

    public void addISIC(String name, String number) {
        setName(name);
        setISICNumber(number);
        submitISIC();
    }

    public void deleteAddress() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
        deleteAddressButton.click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
        confirmAddressDeleteButton.click();
    }
}
