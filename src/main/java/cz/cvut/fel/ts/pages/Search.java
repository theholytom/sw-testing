package cz.cvut.fel.ts.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class Search {

    WebDriver driver;

    @FindBy(css = ".name.browsinglink")
    List<WebElement> results;

    public Search(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public ProductPage clickResult(int id) {
        results.get(id).click();
        return new ProductPage(driver);
    }
}
