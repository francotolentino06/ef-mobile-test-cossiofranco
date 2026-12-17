package com.cibertec.ef.screens;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class TextMenuScreen extends PageObject {

    private final By OPCION_VIEWS = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Views\")");
    private final By DESPLAZAR_HASTA_CONTROLS = AppiumBy.androidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true))"
                    + ".scrollIntoView(new UiSelector().text(\"Controls\"))");
    private final By OPCION_CONTROLS = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Controls\")");
    private final By OPCION_LIGHT_THEME = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"1. Light Theme\")");

    public void navegarACampoEditable() {
        $(OPCION_VIEWS).waitUntilClickable().click();
        $(DESPLAZAR_HASTA_CONTROLS);
        $(OPCION_CONTROLS).waitUntilClickable().click();
        $(OPCION_LIGHT_THEME).waitUntilClickable().click();
    }
}