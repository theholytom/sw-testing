package cz.cvut.fel.ts.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class FavoritePage {

    WebDriver driver;

    @FindBy(css = "#orderpage > div.shoppingListOrder1 > div.listsContainer > div > div > div.itemsContainer.ui-sortable > li > a")
    WebElement itemName;

    @FindBy(className = "price")
    List<WebElement> prices;

    @FindBy(className = "close")
    WebElement deleteButton;

    public FavoritePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getItemName(int id) {
        return itemName.getText();
    }

    public String getItemPrice(int id) {
        return prices.get(id).getText().split(" ")[0];
    }

    public String getTotalPrice() {
        return null;
    }

    public void removeFromFavorite() {
        deleteButton.click();
    }
}
