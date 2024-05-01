package cz.cvut.fel.ts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ShoppingCartPage {
    WebDriver driver;
    String url = "https://www.alza.cz/Order1.htm";
    public ShoppingCartPage(WebDriver driver) {
        this.driver = driver;
        driver.get(url);
    }

    public void placeOrder() {
        WebElement placeOrderBtn = driver.findElement(By.xpath("//*[@class=\"btnx normal green arrowedRight order2 js-button-order-continue\"]"));
    }

    public double getTotalPrice() {
        WebElement totalPrice = driver.findElement(By.xpath("//*[@class=\"last price\"]"));
        return Double.parseDouble(totalPrice.getText().replace("Kč", "").replace(" ", ""));
    }
}
