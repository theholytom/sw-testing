package cz.cvut.fel.ts;

import cz.cvut.fel.ts.pages.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

public class ProcessTests {

    WebDriver driver;

    MainPage mainPage;
    RegisterPage registerPage;
    LoginPage loginPage;
    ProfilePage profilePage;
    AddressForm addressForm;
    Search search;
    ProductPage productPage;
    FavoritePage favoritePage;
    ShoppingCartPage shoppingCartPage;


    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
    }

    @AfterEach
    public void finish () {
        driver.quit();
    }

    //register
    @ParameterizedTest
    @CsvSource({"test.e--mail@example.com, password1, +420, 123 456 789"})
    public void register(String email, String password, String countryCode, String phoneNumber) {

        driver.get("https://www.alza.cz/");

        mainPage = new MainPage(driver);
        mainPage.acceptCookies();
        mainPage.openDropdown();
        registerPage = mainPage.clickRegister();

        registerPage.fillForm(email, password, countryCode, phoneNumber);
        loginPage = registerPage.submit();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        loginPage.login(email, password);
        mainPage.openDropdown();
        profilePage = mainPage.clickMyProfile();

        String mail = profilePage.getMail();
        String number = profilePage.getPhoneNumber();

        // ASSERTIONS
        Assertions.assertEquals(email, mail);
        Assertions.assertEquals(countryCode + " " + phoneNumber, number);

    }

    //login
    @ParameterizedTest
    @CsvSource({"test.e--mail@example.com, password1"})
    public void login(String username, String password) {

        driver.get("https://www.alza.cz/");

        mainPage = new MainPage(driver);
        mainPage.acceptCookies();
        loginPage = mainPage.clickLogin();

        loginPage.login(username, password);

        mainPage.openDropdown();
        profilePage = mainPage.clickMyProfile();

        String mail = profilePage.getMail();
        String number = profilePage.getPhoneNumber();

        // ASSERTIONS
        Assertions.assertEquals(username, mail);
        Assertions.assertEquals("+420 123 456 789", number);
    }

    // log out

    // set ISIC
    @ParameterizedTest
    @CsvSource({"test.e--mail@example.com, password1, Tomáš Holý, S420301310909N"})
    public void setISIC(String username, String password, String name, String number) {
        driver.get("https://www.alza.cz/");

        mainPage = new MainPage(driver);
        mainPage.acceptCookies();
        loginPage = mainPage.clickLogin();

        loginPage.login(username, password);

        mainPage.openDropdown();
        profilePage = mainPage.clickMyProfile();
        profilePage.clickIsic();
        profilePage.openForm();
        profilePage.addISIC(name, number);

        // ASSERTIONS
        Assertions.assertEquals(number, profilePage.getISICNumber());

        // DELETE
        profilePage.deleteISIC();
    }

    // change language
//    @ParameterizedTest
//    @EnumSource(value = Language.class, names = "EN")
//    public void changeLanguage(Language language) {
//        driver.get("https://www.alza.cz/");
//
//        mainPage = new MainPage(driver);
//        mainPage.acceptCookies();
//        mainPage.changeLanguage(language);
//
//        // ASSERTIONS
//    }

    // add address
    @ParameterizedTest
    @CsvSource({"test.e--mail@example.com, password1, tomik bobik, Pod Dubem, 12345, Praha, 739 038 398"})
    public void addAddress(String username, String password, String name, String street, String postalCode, String city, String phone) {
        driver.get("https://www.alza.cz/");

        mainPage = new MainPage(driver);
        mainPage.acceptCookies();
        loginPage = mainPage.clickLogin();

        loginPage.login(username, password);

        mainPage.openDropdown();
        profilePage = mainPage.clickMyProfile();
        profilePage.clickAddress();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        addressForm = profilePage.addAddress();

        addressForm.fillForm(name, street, postalCode, city, phone);

        // ASSERTIONS

        Assertions.assertEquals(name, addressForm.getName());
        Assertions.assertEquals(street, addressForm.getStreet());
        Assertions.assertEquals(postalCode, addressForm.getPostalCode());
        Assertions.assertEquals(city, addressForm.getCity());
        Assertions.assertEquals("+420 " + phone, addressForm.getPhone());

        profilePage.deleteAddress();
    }

    @ParameterizedTest
    @CsvSource({"test.e--mail@example.com, password1, SAVO Original 4 kg"})
    public void addToFavorite(String username, String password, String query) {
        driver.get("https://www.alza.cz/");

        mainPage = new MainPage(driver);
        mainPage.acceptCookies();
        loginPage = mainPage.clickLogin();

        loginPage.login(username, password);

        search = mainPage.search(query);

        productPage = search.clickResult(0);

        productPage.addToFavorite();
        String expectedName = productPage.getProductName();
        String expectedPrice = productPage.getProductPrice();

        favoritePage = productPage.viewFavorite();

        // ASSERTIONS

        Assertions.assertEquals(expectedName, favoritePage.getItemName(2));
        Assertions.assertEquals(expectedPrice, favoritePage.getItemPrice(0));

        favoritePage.removeFromFavorite();
    }

    @ParameterizedTest
    @CsvSource({"test.e--mail@example.com, password1, SAVO Original 4 kg, 1"})
    public void increaseQuantity(String username, String password, String query, int increase) {
        driver.get("https://www.alza.cz/");

        mainPage = new MainPage(driver);
        mainPage.acceptCookies();
        loginPage = mainPage.clickLogin();

        loginPage.login(username, password);

        search = mainPage.search(query);

        productPage = search.clickResult(0);
        productPage.increaseQuantity((increase));

        // ASSERTIONS
        Assertions.assertEquals(productPage.getQuantity(), increase + 1);

    }

    @ParameterizedTest
    @CsvSource({"test.e--mail@example.com, password1, SAVO Original 4 kg, 2"})
    public void addToCart(String username, String password, String query, int quantity) {
        driver.get("https://www.alza.cz/");

        mainPage = new MainPage(driver);
        mainPage.acceptCookies();

        search = mainPage.search(query);

        productPage = search.clickResult(0);
        int expectedPrice = Integer.parseInt(productPage.getProductPrice());

        if (quantity > 1) {
            productPage.increaseQuantity(quantity - 1);
            expectedPrice += expectedPrice * (quantity - 1);
        }

        // pridame do kosiku
        productPage.addToCart();

        // pokracujeme do kosiku
        shoppingCartPage = productPage.continueToCart();

        double actualPrice = shoppingCartPage.getTotalPrice();

        // ASSERTIONS
        Assertions.assertEquals(expectedPrice, actualPrice);
    }

    @ParameterizedTest
    @CsvSource({"AlzaPower Core Charge USB-A to USB-C 2.0 2m bílý"})
    public void twoProductsQuantityDiscount(String query) {
        driver.get("https://www.alza.cz/");

        mainPage = new MainPage(driver);
        mainPage.acceptCookies();

        search = mainPage.search(query);

        productPage = search.clickResult(0);

        int formerPrice = Integer.parseInt(productPage.getProductPrice());

        // increase quantity to 2
        productPage.specialIncreaseQuantity(1);

        // get discount
        double discount = productPage.getQuantityDiscount();

        productPage.addToCart();
        productPage.goToCart();

        ShoppingCartPage shoppingCartPage = new ShoppingCartPage(driver);
        double totalPrice = shoppingCartPage.getTotalPrice();

        int discountPrice = (int) (2 * formerPrice - Math.round(discount));

        // ASSERTIONS
        Assertions.assertEquals(discountPrice, totalPrice);

    }

    @ParameterizedTest
    @CsvSource({"UDUHDD"})
    public void wrongCoupon(String coupon) {
        driver.get("https://www.alza.cz/");

        mainPage = new MainPage(driver);
        mainPage.acceptCookies();

        search = mainPage.search("SAVO Original 4 kg");

        productPage = search.clickResult(0);

        productPage.addToCart();
        productPage.goToCart();

        ShoppingCartPage shoppingCartPage = new ShoppingCartPage(driver);
        shoppingCartPage.fillCoupon(coupon);

        String expectedError = "Poukaz nešlo použít\n" +
                "Zadaný slevový / dárkový poukaz není platný.";

        // ASSERTIONS
        Assertions.assertEquals(expectedError, shoppingCartPage.getCouponError());
    }

    @ParameterizedTest
    @CsvSource({"ipad M4"})
    public void searchQueryCorresponds(String query) {
        driver.get("https://www.alza.cz/");

        mainPage = new MainPage(driver);
        mainPage.acceptCookies();

        search = mainPage.search(query);

        String expectedQuery = "Vyhledáno: " + query;
        String actualQuery = search.getSearchQuery();

        // ASSERTIONS
        Assertions.assertEquals(expectedQuery, actualQuery);
    }

    @ParameterizedTest
    @CsvSource({"ipad m4"})
    public void productCorresponds(String query) {
        driver.get("https://www.alza.cz/");

        mainPage = new MainPage(driver);
        mainPage.acceptCookies();

        search = mainPage.search(query);

        String expectedQuery = search.GetResultText(0);
        productPage = search.clickResult(0);

        String actualQuery = productPage.getProductName();

        // ASSERTIONS
        Assertions.assertEquals(expectedQuery, actualQuery);
    }

    @Test
    public void emptySearchDoesntGoThrough() {
        driver.get("https://www.alza.cz/");

        mainPage = new MainPage(driver);
        mainPage.acceptCookies();

        // zjistime momentalni url a zjistime, jestli se nezmeni
        String expectedQuery = driver.getCurrentUrl();

        search = mainPage.search("");

        String actualQuery = driver.getCurrentUrl();

        // ASSERTIONS
        Assertions.assertEquals(expectedQuery, actualQuery);
    }


}
