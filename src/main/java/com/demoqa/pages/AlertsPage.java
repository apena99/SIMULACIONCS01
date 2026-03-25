package com.demoqa.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.demoqa.base.BasePage;

public class AlertsPage extends BasePage {

    private final By alertButton = By.id("alertButton");

    public AlertsPage(WebDriver driver) {
        super(driver);
    }

    public void openPage() {
        open("/alerts");
    }

    public void clickAlertButton() {
        click(alertButton);
    }

    public String getAlertText() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        return alert.getText();
    }

    public void acceptAlert() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }

    public boolean isAlertButtonDisplayed() {
        return isElementDisplayed(alertButton);
    }
}
