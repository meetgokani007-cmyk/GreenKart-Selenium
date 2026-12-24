
package com.greenkart;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Task9_PromoCode extends BaseTest {

    public static void main(String[] args) {

        Task9_PromoCode test = new Task9_PromoCode();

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

            System.out.println("PASS: Checkout opened");

            // Step 6: Enter promo code
            test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("input.promoCode")
                )
            ).sendKeys("rahulshettyacademy");

            // Step 7: Click Apply
            test.driver.findElement(
                By.cssSelector("button.promoBtn")
            ).click();

            System.out.println("PASS: Promo code submitted");

            // Step 8: Verify promo code response
            String response = test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("span.promoInfo")
                )
            ).getText();

            if (!response.trim().isEmpty()) {
                System.out.println("Promo code response: " + response);
                System.out.println("PASS: Promo code response displayed");
            } else {
                System.out.println("FAIL: Promo code response is empty");
            }

        } catch (Exception e) {

            System.out.println("FAIL: " + e.getMessage());
            e.printStackTrace();

        } finally {
            test.closeBrowser();
        }
    }
}
