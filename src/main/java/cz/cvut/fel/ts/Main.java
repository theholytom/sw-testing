package cz.cvut.fel.ts;

import cz.cvut.fel.ts.pages.LoginPage;
import cz.cvut.fel.ts.pages.ProductPage;
import cz.cvut.fel.ts.pages.ShoppingCartPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("git test");
        WebDriver driver = new SafariDriver();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillUsername("yerzifoltu@gufum.com");
        loginPage.fillPassword("testtest");
        loginPage.submit();

        ProductPage productPage = new ProductPage(driver);
        productPage.goOnProductPage("https://www.alza.cz/ipad-10-9-2022?dq=7469157");

        Thread.sleep(1000);
        System.out.println("time ended");

        productPage.addToCart();

        ShoppingCartPage shoppingCartPage = new ShoppingCartPage(driver);
        //shoppingCartPage.placeOrder();
        System.out.println(shoppingCartPage.getTotalPrice());

        // funkcionalita 1

    }
}