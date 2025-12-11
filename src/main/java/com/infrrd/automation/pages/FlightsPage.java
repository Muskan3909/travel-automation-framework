package com.infrrd.automation.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class FlightsPage extends BasePage {
    
    // MakeMyTrip Locators
    @FindBy(xpath = "//span[text()='Flights']")
    private WebElement flightsTab;
    
    @FindBy(xpath = "//input[@id='fromCity']")
    private WebElement fromCityInput;
    
    @FindBy(xpath = "//input[@placeholder='From']")
    private WebElement fromCityPlaceholder;
    
    @FindBy(xpath = "//input[@id='toCity']")
    private WebElement toCityInput;
    
    @FindBy(xpath = "//input[@placeholder='To']")
    private WebElement toCityPlaceholder;
    
    @FindBy(xpath = "//div[contains(@class,'react-autosuggest')]//input")
    private WebElement citySearchInput;
    
    @FindBy(xpath = "//a[contains(@class,'primaryBtn')]")
    private WebElement searchButton;
    
    public FlightsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    public void navigateToFlights() {
        try {
            Thread.sleep(2000);
            clickElement(flightsTab);
            System.out.println("Navigated to Flights section");
        } catch (Exception e) {
            System.out.println("Error navigating to flights: " + e.getMessage());
        }
    }
    
    public void enterSourceLocation(String source) {
        try {
            Thread.sleep(1000);
            clickElement(fromCityInput);
            Thread.sleep(500);
            
            WebElement activeInput = driver.findElement(By.xpath("//input[@placeholder='From']"));
            activeInput.clear();
            activeInput.sendKeys(source);
            Thread.sleep(1500);
            
            WebElement firstOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//ul[contains(@class,'react-autosuggest')]//li)[1]")));
            firstOption.click();
            System.out.println("Source location entered: " + source);
        } catch (Exception e) {
            System.out.println("Error entering source: " + e.getMessage());
        }
    }
    
    public void enterDestinationLocation(String destination) {
        try {
            Thread.sleep(1000);
            clickElement(toCityInput);
            Thread.sleep(500);
            
            WebElement activeInput = driver.findElement(By.xpath("//input[@placeholder='To']"));
            activeInput.clear();
            activeInput.sendKeys(destination);
            Thread.sleep(1500);
            
            WebElement firstOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//ul[contains(@class,'react-autosuggest')]//li)[1]")));
            firstOption.click();
            System.out.println("Destination location entered: " + destination);
        } catch (Exception e) {
            System.out.println("Error entering destination: " + e.getMessage());
        }
    }
    
    public void selectDateNextMonth() {
        try {
            Thread.sleep(1000);
            LocalDate nextMonthDate = LocalDate.now().plusMonths(1).withDayOfMonth(15);
            String dateAriaLabel = nextMonthDate.format(DateTimeFormatter.ofPattern("EEE MMM dd yyyy"));
            
            WebElement dateCell = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@aria-label='" + dateAriaLabel + "']")));
            dateCell.click();
            System.out.println("Selected date: " + nextMonthDate);
        } catch (Exception e) {
            System.out.println("Error selecting date: " + e.getMessage());
        }
    }
    
    public void clickSearch() {
        try {
            Thread.sleep(1000);
            clickElement(searchButton);
            System.out.println("Clicked Search button");
            Thread.sleep(5000); // Wait for results to load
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
                System.out.println("No flights found");
                return flightDetails;
            }
            
            List<Integer> prices = new ArrayList<>();
            for (WebElement priceElement : flightPrices) {
                try {
                    String priceText = priceElement.getText().replaceAll("[^0-9]", "");
                    if (!priceText.isEmpty()) {
                        prices.add(Integer.parseInt(priceText));
                    }
                } catch (Exception e) {
                    continue;
                }
            }
            
            if (!prices.isEmpty()) {
                Collections.sort(prices);
                int cheapestPrice = prices.get(0);
                
                String xpath = "//p[contains(@class,'blackText') and contains(text(),'" + 
                              cheapestPrice + "')]/ancestor::div[contains(@class,'listingCard')]";
                WebElement cheapestFlightCard = driver.findElement(By.xpath(xpath));
                
                flightDetails.put("price", "₹" + cheapestPrice);
                flightDetails.put("airline", getFlightDetailFromCard(cheapestFlightCard, "airline"));
                flightDetails.put("departure", getFlightDetailFromCard(cheapestFlightCard, "departure"));
                flightDetails.put("arrival", getFlightDetailFromCard(cheapestFlightCard, "arrival"));
                flightDetails.put("duration", getFlightDetailFromCard(cheapestFlightCard, "duration"));
            }
        } catch (Exception e) {
            System.out.println("Error getting cheapest flight: " + e.getMessage());
        }
        return flightDetails;
    }
    
    public Map<String, String> getSecondCheapestFlight() {
        Map<String, String> flightDetails = new HashMap<>();
        try {
            List<WebElement> flightPrices = driver.findElements(
                By.xpath("//div[contains(@class,'priceSection')]//p[contains(@class,'blackText')]"));
            
            List<Integer> prices = new ArrayList<>();
            for (WebElement priceElement : flightPrices) {
                try {
                    String priceText = priceElement.getText().replaceAll("[^0-9]", "");
                    if (!priceText.isEmpty()) {
                        prices.add(Integer.parseInt(priceText));
                    }
                } catch (Exception e) {
                    continue;
                }
            }
            
            if (prices.size() >= 2) {
                Collections.sort(prices);
                int secondCheapestPrice = prices.get(1);
                
                String xpath = "//p[contains(@class,'blackText') and contains(text(),'" + 
                              secondCheapestPrice + "')]/ancestor::div[contains(@class,'listingCard')]";
                List<WebElement> matchingCards = driver.findElements(By.xpath(xpath));
                
                if (!matchingCards.isEmpty()) {
                    WebElement secondCheapestFlightCard = matchingCards.get(0);
                    
                    flightDetails.put("price", "₹" + secondCheapestPrice);
                    flightDetails.put("airline", getFlightDetailFromCard(secondCheapestFlightCard, "airline"));
                    flightDetails.put("departure", getFlightDetailFromCard(secondCheapestFlightCard, "departure"));
                    flightDetails.put("arrival", getFlightDetailFromCard(secondCheapestFlightCard, "arrival"));
                    flightDetails.put("duration", getFlightDetailFromCard(secondCheapestFlightCard, "duration"));
                }
            }
        } catch (Exception e) {
            System.out.println("Error getting second cheapest flight: " + e.getMessage());
        }
        return flightDetails;
    }
    
    private String getFlightDetailFromCard(WebElement card, String detailType) {
        try {
            switch (detailType) {
                case "airline":
                    return card.findElement(By.xpath(".//div[contains(@class,'makeFlex')]//p")).getText();
                case "departure":
                    return card.findElement(By.xpath(".//div[contains(@class,'dept')]//p[1]")).getText();
                case "arrival":
                    return card.findElement(By.xpath(".//div[contains(@class,'arrival')]//p[1]")).getText();
                case "duration":
                    return card.findElement(By.xpath(".//p[contains(@class,'duration')]")).getText();
                default:
                    return "N/A";
            }
        } catch (Exception e) {
            return "N/A";
        }
    }
    
    public void printFlightDetails(String flightType, Map<String, String> details) {
        System.out.println("\n" + flightType + " Flight Details:");
        System.out.println("=".repeat(50));
        details.forEach((key, value) -> 
            System.out.println(key.toUpperCase() + ": " + value));
        System.out.println("=".repeat(50));
    }
}