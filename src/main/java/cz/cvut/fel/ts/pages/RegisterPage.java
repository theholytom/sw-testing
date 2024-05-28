package cz.cvut.fel.ts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RegisterPage {

    WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterEmail(String email) {
        WebElement emailField = driver.findElement(By.id("edth1EmailLogin"));
        emailField.sendKeys(email);
        emailField.sendKeys(Keys.HOME); // Moves the cursor to the beginning of the text field
        emailField.sendKeys(Keys.DELETE); // Deletes the first character

    }

    public void enterPassword(String password) {
        WebElement passwordField = driver.findElement(By.id("edth1Password"));
        passwordField.sendKeys(password);
    }

    public void confirmPassword(String password) {
        WebElement passwordField = driver.findElement(By.id("edth1PasswordConfirm"));
        passwordField.sendKeys(password);
    }

//    public void selectCountryCode(String countryCode) {
//        Select countryCodeField = new Select (driver.findElement(By.id("ddlPhoneCountryPrefix-button")));
//        countryCodeField.selectByVisibleText(countryCode);
//    }

    public void enterPhoneNumber(String phoneNumber) {
        WebElement phoneNumberField = driver.findElement(By.id("ctl00_ctl00_cpcm_cpc_ud2_phoneCountryBasicPhoneValidator_inpTelNumber"));
        phoneNumberField.sendKeys(phoneNumber);
    }

    public void enterISICname(String name) {
        WebElement nameField = driver.findElement(By.id("lblIsicName"));
        nameField.sendKeys(name);
    }

    public void enterISICnumber(String number) {
        WebElement numberField = driver.findElement(By.id("edtIsic"));
        numberField.sendKeys(number);
    }

    public void verifyISIC() {
        WebElement verifyButton = driver.findElement(By.ByXPath.xpath("//*[@id=\"panelStudent\"]/div/div[1]/div[2]/a[1]"));
        verifyButton.click();
    }

    public LoginPage submit() {
        WebElement submitButton = driver.findElement(By.ByXPath.xpath("//*[@id=\"orderpage\"]/div/div[2]/a"));
        submitButton.click();
        return new LoginPage(driver);
    }

    public void fillForm(String email, String password, String countryCode, String phoneNumber) {
        enterEmail(email);
        enterPassword(password);
        confirmPassword(password);
//        selectCountryCode(countryCode);
        enterPhoneNumber(phoneNumber);
    }

    public void setISIC(String name, String number) {
        enterISICname(name);
        enterISICnumber(number);
        verifyISIC();
    }


}
