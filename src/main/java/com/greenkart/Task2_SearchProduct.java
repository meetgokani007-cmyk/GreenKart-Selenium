
package com.greenkart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Task2_SearchProduct extends BaseTest {

    public static void main(String[] args) {

        Task2_SearchProduct test = new Task2_SearchProduct();

        try {
            test.openBrowser();

            WebElement searchBox = test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("input.search-keyword")
                )
            );

            searchBox.sendKeys("Brocolli");

            WebElement product = test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h4[contains(text(),'Brocolli')]")
                )
            );

            if (product.isDisplayed()) {
                System.out.println("PASS: Brocolli found");
            } else {
                System.out.println("FAIL: Brocolli not found");
            }

        } finally {
            test.closeBrowser();
        }
    }
}
