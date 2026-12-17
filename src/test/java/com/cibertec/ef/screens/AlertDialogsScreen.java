package com.cibertec.ef.screens;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class AlertDialogsScreen extends PageObject {

    private static final By OPCION_ALERT_DIALOGS = AppiumBy.accessibilityId("Alert Dialogs");
    private static final By BOTON_LIST_DIALOG = AppiumBy.accessibilityId("List dialog");
    private static final By MENSAJE_CONFIRMACION = AppiumBy.id("android:id/message");

    public void abrirAlertDialogs() {
        $(OPCION_ALERT_DIALOGS).waitUntilClickable().click();
    }

    public void abrirListDialog() {
        $(BOTON_LIST_DIALOG).waitUntilClickable().click();
    }

    public void seleccionarOpcion(String opcion) {
        By locatorOpcion = AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"" + opcion + "\")");
        $(locatorOpcion).waitUntilClickable().click();
    }

    public String obtenerMensajeConfirmacion() {
        return $(MENSAJE_CONFIRMACION).waitUntilVisible().getText();
    }
}