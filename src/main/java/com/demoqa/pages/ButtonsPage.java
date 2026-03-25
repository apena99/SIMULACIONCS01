package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import com.demoqa.base.BasePage;

public class ButtonsPage extends BasePage {

    private final By doubleClickButton = By.id("doubleClickBtn");
    private final By rightClickButton = By.id("rightClickBtn");
    private final By dynamicClickButton = By.xpath("//button[text()='Click Me']");
    private final By doubleClickMessage = By.id("doubleClickMessage");
    private final By rightClickMessage = By.id("rightClickMessage");
    private final By dynamicClickMessage = By.id("dynamicClickMessage");

    public ButtonsPage(WebDriver driver) {
        super(driver);
    }

    public void openPage() {
        open("/buttons");
    }

    public void performDoubleClick() {
        Actions actions = new Actions(driver);
        actions.doubleClick(waitForClickable(doubleClickButton)).perform();
    }

    public void performRightClick() {
        Actions actions = new Actions(driver);
        actions.contextClick(waitForClickable(rightClickButton)).perform();
    }

    public void performDynamicClick() {
        click(dynamicClickButton);
    }

    public String getDoubleClickMessage() {
        return getText(doubleClickMessage);
    }

    public String getRightClickMessage() {
        return getText(rightClickMessage);
    }

    public String getDynamicClickMessage() {
        return getText(dynamicClickMessage);
    }
}
