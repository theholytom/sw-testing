package cz.cvut.fel.ts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MainPage {

    WebDriver driver;
    String url = "https://www.alza.cz/";

    public MainPage(WebDriver driver) {
        this.driver = driver;
        driver.get(url);
    }

    public void openDropdown() {
        WebElement dropdown = driver.findElement(By.ByXPath.xpath("//*[@id=\"page\"]/div[1]/div/div/div[1]/div/header/div[1]/div/button/svg"));
        dropdown.click();
    }

    public LoginPage goToLogin() {
        WebElement loginButton = driver.findElement(By.ByXPath.xpath("//*[@id=\"rootHtml\"]/body/div[11]/div[3]/div/div/nav/div/a[1]"));

        // klikneme na tlacitko, které nás přesměruje na stránku pro přihlášení
        loginButton.click();

        return new LoginPage(driver);
    }
}
