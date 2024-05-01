package cz.cvut.fel.ts;

import cz.cvut.fel.ts.pages.MainPage;
import cz.cvut.fel.ts.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("git test");
        WebDriver driver = new SafariDriver();

        MainPage homePage = new MainPage(driver);
        homePage.openDropdown();

        LoginPage loginPage = homePage.goToLogin();
        loginPage.fillUsername("yerzifoltu@gufum.com");
        loginPage.fillPassword("testtest");
        loginPage.submit();


        // funkcionalita 1

    }
}