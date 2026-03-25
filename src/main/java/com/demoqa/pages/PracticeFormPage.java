package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.demoqa.base.BasePage;

public class PracticeFormPage extends BasePage {

    private final By form = By.id("userForm");
    private final By firstNameField = By.id("firstName");
    private final By lastNameField = By.id("lastName");
    private final By emailField = By.id("userEmail");
    private final By mobileField = By.id("userNumber");
    private final By submitButton = By.id("submit");
    private final By confirmationModalTitle = By.id("example-modal-sizes-title-lg");

    public PracticeFormPage(WebDriver driver) {
        super(driver);
    }

    public void openPage() {
        open("/automation-practice-form");
    }

    public void fillStudentInformation(String firstName, String lastName, String email, String gender, String mobile) {
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(emailField, email);
        selectGender(gender);
        type(mobileField, mobile);
    }

    public void selectGender(String gender) {
        By genderOption = By.xpath("//label[text()='" + gender + "']");
        click(genderOption);
    }

    public void submitForm() {
        click(submitButton);
    }

    public void submitEmptyForm() {
        click(submitButton);
    }

    public boolean isConfirmationModalDisplayed() {
        return isElementDisplayed(confirmationModalTitle);
    }

    public String getModalTitle() {
        return getText(confirmationModalTitle);
    }

    public String getSubmittedValue(String rowName) {
        By valueLocator = By.xpath("//td[text()='" + rowName + "']/following-sibling::td");
        return getText(valueLocator);
    }

    public boolean isFormValidationTriggered() {
        String formClasses = waitForVisibility(form).getAttribute("class");
        return formClasses != null && formClasses.contains("was-validated");
    }

    public boolean isFirstNameValid() {
        return isNativeValidationPassed(firstNameField);
    }

    public boolean isLastNameValid() {
        return isNativeValidationPassed(lastNameField);
    }

    public boolean isMobileValid() {
        return isNativeValidationPassed(mobileField);
    }
}
