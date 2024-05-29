package cz.cvut.fel.ts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    WebDriver driver;
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillUsername(String username) {
        WebElement usernameField = driver.findElement(By.xpath("//*[@id=\"userName\"]"));
        usernameField.sendKeys(username);
    }

    public void fillPassword(String password) {
        WebElement passwordField = driver.findElement(By.xpath("//*[@id=\"password\"]"));
        passwordField.sendKeys(password);
    }

    public void submit() {
        WebElement submitButton = driver.findElement(By.xpath("//*[@id=\"btnLogin\"]"));
        submitButton.click();
    }

    public void login(String username, String password) {
        fillUsername(username);
        fillPassword(password);
        submit();
    }
}
