package cz.cvut.fel.ts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductPage {
    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }
    public void goOnProductPage(String url) {
        driver.get(url);
    }
    public void addToCart() {
        WebElement addBtn = driver.findElement(By.xpath("//*[@class=\"btnx new green buy js-buy-button\"]"));
        addBtn.click();
    }
}
