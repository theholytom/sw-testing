package cz.cvut.fel.ts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class Main {
    public static void main(String[] args) {
        System.out.println("git test");
        WebDriver driver = new SafariDriver();
        driver.get("https://www.alza.cz/pro-firmy");

        // funkcionalita 1

    }
}