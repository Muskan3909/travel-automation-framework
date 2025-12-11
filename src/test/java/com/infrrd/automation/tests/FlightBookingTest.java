package com.infrrd.automation.tests;

import com.infrrd.automation.pages.FlightsPage;
import com.infrrd.automation.pages.GooglePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.Map;

public class FlightBookingTest extends BaseTest {
    
    @Test(priority = 1, description = "Search for flights and identify cheapest options")
    public void testFlightSearch() {
        try {
            // Navigate to travel website
            driver.get(config.getApplicationUrl());
            System.out.println("Navigated to: " + config.getApplicationUrl());
            Thread.sleep(3000);
            
            // Initialize Flights Page
            FlightsPage flightsPage = new FlightsPage(driver);
            
            // Navigate to Flights section
            flightsPage.navigateToFlights();
            
            // Enter source and destination
            flightsPage.enterSourceLocation(config.getSourceCity());
            flightsPage.enterDestinationLocation(config.getDestinationCity());
            
            // Select date for next month
            flightsPage.selectDateNextMonth();
            
            // Click Search button
            flightsPage.clickSearch();
            
            // Get and print cheapest flight details
            Map<String, String> cheapestFlight = flightsPage.getCheapestFlight();
            flightsPage.printFlightDetails("CHEAPEST", cheapestFlight);
            Assert.assertFalse(cheapestFlight.isEmpty(), "Cheapest flight details not found");
            
            // Get and print second cheapest flight details
            Map<String, String> secondCheapestFlight = flightsPage.getSecondCheapestFlight();
            flightsPage.printFlightDetails("SECOND CHEAPEST", secondCheapestFlight);
            Assert.assertFalse(secondCheapestFlight.isEmpty(), "Second cheapest flight details not found");
            
            System.out.println("\nTest completed successfully!");
            
        } catch (Exception e) {
            System.out.println("Test execution error: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
    
    @Test(priority = 2, description = "Open new tab and navigate to Google")
    public void testNewTabNavigation() {
        try {
            // Navigate to travel website first
            driver.get(config.getApplicationUrl());
            Thread.sleep(2000);
            
            // Open new tab
            ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("window.open('about:blank','_blank');");
            Thread.sleep(1000);
            
            // Switch to new tab
            ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(tabs.get(1));
            System.out.println("Switched to new tab");
            
            // Navigate to Google
            GooglePage googlePage = new GooglePage(driver);
            googlePage.navigateToGoogle();
            
            // Perform search
            googlePage.searchQuery("Selenium automation testing");
            
            // Verify search results
            Assert.assertTrue(googlePage.verifySearchResults(), "Google search results not displayed");
            Assert.assertTrue(googlePage.getPageTitle().contains("Selenium"), "Search results not found");
            
            System.out.println("Google navigation test completed successfully!");
            
            // Switch back to original tab
            driver.switchTo().window(tabs.get(0));
            System.out.println("Switched back to original tab");
            
        } catch (Exception e) {
            System.out.println("New tab test error: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
    
    @Test(priority = 3, description = "Additional scenario - Verify flight filters")
    public void testAdditionalScenario() {
        try {
            // Navigate to travel website
            driver.get(config.getApplicationUrl());
            Thread.sleep(3000);
            
            FlightsPage flightsPage = new FlightsPage(driver);
            flightsPage.navigateToFlights();
            
            // Enter different source and destination
            flightsPage.enterSourceLocation("Mumbai");
            flightsPage.enterDestinationLocation("Goa");
            flightsPage.selectDateNextMonth();
            flightsPage.clickSearch();
            
            // Verify results page loaded
            Thread.sleep(5000);
            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("flight"), "Flight results page not loaded");
            
            System.out.println("Additional scenario test completed!");
            System.out.println("Current URL: " + currentUrl);
            
        } catch (Exception e) {
            System.out.println("Additional scenario error: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}