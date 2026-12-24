
package com.greenkart;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Task5_AddAnotherProduct extends BaseTest {

    public static void main(String[] args) {

        Task5_AddAnotherProduct test = new Task5_AddAnotherProduct();

        try {
            test.openBrowser();

            // Search Carrot
            test.driver.findElement(
                By.cssSelector("input.search-keyword")
            ).sendKeys("Carrot");

            // Wait until Carrot is displayed
            test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h4[contains(text(),'Carrot')]")
                )
            );

            // Add Carrot to cart
            test.driver.findElement(
                By.xpath("//h4[contains(text(),'Carrot')]/following::button[contains(text(),'ADD TO CART')][1]")
            ).click();

            System.out.println("PASS: Carrot added to cart");

        } finally {
            test.closeBrowser();
        }
    }
}