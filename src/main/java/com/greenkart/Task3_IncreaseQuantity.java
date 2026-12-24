
package com.greenkart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Task3_IncreaseQuantity extends BaseTest {

    public static void main(String[] args) {

        Task3_IncreaseQuantity test = new Task3_IncreaseQuantity();

        try {
            test.openBrowser();

            // Search for Brocolli
            WebElement searchBox = test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("input.search-keyword")
                )
            );

            searchBox.sendKeys("Brocolli");

            // Wait for product to appear
            test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h4[contains(text(),'Brocolli')]")
                )
            );

            // Increase quantity from 1 to 2
            WebElement incrementButton = test.wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.cssSelector(".increment")
                )
            );

            incrementButton.click();

            // Verify quantity
            WebElement quantity = test.driver.findElement(
                By.cssSelector(".quantity")
            );

            String actualQuantity = quantity.getAttribute("value");

            if ("2".equals(actualQuantity)) {
                System.out.println("PASS: Product quantity increased to 2");
            } else {
                System.out.println("FAIL: Expected 2 but found " + actualQuantity);
            }

        } catch (Exception e) {
            System.out.println("FAIL: " + e.getMessage());
            throw new RuntimeException(e);
        } finally {
            test.closeBrowser();
        }
    }
}
