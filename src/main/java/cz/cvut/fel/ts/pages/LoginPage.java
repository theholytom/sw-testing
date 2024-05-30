package cz.cvut.fel.ts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillUsername(String username) {
        WebElement usernameField = driver.findElement(By.id("userName"));
        usernameField.sendKeys(username);
    }

    public void fillPassword(String password) {
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys(password);
    }

    public void submit() {
        WebElement submitButton = driver.findElement(By.id("btnLogin"));
        submitButton.click();
    }

    public void login(String username, String password) {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.elementToBeClickable(By.id("userName")));
        fillUsername(username);
        fillPassword(password);
        submit();
    }
}
