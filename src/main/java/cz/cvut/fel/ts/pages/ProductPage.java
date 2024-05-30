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

    @FindBy(css = ".js-quantity-block__plus.quantity-block__plus")
    WebElement plusButton;

    @FindBy(css = "#detailText > div.price-detail > div.price-detail__row > div.price-detail__right-col > div > div.js-quantity-block.quantity-block > div.quantity-block__input-wrapper > input")
    WebElement quantity;

    @FindBy(id = "varBToBasketButton")
    WebElement continueToCartButton;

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
        for (int i = increase; i > 0 ; i--) {
            plusButton.click();
        }
    }

    public Integer getQuantity() {
        quantity.click();
        return Integer.parseInt(quantity.getAttribute("value"));
    }

    public ShoppingCartPage continueToCart() {
        continueToCartButton.click();
        return new ShoppingCartPage(driver);
    }
}
