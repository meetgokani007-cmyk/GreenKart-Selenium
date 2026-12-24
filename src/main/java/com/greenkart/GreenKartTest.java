
package com.greenkart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.nio.file.Files;
import java.nio.file.Path;

public class GreenKartTest {

    public static void main(String[] args) throws Exception {

        ChromeOptions options = new ChromeOptions();

        // Run Chrome in the cloud without opening a window
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        WebDriver driver = new ChromeDriver(options);

        try {
            driver.manage().window().maximize();

            // Open GreenKart website
            driver.get(
                "https://rahulshettyacademy.com/seleniumPractise/#/"
            );

            System.out.println("Website opened successfully");

            // Wait for the search box
            WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
            );

            WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("input.search-keyword")
                )
            );

            // Search for Brocolli
            searchBox.sendKeys("Brocolli");

            // Wait for search results
            WebElement result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".product")
                )
            );

            // Verify product
            if (result.getText().contains("Brocolli")) {
                System.out.println("PASS: Brocolli found");
            } else {
                System.out.println("FAIL: Brocolli not found");
            }

            // Save screenshot
            Files.createDirectories(Path.of("screenshots"));

            var screenshot = ((org.openqa.selenium.TakesScreenshot) driver)
                    .getScreenshotAs(
                        org.openqa.selenium.OutputType.BYTES
                    );

            Files.write(
                Path.of("screenshots/greenKart.png"),
                screenshot
            );

            System.out.println("Screenshot saved");

        } finally {
            driver.quit();
        }
    }
}
