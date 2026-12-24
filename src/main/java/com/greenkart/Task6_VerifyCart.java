
package com.greenkart;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Task6_VerifyCart extends BaseTest {

    public static void main(String[] args) {

        Task6_VerifyCart test = new Task6_VerifyCart();

        try {
            test.openBrowser();

            // Add Brocolli
            test.driver.findElement(
                By.cssSelector("input.search-keyword")
            ).sendKeys("Brocolli");

            test.driver.findElement(
                By.xpath("//h4[contains(text(),'Brocolli')]/following::button[contains(text(),'ADD TO CART')][1]")
            ).click();

            // Search Carrot
            test.driver.findElement(
                By.cssSelector("input.search-keyword")
            ).clear();

            test.driver.findElement(
                By.cssSelector("input.search-keyword")
            ).sendKeys("Carrot");

            test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h4[contains(text(),'Carrot')]")
                )
            );

            test.driver.findElement(
                By.xpath("//h4[contains(text(),'Carrot')]/following::button[contains(text(),'ADD TO CART')][1]")
            ).click();

            // Open cart
            test.driver.findElement(
                By.cssSelector("a.cart-icon")
            ).click();

            String cartText = test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".cart-preview")
                )
            ).getText();

            if (cartText.contains("Brocolli") &&
                cartText.contains("Carrot")) {

                System.out.println("PASS: Both products found in cart");

            } else {
                System.out.println("FAIL: Products not found in cart");
            }

        } finally {
            test.closeBrowser();
        }
    }
}

