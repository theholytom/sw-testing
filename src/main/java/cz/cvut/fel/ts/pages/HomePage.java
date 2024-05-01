package cz.cvut.fel.ts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openDropdown() {
        WebElement dropdown = driver.findElement(By.ByXPath.xpath("//*[@id=\"page\"]/div[1]/div/div/div[1]/div/header/div[1]/div/button"));
        dropdown.click();
    }

    public LoginPage clickLogin() {
        WebElement loginButton = driver.findElement(By.ByXPath.xpath("//*[@id=\"rootHtml\"]/body/div[11]/div[3]/div/div/nav/div/a[1]"));
        loginButton.click();
        return new LoginPage(driver);
    }

    public RegisterPage clickRegister() {
        WebElement registerButton = driver.findElement(By.ByXPath.xpath("//*[@id=\"rootHtml\"]/body/div[11]/div[3]/div/div/div[1]/div[1]/div/a[2]"));
        registerButton.click();
        return new RegisterPage(driver);
    }
}
