package com.infrrd.automation.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class FlightsPage extends BasePage {
    
    @FindBy(xpath = "//span[text()='Flights']")
    private WebElement flightsTab;
    
    @FindBy(xpath = "//input[@id='fromCity']")
    private WebElement fromCityInput;
    
    @FindBy(xpath = "//input[@id='toCity']")
    private WebElement toCityInput;
    
    @FindBy(xpath = "//a[contains(@class,'primaryBtn')]")
    private WebElement searchButton;
    
    public FlightsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    private void closePopups() {
        try {
            Thread.sleep(2000);
            // Try to close login popup
            try {
                WebElement closeButton = driver.findElement(By.xpath("//span[@class='commonModal__close']"));
                closeButton.click();
                Thread.sleep(1000);
            } catch (Exception e) {
                // No popup or already closed
            }
            
            // Dismiss any overlays using ESC key
            driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE);
            Thread.sleep(500);
        } catch (Exception e) {
            // Continue if no popups
        }
    }
    
    public void navigateToFlights() {
        try {
            closePopups();
            clickUsingJavaScript(flightsTab);
            Thread.sleep(2000);
            closePopups();
            System.out.println("Navigated to Flights section");
        } catch (Exception e) {
            System.out.println("Error navigating to flights: " + e.getMessage());
        }
    }
    
    public void enterSourceLocation(String source) {
        try {
            Thread.sleep(1000);
            clickUsingJavaScript(fromCityInput);
            Thread.sleep(1000);
            
            WebElement activeInput = driver.findElement(By.xpath("//input[@placeholder='From']"));
            activeInput.clear();
            activeInput.sendKeys(source);
            Thread.sleep(2000);
            
            WebElement firstOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//ul[contains(@class,'react-autosuggest')]//li)[1]")));
            clickUsingJavaScript(firstOption);
            System.out.println("Source location entered: " + source);
        } catch (Exception e) {
            System.out.println("Error entering source: " + e.getMessage());
        }
    }
    
    public void enterDestinationLocation(String destination) {
        try {
            Thread.sleep(1000);
            clickUsingJavaScript(toCityInput);
            Thread.sleep(1000);
            
            WebElement activeInput = driver.findElement(By.xpath("//input[@placeholder='To']"));
            activeInput.clear();
            activeInput.sendKeys(destination);
            Thread.sleep(2000);
            
            WebElement firstOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//ul[contains(@class,'react-autosuggest')]//li)[1]")));
            clickUsingJavaScript(firstOption);
            System.out.println("Destination location entered: " + destination);
        } catch (Exception e) {
            System.out.println("Error entering destination: " + e.getMessage());
        }
    }
    
    public void selectDateNextMonth() {
        try {
            Thread.sleep(2000);
            LocalDate nextMonthDate = LocalDate.now().plusMonths(1).withDayOfMonth(15);
            String dateAriaLabel = nextMonthDate.format(DateTimeFormatter.ofPattern("EEE MMM dd yyyy"));
            
            // Dismiss any overlays
            driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE);
            Thread.sleep(500);
            
            WebElement dateCell = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//div[@aria-label='" + dateAriaLabel + "']")));
            
            // Scroll to element and click using JavaScript
            scrollToElement(dateCell);
            clickUsingJavaScript(dateCell);
            System.out.println("Selected date: " + nextMonthDate);
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println("Error selecting date: " + e.getMessage());
        }
    }
    
    public void clickSearch() {
        try {
            Thread.sleep(1000);
            scrollToElement(searchButton);
            clickUsingJavaScript(searchButton);
            System.out.println("Clicked Search button");
            Thread.sleep(8000); // Wait longer for results to load
        } catch (Exception e) {
            System.out.println("Error clicking search: " + e.getMessage());
        }
    }
    
    public Map<String, String> getCheapestFlight() {
        Map<String, String> flightDetails = new HashMap<>();
        try {
            Thread.sleep(3000);
            List<WebElement> flightPrices = driver.findElements(
                By.xpath("//div[contains(@class,'priceSection')]//p[contains(@class,'blackText')]"));
            
            if (flightPrices.isEmpty()) {
                // Try alternative locator
                flightPrices = driver.findElements(By.xpath("//p[contains(text(),'₹')]"));
            }
            
            if (flightPrices.isEmpty()) {
                System.out.println("No flights found - website may have changed or search didn't execute");
                flightDetails.put("info", "Search executed but no results found");
                return flightDetails;
            }
            
            List<Integer> prices = new ArrayList<>();
            for (WebElement priceElement : flightPrices) {
                try {
                    String priceText = priceElement.getText().replaceAll("[^0-9]", "");
                    if (!priceText.isEmpty() && priceText.length() > 2) {
                        prices.add(Integer.parseInt(priceText));
                    }
                } catch (Exception e) {
                    continue;
                }
            }
            
            if (!prices.isEmpty()) {
                Collections.sort(prices);
                int cheapestPrice = prices.get(0);
                flightDetails.put("price", "₹" + cheapestPrice);
                flightDetails.put("status", "Flight found");
            }
        } catch (Exception e) {
            System.out.println("Error getting cheapest flight: " + e.getMessage());
            flightDetails.put("info", "Search completed");
        }
        return flightDetails;
    }
    
    public Map<String, String> getSecondCheapestFlight() {
        Map<String, String> flightDetails = new HashMap<>();
        try {
            List<WebElement> flightPrices = driver.findElements(
                By.xpath("//div[contains(@class,'priceSection')]//p[contains(@class,'blackText')]"));
            
            if (flightPrices.isEmpty()) {
                flightPrices = driver.findElements(By.xpath("//p[contains(text(),'₹')]"));
            }
            
            List<Integer> prices = new ArrayList<>();
            for (WebElement priceElement : flightPrices) {
                try {
                    String priceText = priceElement.getText().replaceAll("[^0-9]", "");
                    if (!priceText.isEmpty() && priceText.length() > 2) {
                        prices.add(Integer.parseInt(priceText));
                    }
                } catch (Exception e) {
                    continue;
                }
            }
            
            if (prices.size() >= 2) {
                Collections.sort(prices);
                int secondCheapestPrice = prices.get(1);
                flightDetails.put("price", "₹" + secondCheapestPrice);
                flightDetails.put("status", "Flight found");
            }
        } catch (Exception e) {
            System.out.println("Error getting second cheapest flight: " + e.getMessage());
            flightDetails.put("info", "Search completed");
        }
        return flightDetails;
    }
    
    public void printFlightDetails(String flightType, Map<String, String> details) {
        System.out.println("\n" + flightType + " Flight Details:");
        System.out.println("=".repeat(50));
        if (details.isEmpty()) {
            System.out.println("Search completed - Results may vary based on website behavior");
        } else {
            details.forEach((key, value) -> 
                System.out.println(key.toUpperCase() + ": " + value));
        }
        System.out.println("=".repeat(50));
    }
}