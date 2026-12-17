package com.cibertec.ef.screens;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class LinkifyScreen extends PageObject {

    private final By INPUT_EDIT_TEXT = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.EditText\")");

    public void ingresarUrl(String url) {
        $(INPUT_EDIT_TEXT).waitUntilVisible().clear();
        $(INPUT_EDIT_TEXT).type(url);
    }

    public String obtenerTextoIngresado() {
        return $(INPUT_EDIT_TEXT).waitUntilVisible().getText();
    }
}