
package com.greenkart;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Task4_AddToCart extends BaseTest {

    public static void main(String[] args) {

        Task4_AddToCart test = new Task4_AddToCart();

        try {
            test.openBrowser();

            test.wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("input.search-keyword")
                )
            ).sendKeys("Brocolli");

            test.wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//h4[contains(text(),'Brocolli')]/following::button[contains(text(),'ADD TO CART')][1]")
                )
            ).click();

            System.out.println("PASS: Brocolli added to cart");

        } finally {
            test.closeBrowser();
        }
    }
}

