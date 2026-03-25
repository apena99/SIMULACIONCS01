package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import com.demoqa.base.BasePage;

public class SelectMenuPage extends BasePage {

    private final By oldStyleSelectMenu = By.id("oldSelectMenu");

    public SelectMenuPage(WebDriver driver) {
        super(driver);
    }

    public void openPage() {
        open("/select-menu");
    }

    public void selectColor(String color) {
        selectByVisibleText(oldStyleSelectMenu, color);
    }

    public String getSelectedColor() {
        Select select = new Select(waitForVisibility(oldStyleSelectMenu));
        return select.getFirstSelectedOption().getText().trim();
    }
}
