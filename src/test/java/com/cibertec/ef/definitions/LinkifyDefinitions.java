package com.cibertec.ef.definitions;

import com.cibertec.ef.steps.LinkifySteps;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.annotations.Steps;

public class LinkifyDefinitions {

    @Steps
    LinkifySteps linkifySteps;

    @Dado("que el usuario navega a una pantalla con campo de texto editable")
    public void navegaAPantallaEditable() {
        linkifySteps.navegarAPantallaEditable();
    }

    @Cuando("limpia el campo e ingresa la URL {string}")
    public void ingresaUrl(String url) {
        linkifySteps.ingresarUrl(url);
    }

    @Entonces("el campo de texto muestra exactamente la URL {string}")
    public void campoMuestraUrl(String urlEsperada) {
        linkifySteps.validarUrlMostrada(urlEsperada);
    }
}