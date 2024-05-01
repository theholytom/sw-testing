package cz.cvut.fel.ts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    WebDriver driver;
    String webPage = "https://identity.alza.cz/Account/Login?ReturnUrl=%2Fconnect%2Fauthorize%2Fcallback%3Facr_values%3Dcountry%253ACZ%2520regLink%253AProduction_registration%2520source%253AWeb%26client_id%3Dalza%26culture%3Dcs-CZ%26nonce%3Drandom_nonce%26redirect_uri%3Dhttps%253A%252F%252Fwww.alza.cz%252Fexternal%252Fcallback%253Fnav%253DLw%253D%253D%26response_mode%3Dform_post%26response_type%3Dcode%2520id_token%26scope%3Demail%2520openid%2520profile%2520alza%2520offline_access%26state%3D8675007b-2b90-ee11-843c-0c42a19546e5";

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        driver.get(webPage);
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
}
