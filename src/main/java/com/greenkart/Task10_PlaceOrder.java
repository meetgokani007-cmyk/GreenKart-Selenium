
package com.greenkart;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class Task10_PlaceOrder extends BaseTest {

    public static void main(String[] args) {

        Task10_PlaceOrder test = new Task10_PlaceOrder();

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

            // Step 5: Proceed to checkout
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

            // Step 6: Wait for country dropdown
            test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("select")
                )
            );

            // Step 7: Select India
            Select country = new Select(
                test.driver.findElement(By.cssSelector("select"))
            );

            country.selectByVisibleText("India");

            System.out.println("PASS: India selected");

            // Step 8: Accept terms and conditions
            test.driver.findElement(
                By.cssSelector("input.chkAgree")
            ).click();

            System.out.println("PASS: Terms accepted");

            // Step 9: Place order
            test.wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'Proceed')]")
                )
            ).click();

            System.out.println("PASS: Place order button clicked");

            // Step 10: Verify order confirmation
            boolean orderConfirmed = test.wait.until(driver -> {
                String pageText = driver.findElement(
                    By.tagName("body")
                ).getText();

                return pageText.contains("successfully")
                    || pageText.contains("Thank you");
            });

            if (orderConfirmed) {
                System.out.println("PASS: Order confirmation displayed");
            }

        } catch (Exception e) {

            System.out.println("FAIL: " + e.getMessage());
            e.printStackTrace();

        } finally {
            test.closeBrowser();
        }
    }
}
