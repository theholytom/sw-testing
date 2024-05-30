package cz.cvut.fel.ts.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class AddressForm {

    WebDriver driver;

    @FindBy(css = "body > div.MuiDialog-root.reactPage-alz-88.reactPage-alz-84.reactPage-alz-85.reactPage-alz-86.undefined.MuiModal-root.react-page-12i68ig > div.MuiDialog-container.MuiDialog-scrollPaper.react-page-ekeie0 > div > div.MuiDialogContent-root.reactPage-alz-96.react-page-lsdam7 > div > fieldset:nth-child(1) > div.MuiInputBase-root.MuiInput-root.reactPage-alz-113.reactPage-alz-119.MuiInputBase-colorPrimary.MuiInputBase-fullWidth.MuiInputBase-formControl.MuiInputBase-adornedEnd.react-page-ox41xj > input")
    WebElement nameField;

    @FindBy(css = "body > div.MuiDialog-root.reactPage-alz-88.reactPage-alz-84.reactPage-alz-85.reactPage-alz-86.undefined.MuiModal-root.react-page-12i68ig > div.MuiDialog-container.MuiDialog-scrollPaper.react-page-ekeie0 > div > div.MuiDialogContent-root.reactPage-alz-96.react-page-lsdam7 > div > fieldset:nth-child(3) > div.MuiInputBase-root.MuiInput-root.reactPage-alz-113.reactPage-alz-119.MuiInputBase-colorPrimary.MuiInputBase-fullWidth.MuiInputBase-formControl.MuiInputBase-adornedEnd.react-page-ox41xj > input")
    WebElement streetField;

    @FindBy(css = "body > div.MuiDialog-root.reactPage-alz-88.reactPage-alz-84.reactPage-alz-85.reactPage-alz-86.undefined.MuiModal-root.react-page-12i68ig > div.MuiDialog-container.MuiDialog-scrollPaper.react-page-ekeie0 > div > div.MuiDialogContent-root.reactPage-alz-96.react-page-lsdam7 > div > div.reactPage-alz-97 > fieldset.MuiFormControl-root.MuiFormControl-fullWidth.reactPage-alz-98.reactPage-alz-110.reactPage-alz-111.react-page-tzsjye > div.MuiInputBase-root.MuiInput-root.reactPage-alz-113.reactPage-alz-119.MuiInputBase-colorPrimary.MuiInputBase-fullWidth.MuiInputBase-formControl.MuiInputBase-adornedEnd.react-page-ox41xj > input")
    WebElement postalCodeField;

    @FindBy(css = "body > div.MuiDialog-root.reactPage-alz-88.reactPage-alz-84.reactPage-alz-85.reactPage-alz-86.undefined.MuiModal-root.react-page-12i68ig > div.MuiDialog-container.MuiDialog-scrollPaper.react-page-ekeie0 > div > div.MuiDialogContent-root.reactPage-alz-96.react-page-lsdam7 > div > div.reactPage-alz-97 > fieldset.MuiFormControl-root.MuiFormControl-fullWidth.reactPage-alz-99.reactPage-alz-110.reactPage-alz-111.react-page-tzsjye > div.MuiInputBase-root.MuiInput-root.reactPage-alz-113.reactPage-alz-119.MuiInputBase-colorPrimary.MuiInputBase-fullWidth.MuiInputBase-formControl.MuiInputBase-adornedEnd.react-page-ox41xj > input")
    WebElement cityField;

    @FindBy(css = "body > div.MuiDialog-root.reactPage-alz-88.reactPage-alz-84.reactPage-alz-85.reactPage-alz-86.undefined.MuiModal-root.react-page-12i68ig > div.MuiDialog-container.MuiDialog-scrollPaper.react-page-ekeie0 > div > div.MuiDialogContent-root.reactPage-alz-96.react-page-lsdam7 > div > div.reactPage-alz-100 > fieldset.MuiFormControl-root.MuiFormControl-fullWidth.reactPage-alz-102.reactPage-alz-110.reactPage-alz-111.react-page-tzsjye > div.MuiInputBase-root.MuiInput-root.reactPage-alz-113.reactPage-alz-119.MuiInputBase-colorPrimary.MuiInputBase-fullWidth.MuiInputBase-formControl.MuiInputBase-adornedEnd.react-page-ox41xj > input")
    WebElement phoneNumberField;

    @FindBy(css = "body > div.MuiDialog-root.reactPage-alz-88.reactPage-alz-84.reactPage-alz-85.reactPage-alz-86.undefined.MuiModal-root.react-page-12i68ig > div.MuiDialog-container.MuiDialog-scrollPaper.react-page-ekeie0 > div > div.MuiDialogActions-root.MuiDialogActions-spacing.reactPage-alz-106.noshadow.react-page-14b29qc > button")
    WebElement submitButton;

    @FindBy(css = "#content0 > div > div > div.reactPage-alz-37.reactPage-alz-38.reactPage-alz-39.reactPage-alz-40 > div > div.reactPage-alz-67 > div > button.reactPage-alz-69 > div > div.reactPage-alz-71.reactPage-alz-72 > span:nth-child(1)")
    WebElement outputName;

    @FindBy(css = "#content0 > div > div > div.reactPage-alz-37.reactPage-alz-38.reactPage-alz-39.reactPage-alz-40 > div > div.reactPage-alz-67 > div > button.reactPage-alz-69 > div > div.reactPage-alz-71.reactPage-alz-72 > span:nth-child(2)")
    WebElement outputStreet;

    @FindBy(css = "#content0 > div > div > div.reactPage-alz-37.reactPage-alz-38.reactPage-alz-39.reactPage-alz-40 > div > div.reactPage-alz-67 > div > button.reactPage-alz-69 > div > div.reactPage-alz-71.reactPage-alz-72 > span:nth-child(3)")
    WebElement outputPostalCodeAndCity;

    @FindBy(css = "#content0 > div > div > div.reactPage-alz-37.reactPage-alz-38.reactPage-alz-39.reactPage-alz-40 > div > div.reactPage-alz-67 > div > button.reactPage-alz-69 > div > div.reactPage-alz-71.reactPage-alz-72 > span:nth-child(4)")
    WebElement outputPhone;

    public AddressForm(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void setName(String name) {
        nameField.sendKeys(name);
    }

    public void setStreet(String street) {
        streetField.sendKeys(street);
    }

    public void setPostalCode(String postalCode) {
        postalCodeField.sendKeys(postalCode);
    }

    public void setCity(String city) {
        cityField.sendKeys(city);
    }

    public void setPhone(String phone) {
        phoneNumberField.sendKeys(phone);
    }

    public void submit() {
        submitButton.click();
    }

    public void fillForm(String name, String street, String postalCode, String city, String phone) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        setName(name);
        setStreet(street);
        setPostalCode(postalCode);
        setCity(city);
        setPhone(phone);
        submit();
    }

    public String getName() {
        return outputName.getText();
    }

    public String getStreet() {
        return outputStreet.getText();
    }

    public String getPhone() {
        return outputPhone.getText();
    }

    public String getPostalCode() {
        return outputPostalCodeAndCity.getText().split(" ")[0];
    }

    public String getCity() {
        return outputPostalCodeAndCity.getText().split(" ")[1];
    }

}
