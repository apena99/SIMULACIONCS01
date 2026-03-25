package com.demoqa.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.AlertsPage;
import com.demoqa.pages.ButtonsPage;
import com.demoqa.pages.CheckBoxPage;
import com.demoqa.pages.PracticeFormPage;
import com.demoqa.pages.SelectMenuPage;

public class DemoQaTests extends BaseTest {

    private PracticeFormPage practiceFormPage;
    private CheckBoxPage checkBoxPage;
    private SelectMenuPage selectMenuPage;
    private AlertsPage alertsPage;
    private ButtonsPage buttonsPage;

    @BeforeEach
    public void initializePages() {
        practiceFormPage = new PracticeFormPage(driver);
        checkBoxPage = new CheckBoxPage(driver);
        selectMenuPage = new SelectMenuPage(driver);
        alertsPage = new AlertsPage(driver);
        buttonsPage = new ButtonsPage(driver);
    }

    @Test
    @DisplayName("Debe llenar y enviar el formulario correctamente")
    public void shouldFillAndSubmitFormSuccessfully() {
        practiceFormPage.openPage();
        practiceFormPage.fillStudentInformation(
                "Ana",
                "Perez",
                "ana.perez@correo.com",
                "Female",
                "8888777766");
        practiceFormPage.submitForm();

        assertTrue(practiceFormPage.isConfirmationModalDisplayed(),
                "El modal de confirmacion debe mostrarse despues de enviar el formulario.");
        assertEquals("Thanks for submitting the form", practiceFormPage.getModalTitle(),
                "El titulo del modal no coincide con el esperado.");
        assertEquals("Ana Perez", practiceFormPage.getSubmittedValue("Student Name"),
                "El nombre enviado no coincide.");
        assertEquals("ana.perez@correo.com", practiceFormPage.getSubmittedValue("Student Email"),
                "El correo enviado no coincide.");
        assertEquals("Female", practiceFormPage.getSubmittedValue("Gender"),
                "El genero enviado no coincide.");
        assertEquals("8888777766", practiceFormPage.getSubmittedValue("Mobile"),
                "El numero de telefono enviado no coincide.");

        captureBrowserScreenshot("01_formulario_enviado_correctamente");
    }

    @Test
    @DisplayName("Debe validar los campos obligatorios del formulario")
    public void shouldValidateRequiredFieldsInForm() {
        practiceFormPage.openPage();
        practiceFormPage.submitEmptyForm();

        assertTrue(practiceFormPage.isFormValidationTriggered(),
                "El formulario debio activar la validacion de campos obligatorios.");
        assertFalse(practiceFormPage.isFirstNameValid(),
                "El campo First Name no deberia ser valido cuando esta vacio.");
        assertFalse(practiceFormPage.isLastNameValid(),
                "El campo Last Name no deberia ser valido cuando esta vacio.");
        assertFalse(practiceFormPage.isMobileValid(),
                "El campo Mobile no deberia ser valido cuando esta vacio.");
        assertFalse(practiceFormPage.isConfirmationModalDisplayed(),
                "No debe mostrarse el modal de confirmacion si faltan datos obligatorios.");

        captureBrowserScreenshot("02_validacion_campos_obligatorios");
    }

    @Test
    @DisplayName("Debe seleccionar un checkbox y mostrar el resultado")
    public void shouldSelectCheckBoxSuccessfully() {
        checkBoxPage.openPage();
        checkBoxPage.selectHomeCheckBox();

        assertTrue(checkBoxPage.isResultPanelDisplayed(),
                "El panel de resultado debe aparecer despues de seleccionar el checkbox.");
        assertTrue(checkBoxPage.getResultText().contains("home"),
                "El resultado debe indicar que el checkbox Home fue seleccionado.");

        captureBrowserScreenshot("03_checkbox_seleccionado");
    }

    @Test
    @DisplayName("Debe seleccionar una opcion del dropdown")
    public void shouldSelectValueFromDropdown() {
        selectMenuPage.openPage();
        selectMenuPage.selectColor("Purple");

        assertEquals("Purple", selectMenuPage.getSelectedColor(),
                "El color seleccionado en el dropdown no coincide con el esperado.");

        captureBrowserScreenshot("04_dropdown_color_purple");
    }

    @Test
    @DisplayName("Debe manejar una alerta correctamente")
    public void shouldHandleAlertSuccessfully() {
        alertsPage.openPage();
        alertsPage.clickAlertButton();

        assertEquals("You clicked a button", alertsPage.getAlertText(),
                "El texto de la alerta no coincide con el esperado.");

        captureDesktopScreenshot("05_alerta_mostrada");

        alertsPage.acceptAlert();

        assertTrue(alertsPage.isAlertButtonDisplayed(),
                "El boton de alerta debe seguir visible despues de cerrar la alerta.");
    }

    @Test
    @DisplayName("Debe hacer clic en botones y validar los mensajes")
    public void shouldClickButtonsAndValidateMessages() {
        buttonsPage.openPage();
        buttonsPage.performDoubleClick();
        buttonsPage.performRightClick();
        buttonsPage.performDynamicClick();

        assertEquals("You have done a double click", buttonsPage.getDoubleClickMessage(),
                "El mensaje del doble clic no coincide con el esperado.");
        assertEquals("You have done a right click", buttonsPage.getRightClickMessage(),
                "El mensaje del clic derecho no coincide con el esperado.");
        assertEquals("You have done a dynamic click", buttonsPage.getDynamicClickMessage(),
                "El mensaje del clic dinamico no coincide con el esperado.");

        captureBrowserScreenshot("06_botones_validados");
    }
}
