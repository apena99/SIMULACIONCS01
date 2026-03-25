package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.demoqa.base.BasePage;

public class CheckBoxPage extends BasePage {

    private final By homeCheckBox = By.cssSelector("span.rc-tree-checkbox[aria-label='Select Home']");
    private final By resultPanel = By.id("result");

    public CheckBoxPage(WebDriver driver) {
        super(driver);
    }

    public void openPage() {
        open("/checkbox");
    }

    public void selectHomeCheckBox() {
        click(homeCheckBox);
    }

    public boolean isResultPanelDisplayed() {
        return isElementDisplayed(resultPanel);
    }

    public String getResultText() {
        return getText(resultPanel).toLowerCase();
    }
}
