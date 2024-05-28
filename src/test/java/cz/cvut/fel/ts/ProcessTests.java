package cz.cvut.fel.ts;

import cz.cvut.fel.ts.pages.LoginPage;
import cz.cvut.fel.ts.pages.MainPage;
import cz.cvut.fel.ts.pages.RegisterPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Objects;

public class ProcessTests {

    WebDriver driver;

    MainPage mainPage;
    RegisterPage registerPage;
    LoginPage loginPage;


    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
    }

//    @AfterEach
//    public void finish () {
//        driver.quit();
//    }

    //register
//    @ParameterizedTest
//    @CsvSource({"testEmail@example.com, password1, +420, 123456789"})
//    public void register(String email, String password, String countryCode, String phoneNumber) {
//
//        driver.get("https://www.alza.cz/");
//
//        mainPage = new MainPage(driver);
//        mainPage.acceptCookies();
//        mainPage.openDropdown();
//        registerPage = mainPage.clickRegister();
//
//        registerPage.fillForm(email, password, countryCode, phoneNumber);
//        // submission restricted in file registerPage
//
//
//        // ASSERTIONS
//
//    }

    //login
    @ParameterizedTest
    @CsvSource({"username, password1"})
    public void login(String username, String password) {

        driver.get("https://www.alza.cz/");

        mainPage = new MainPage(driver);
        mainPage.acceptCookies();
        loginPage = mainPage.clickLogin();

        loginPage.login(username, password);

        // ASSERTION
    }

    // log out

    // set ISIC

    // change language
}
