package com.demoqa.base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {

    private static final String BASE_URL = "https://demoqa.com";

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected JavascriptExecutor js;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;
    }

    protected void open(String path) {
        driver.get(BASE_URL + path);
        waitForPageToLoad();
        removeFixedElements();
    }

    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator) {
        scrollIntoView(locator);

        try {
            waitForClickable(locator).click();
        } catch (Exception exception) {
            jsClick(locator);
        }
    }

    protected void type(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        scrollIntoView(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected void jsClick(By locator) {
        WebElement element = waitForVisibility(locator);
        js.executeScript("arguments[0].click();", element);
    }

    protected void scrollIntoView(By locator) {
        WebElement element = waitForVisibility(locator);
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    protected void selectByVisibleText(By locator, String visibleText) {
        Select select = new Select(waitForVisibility(locator));
        select.selectByVisibleText(visibleText);
    }

    protected String getText(By locator) {
        return waitForVisibility(locator).getText().trim();
    }

    protected boolean isElementDisplayed(By locator) {
        try {
            return waitForVisibility(locator).isDisplayed();
        } catch (TimeoutException exception) {
            return false;
        }
    }

    protected boolean isNativeValidationPassed(By locator) {
        WebElement element = waitForVisibility(locator);
        return (Boolean) js.executeScript("return arguments[0].checkValidity();", element);
    }

    protected void waitForPageToLoad() {
        wait.until(driver -> "complete".equals(js.executeScript("return document.readyState")));
    }

    protected void removeFixedElements() {
        js.executeScript(
                "document.querySelectorAll('#fixedban, #RightSide_Advertisement, #adplus-anchor, "
                        + "iframe[id*=\"google_ads\"], iframe[src*=\"google\"], .advertisement')"
                        + ".forEach(function(element) { element.remove(); });");
    }
}
