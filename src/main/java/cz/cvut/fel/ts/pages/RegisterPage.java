package cz.cvut.fel.ts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage {

    WebDriver driver;

    public void enterEmail(String email) {
        WebElement emailField = driver.findElement(By.id("edth1EmailLogin"));
        emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
        WebElement passwordField = driver.findElement(By.id("edth1Password"));
        passwordField.sendKeys(password);
    }

    public void confirmPassword(String password) {
        WebElement passwordField = driver.findElement(By.id("edth1PasswordConfirm"));
        passwordField.sendKeys(password);
    }

    public void selectCountryCode(String countryCode) {
        Select countryCodeField = new Select (driver.findElement(By.id("ddlPhoneCountryPrefix-button")));
        countryCodeField.selectByVisibleText(countryCode);
    }

    public void enterPhoneNumber(String phoneNumber) {
        WebElement phoneNumberField = driver.findElement(By.id("ctl00_ctl00_cpcm_cpc_ud2_phoneCountryBasicPhoneValidator_inpTelNumber"));
        phoneNumberField.sendKeys(phoneNumber);
    }


}
