
package com.greenkart;

public class Task1_OpenWebsite extends BaseTest {

    public static void main(String[] args) {

        Task1_OpenWebsite test = new Task1_OpenWebsite();

        try {
            test.openBrowser();

            System.out.println("PASS: GreenKart website opened");

        } finally {
            test.closeBrowser();
        }
    }
}
