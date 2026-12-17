package com.cibertec.ef.screens;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class InicioScreen extends PageObject {

    private static final By OPCION_APP = AppiumBy.accessibilityId("App");
    private static final By OPCION_TEXT = AppiumBy.accessibilityId("Text");

    public boolean estaVisible() {
        return $(OPCION_APP).waitUntilVisible().isVisible();
    }

    public void abrirApp() {
        $(OPCION_APP).waitUntilClickable().click();
    }

    public void abrirText() {
        $(OPCION_TEXT).waitUntilClickable().click();
    }
}