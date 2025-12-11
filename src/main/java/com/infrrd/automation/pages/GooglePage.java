package com.infrrd.automation.pages;


import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GooglePage extends BasePage {
    
    @FindBy(name = "q")
    private WebElement searchBox;
    
    @FindBy(name = "btnK")
    private WebElement searchButton;
    
    public GooglePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    public void navigateToGoogle() {
        driver.get("https://www.google.com");
        System.out.println("Navigated to Google");
    }
    
    public void searchQuery(String query) {
        try {
            Thread.sleep(1000);
            enterText(searchBox, query);
            searchBox.sendKeys(Keys.ENTER);
            System.out.println("Searched for: " + query);
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Error searching on Google: " + e.getMessage());
        }
    }
    
    public boolean verifySearchResults() {
        try {
            return isElementDisplayed(By.id("search"));
        } catch (Exception e) {
            return false;
        }
    }
    
    public String getPageTitle() {
        return driver.getTitle();
    }
}