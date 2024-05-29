package cz.cvut.fel.ts.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProfilePage {

    WebDriver driver;

    @FindBy( className = "loginEmailValue")
    WebElement email;

    @FindBy(className = "phoneValue")
    WebElement phoneNumber;

    @FindBy(className = "boMenu-alz-33")
    List<WebElement> elements;

    @FindBy(css = "#placeholderSectionContainer > div > div")
    WebElement addISIC;

    @FindBy(css = "#alzaDialog > div.alzaDialogBody > input.textbox.inpName")
    WebElement nameField;

    @FindBy(css = "#content0 > div > div > div.reactPage-alz-37.reactPage-alz-38.reactPage-alz-39.reactPage-alz-40 > div > div:nth-child(3) > button")
    WebElement addButton;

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
        addISIC.click();
    }

    public void setName(String name) {
        nameField.clear();
        nameField.sendKeys(name);
    }
}
