package com.cibertec.ef.steps;

import com.cibertec.ef.screens.LinkifyScreen;
import com.cibertec.ef.screens.TextMenuScreen;
import net.serenitybdd.annotations.Step;

import static org.assertj.core.api.Assertions.assertThat;

public class LinkifySteps {

    TextMenuScreen textMenuScreen;
    LinkifyScreen linkifyScreen;

    @Step("Navegar a Views -> Controls -> 1. Light Theme")
    public void navegarAPantallaEditable() {
        textMenuScreen.navegarACampoEditable();
    }

    @Step("Limpiar el EditText e ingresar la URL \"{0}\"")
    public void ingresarUrl(String url) {
        linkifyScreen.ingresarUrl(url);
    }

    @Step("Validar que el campo EditText muestra exactamente \"{0}\"")
    public void validarUrlMostrada(String urlEsperada) {
        assertThat(linkifyScreen.obtenerTextoIngresado())
                .as("El campo EditText debe mostrar exactamente la URL ingresada")
                .isEqualTo(urlEsperada);
    }
}