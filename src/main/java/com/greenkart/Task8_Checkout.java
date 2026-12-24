
package com.greenkart;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Task8_Checkout extends BaseTest {

    public static void main(String[] args) {

        Task8_Checkout test = new Task8_Checkout();

        try {
            // Step 1: Open website
            test.openBrowser();

            // Step 2: Search Brocolli
            test.driver.findElement(
                By.cssSelector("input.search-keyword")
            ).sendKeys("Brocolli");

            // Step 3: Add Brocolli to cart
            test.wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//h4[contains(text(),'Brocolli')]/following::button[contains(text(),'ADD TO CART')][1]")
                )
            ).click();

            System.out.println("PASS: Brocolli added to cart");

            // Step 4: Open cart
            test.driver.findElement(
                By.cssSelector("a.cart-icon")
            ).click();

            test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".cart-preview")
                )
            );

            // Step 5: Click Proceed to Checkout
            var checkoutButton = test.wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]")
                )
            );

            ((JavascriptExecutor) test.driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                checkoutButton
            );

            ((JavascriptExecutor) test.driver).executeScript(
                "arguments[0].click();",
                checkoutButton
            );

            System.out.println("PASS: Checkout button clicked");

            // Step 6: Verify promo code field
            test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("input.promoCode")
                )
            );

            System.out.println("PASS: Checkout page opened");
            System.out.println("PASS: Promo code field is visible");

        } catch (Exception e) {

            System.out.println("FAIL: " + e.getMessage());
            e.printStackTrace();

        } finally {
            test.closeBrowser();
        }
    }
}
