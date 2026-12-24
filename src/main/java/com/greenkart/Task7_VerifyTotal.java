
package com.greenkart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Task7_VerifyTotal extends BaseTest {

    public static void main(String[] args) {

        Task7_VerifyTotal test = new Task7_VerifyTotal();

        try {
            test.openBrowser();

            // Step 1: Search Brocolli
            WebElement searchBox = test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("input.search-keyword")
                )
            );

            searchBox.sendKeys("Brocolli");

            // Step 2: Wait for Brocolli
            test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h4[contains(text(),'Brocolli')]")
                )
            );

            // Step 3: Increase quantity to 2
            test.wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.cssSelector(".increment")
                )
            ).click();

            // Step 4: Add Brocolli to cart
            test.driver.findElement(
                By.xpath("//h4[contains(text(),'Brocolli')]/following::button[contains(text(),'ADD TO CART')][1]")
            ).click();

            System.out.println("PASS: Two Brocolli added to cart");

            // Step 5: Search Carrot
            searchBox.clear();
            searchBox.sendKeys("Carrot");

            test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h4[contains(text(),'Carrot')]")
                )
            );

            // Step 6: Add Carrot to cart
            test.wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//h4[contains(text(),'Carrot')]/following::button[contains(text(),'ADD TO CART')][1]")
                )
            ).click();

            System.out.println("PASS: Carrot added to cart");

            // Step 7: Open cart
            test.wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a.cart-icon")
                )
            ).click();

            // Step 8: Wait for cart preview
            test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".cart-preview")
                )
            );

            // Step 9: Find checkout button
            By checkoutLocator = By.xpath(
                "//button[contains(text(),'PROCEED TO CHECKOUT')]"
            );

            WebElement checkoutButton = test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    checkoutLocator
                )
            );

            // Step 10: Scroll and click checkout
            ((JavascriptExecutor) test.driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                checkoutButton
            );

            ((JavascriptExecutor) test.driver).executeScript(
                "arguments[0].click();",
                checkoutButton
            );

            System.out.println("PASS: Checkout button clicked");

            // Step 11: Wait for cart total
            String total = test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("span.totAmt")
                )
            ).getText();

            System.out.println("Cart total amount: " + total);

            // Step 12: Verify total amount
            if (!total.isEmpty() &&
                Double.parseDouble(total) > 0) {

                System.out.println(
                    "PASS: Cart total displayed correctly"
                );

            } else {

                System.out.println("FAIL: Invalid cart total");
            }

        } catch (Exception e) {

            System.out.println("FAIL: " + e.getMessage());
            throw new RuntimeException(e);

        } finally {

            test.closeBrowser();
        }
    }
}
