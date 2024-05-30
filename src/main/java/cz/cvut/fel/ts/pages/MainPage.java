package cz.cvut.fel.ts.pages;

import cz.cvut.fel.ts.Language;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    WebDriver driver;

    @FindBy(css = "#page > div.header-wrapper > div > div > div.header-alz-1 > div > header > div.header-alz-10 > div > button > div.header-alz-21.header-alz-34 > span.header-alz-25")
    WebElement clickLoginButton;

    @FindBy(css = "body > div.MuiPopover-root.MuiModal-root.header-llkvzq > div.MuiPaper-root.MuiPaper-elevation.MuiPaper-rounded.MuiPaper-elevation8.MuiPopover-paper.header-1dmzujt > div > div > div.header-alz-136 > div > div.header-alz-142 > div > a")
    WebElement myProfile;

    @FindBy(css = "#page > div.header-wrapper > div > div > div.header-alz-1 > div > header > div.header-alz-6 > div > div > div > input")
    WebElement searchField;

    @FindBy(css = "#page > div.header-wrapper > div > div > div.header-alz-1 > div > header > div.header-alz-6 > div > div.header-alz-136.header-alz-137 > div.header-alz-140 > div > a")
    WebElement searchButton;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void acceptCookies() {
        WebElement acceptButton = driver.findElement(By.ByXPath.xpath("//*[@id=\"rootHtml\"]/body/div[8]/div/div/div[2]/a[1]"));
        acceptButton.click();
    }

    public void openDropdown() {
        WebElement dropdown = driver.findElement(By.ByCssSelector.cssSelector("#page > div.header-wrapper > div > div > div.header-alz-1 > div > header > div.header-alz-10 > div > button"));
        dropdown.click();
    }

    public ProfilePage clickMyProfile() {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.elementToBeClickable(By.cssSelector("body > div.MuiPopover-root.MuiModal-root.header-llkvzq > div.MuiPaper-root.MuiPaper-elevation.MuiPaper-rounded.MuiPaper-elevation8.MuiPopover-paper.header-1dmzujt > div > div > div.header-alz-136 > div > div.header-alz-142 > div > a")));
        myProfile.click();
        return new ProfilePage(driver);
    }

    public LoginPage clickLogin() {
//        WebElement loginButton = driver.findElement(By.ByCssSelector.cssSelector("#page > div.header-wrapper > div > div > div.header-alz-1 > div > header > div.header-alz-10 > div > button > div.header-alz-21.header-alz-34 > span.header-alz-25"));
//        loginButton.click();
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.elementToBeClickable(By.cssSelector("#page > div.header-wrapper > div > div > div.header-alz-1 > div > header > div.header-alz-10 > div > button > div.header-alz-21.header-alz-34 > span.header-alz-25")));
        clickLoginButton.click();
        return new LoginPage(driver);
    }

    public RegisterPage clickRegister() {
        WebElement registerButton = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(By.cssSelector("body > div.MuiPopover-root.MuiModal-root.header-llkvzq > div.MuiPaper-root.MuiPaper-elevation.MuiPaper-rounded.MuiPaper-elevation8.MuiPopover-paper.header-1dmzujt > div > div > div.header-alz-132 > div.header-alz-137 > div > a:nth-child(5)")));
        registerButton.click();
        return new RegisterPage(driver);
    }

    public Search search(String query) {
        searchField.sendKeys(query);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        searchField.sendKeys("\n");
        return new Search(driver);
    }

    //change language
    public void changeLanguage(Language lang) {
        WebElement langButton = driver.findElement(By.ByCssSelector.cssSelector("#page > div.header-wrapper > div > div > div.header-alz-1 > div > header > div.header-alz-11 > div.header-alz-14 > span > span > img"));
        langButton.click();
        String langPath = "";
        switch (lang) {
            case CZ -> langPath = " nejak to najit";
            case EN -> langPath = " nejak to najit ";
        }
        WebElement langChoice = new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.elementToBeClickable(By.xpath(langPath)));
        langChoice.click();

        WebElement submitButton = driver.findElement(By.ByName.name("nevim jak to najit"));
        submitButton.click();

        // ASSERTIONS

    }
}
