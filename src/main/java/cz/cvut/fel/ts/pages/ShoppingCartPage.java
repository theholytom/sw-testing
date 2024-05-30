package cz.cvut.fel.ts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ShoppingCartPage {

    WebDriver driver;
    String url = "https://www.alza.cz/Order1.htm";

    @FindBy(className = "mainItem")
    WebElement outputName;

    @FindBy(className = "c5")
    WebElement outputPrize;

    @FindBy(xpath = "/html/body/div[5]/div/div/div[1]/div[5]/div/div/div[3]/div[7]/div/table/tbody/tr/td[3]/div/div[2]/input")
    WebElement outputQuantity;

    @FindBy(css = ".item-options__trigger.js-item-options-trigger")
    WebElement dropdown;

    @FindBy(xpath = "/html/body/div[5]/div/div/div[1]/div[5]/div/div/div[3]/div[7]/div/table/tbody/tr/td[7]/div/div/ul/li[1]")
    WebElement deleteButton;

    public ShoppingCartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        driver.get(url);
    }

    public void placeOrder() {
        WebElement placeOrderBtn = driver.findElement(By.xpath("//*[@class=\"btnx normal green arrowedRight order2 js-button-order-continue\"]"));
    }

    public double getTotalPrice() {
        WebElement totalPrice = driver.findElement(By.xpath("//*[@class=\"last price\"]"));
        return Double.parseDouble(totalPrice.getText().replace("Kč", "").replace(" ", ""));
    }

    public String getProductName() {
        return outputName.getText();
    }

    public int getQuantity() {
        return Integer.parseInt(outputQuantity.getAttribute("value"));
    }

    public int getProductPrice() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("c5")));

        return Integer.parseInt(outputPrize.getText().split(" ")[0]);
    }

    public void deleteFromCart() {
        dropdown.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[5]/div/div/div[1]/div[5]/div/div/div[3]/div[7]/div/table/tbody/tr/td[7]/div/div/ul/li[1]")));

        deleteButton.click();
    }
}
