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

        // we get to alza site
        driver.get("https://www.alza.cz/");

        // init main page
        mainPage = new MainPage(driver);
        mainPage.acceptCookies();
    }

    @AfterEach
    public void finish () {
        //driver.quit();
    }

    //register
    @ParameterizedTest
    @CsvSource({"test.e--mail@exapple.com, password2, +420, 924 456 789"})
    public void register(String email, String password, String countryCode, String phoneNumber) {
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

    /**
     * Edge case test n. 1 for ISIC input
     */
    @ParameterizedTest
    @CsvSource({"test.e--mail@example.com, password1, Tomáš Holý, S420301310909N"})
    public void setISIC_goodUsername_goodNumber(String username, String password, String name, String number) {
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

    /**
     * Edge case test n. 2 for ISIC input - error
     */
    @ParameterizedTest
    @CsvSource({"test.e--mail@example.com, password1, Tomášek Holý, S420301310909N"})
    public void setISIC_wrongUsername_goodNumber(String username, String password, String name, String number) {
        loginPage = mainPage.clickLogin();

        loginPage.login(username, password);

        mainPage.openDropdown();
        profilePage = mainPage.clickMyProfile();
        profilePage.clickIsic();
        profilePage.openForm();
        profilePage.addISIC(name, number);

        // ASSERTIONS
        Assertions.assertThrows(Exception.class, () -> profilePage.getISICNumber());
    }

    /**
     * Edge case test n. 3 for ISIC input - error
     */
    @ParameterizedTest
    @CsvSource({"test.e--mail@example.com, password1, Tomáš Holý, S420351310909N"})
    public void setISIC_goodUsername_wrongNumber(String username, String password, String name, String number) {
        loginPage = mainPage.clickLogin();

        loginPage.login(username, password);

        mainPage.openDropdown();
        profilePage = mainPage.clickMyProfile();
        profilePage.clickIsic();
        profilePage.openForm();
        profilePage.addISIC(name, number);

        // ASSERTIONS
        Assertions.assertThrows(Exception.class, () -> profilePage.getISICNumber());
    }

    /**
     * Edge case test n. 4 for ISIC input - error
     */
    @ParameterizedTest
    @CsvSource({"test.e--mail@example.com, password1, Tomášek Holý, S420501310909N"})
    public void setISIC_wrongUsername_wrongNumber(String username, String password, String name, String number) {
        loginPage = mainPage.clickLogin();

        loginPage.login(username, password);

        mainPage.openDropdown();
        profilePage = mainPage.clickMyProfile();
        profilePage.clickIsic();
        profilePage.openForm();
        profilePage.addISIC(name, number);


        // ASSERTIONS
        Assertions.assertThrows(Exception.class, () -> profilePage.getISICNumber());
    }

    // add address
    @ParameterizedTest
    @CsvSource({"test.e--mail@example.com, password1, tomik bobik, Pod Dubem, 12345, Praha, 739 038 398"})
    public void addAddress(String username, String password, String name, String street, String postalCode, String city, String phone) {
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

    /*
    * test that checks if special product is discounted after buying 2
    * */
    @ParameterizedTest
    @CsvSource({"AlzaPower Core Charge USB-A to USB-C 2.0 2m bílý"})
    public void twoProductsQuantityDiscount(String query) {
        // searching the query
        search = mainPage.search(query);

        // getting to the product page
        productPage = search.clickResult(0);

        // price of the product
        int formerPrice = Integer.parseInt(productPage.getProductPrice());

        // increase quantity to 2
        productPage.specialIncreaseQuantity(1);

        // get discount
        double discount = productPage.getQuantityDiscount();

        // getting into the cart
        productPage.addToCart();
        productPage.goToCart();

        shoppingCartPage = new ShoppingCartPage(driver);

        // getting total price
        double totalPrice = shoppingCartPage.getTotalPrice();

        // computing discounted price
        int discountPrice = (int) (2 * formerPrice - Math.round(discount));

        // ASSERTIONS
        Assertions.assertEquals(discountPrice, totalPrice);

    }

    @ParameterizedTest
    @CsvSource({"UDUHDD"})
    public void wrongCoupon(String coupon) {
        // we search for our term - it doesn't matter, we just want something in the cart
        search = mainPage.search("SAVO Original 4 kg");

        // we get to the product page
        productPage = search.clickResult(0);

        // we put the product into the cart
        productPage.addToCart();
        productPage.goToCart();

        // init of shopping cart
        ShoppingCartPage shoppingCartPage = new ShoppingCartPage(driver);
        shoppingCartPage.fillCoupon(coupon);

        // this is a error we expect
        String expectedError = "Poukaz nešlo použít\n" +
                "Zadaný slevový / dárkový poukaz není platný.";

        // ASSERTIONS
        Assertions.assertEquals(expectedError, shoppingCartPage.getCouponError());
    }

    @ParameterizedTest
    @CsvSource({"ipad M4"})
    public void searchQueryCorresponds(String query) {
        // searching the query
        search = mainPage.search(query);

        // expected query
        String expectedQuery = "Vyhledáno: " + query;

        // actual query
        String actualQuery = search.getSearchQuery();

        // ASSERTIONS
        Assertions.assertEquals(expectedQuery, actualQuery);
    }

    @ParameterizedTest
    @CsvSource({"ipad m4"})
    public void productCorresponds(String query) {
        // searching the query
        search = mainPage.search(query);

        // expected name of the product
        String expectedQuery = search.GetResultText(0);

        // clicking at the product page
        productPage = search.clickResult(0);

        // name of the product at the product page
        String actualQuery = productPage.getProductName();

        // ASSERTIONS
        Assertions.assertEquals(expectedQuery, actualQuery);
    }

    @Test
    public void emptySearchDoesntGoThrough() {
        // we acknowledge site url before trying to search
        String expectedQuery = driver.getCurrentUrl();

        // searching empty query
        search = mainPage.search("");

        // "new" url
        String actualQuery = driver.getCurrentUrl();

        // ASSERTIONS
        Assertions.assertEquals(expectedQuery, actualQuery);
    }


}
