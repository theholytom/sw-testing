package cz.cvut.fel.ts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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
    WebElement nameField;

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

    public void openForm() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("addNewIsic")));

        addISIC.click();
        // vypiseme celou stranku
    }

    public void setName(String name) {
        nameField.clear();
        nameField.sendKeys(name);
    }
}
