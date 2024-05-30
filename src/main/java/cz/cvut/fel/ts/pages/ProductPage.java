package cz.cvut.fel.ts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {

    WebDriver driver;

    @FindBy(className = "shoppingListsAdd")
    WebElement likeButton;

    @FindBy(css = "#page > div.header-wrapper > div > div > div.header-alz-1 > div > header > div.header-alz-11 > div > a > svg > path")
    WebElement favoriteList;

    @FindBy(css = "#h1c > h1")
    WebElement productName;

    @FindBy(className = "price-box__price")
    WebElement productPrice;

    @FindBy(css = "#detailText > div.price-detail > div.price-detail__row > div.price-detail__right-col > div > div.js-quantity-block.quantity-block > div.js-quantity-block__plus.quantity-block__plus")
    WebElement plusButton;

    @FindBy(css = ".countPlus")
    WebElement specialPlusButton;

    @FindBy(css = "#detailText > div.price-detail > div.price-detail__row > div.price-detail__right-col > div > div.js-quantity-block.quantity-block > div.quantity-block__input-wrapper > input")
    WebElement quantity;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addToFavorite() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(By.className("shoppingListsAdd")));
        likeButton.click();
    }

    public FavoritePage viewFavorite() {
        favoriteList.click();
        return new FavoritePage(driver);
    }

    public void goOnProductPage(String url) {
        driver.get(url);
    }

    public void addToCart() {
        WebElement addBtn = driver.findElement(By.xpath("//*[@class=\"btnx new green buy js-buy-button\"]"));
        addBtn.click();
    }

    public String getProductName() {
        return productName.getText();
    }

    public String getProductPrice() {
        return productPrice.getText().split(",")[0];
    }

    public void increaseQuantity(int increase) {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.elementToBeClickable(By.cssSelector("#detailText > div.price-detail > div.price-detail__row > div.price-detail__right-col > div > div.js-quantity-block.quantity-block > div.js-quantity-block__plus.quantity-block__plus")));
        for (int i = increase; i > 0 ; i--) {
            plusButton.click();
        }
    }

    public void specialIncreaseQuantity(int increase) {
        for (int i = increase; i > 0 ; i--) {
            specialPlusButton.click();
        }
    }

    public Integer getQuantity() {
        quantity.click();
        return Integer.parseInt(quantity.getAttribute("value"));
    }
    // .split(" ")[0]

    public double getQuantityDiscount() {
        // Define a wait time
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until the text of the element changes from "Ušetříte 0 Kč"
        wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(By.className("discount"), "Ušetříte 0 Kč")));

        // Find the element again after the wait
        WebElement discount = driver.findElement(By.className("discount"));

        // Get the text of the element
        String discountText = discount.getText();
        System.out.println(discountText);

        // Extract the number part and return it as a double
        return Double.parseDouble(discountText.split(" ")[1].replace(',', '.'));
    }

    public void goToCart() {
        WebElement cart = driver.findElement(By.xpath("//*[@id=\"page\"]/div[4]/div/div/div[1]/div/header/div[6]"));
        cart.click();
    }

    public ShoppingCartPage continueToCart() {
        return new ShoppingCartPage(driver);
    }
}
