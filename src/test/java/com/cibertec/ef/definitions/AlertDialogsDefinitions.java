package com.cibertec.ef.definitions;

import com.cibertec.ef.steps.AlertDialogsSteps;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.annotations.Steps;

public class AlertDialogsDefinitions {

    @Steps
    AlertDialogsSteps alertDialogsSteps;

    @Dado("que la aplicación ApiDemos está abierta en el menú principal")
    public void appAbiertaEnMenuPrincipal() {
        alertDialogsSteps.verificarMenuPrincipal();
    }

    @Cuando("el usuario navega a Alert Dialogs en la sección App")
    public void navegaAAlertDialogs() {
        alertDialogsSteps.navegarAAlertDialogs();
    }

    @Cuando("abre el diálogo {string} y selecciona {string}")
    public void abreListDialogYSelecciona(String dialogo, String opcion) {
        alertDialogsSteps.seleccionarEnListDialog(opcion);
    }

    @Entonces("el mensaje de confirmación contiene {string}")
    public void mensajeContiene(String textoEsperado) {
        alertDialogsSteps.validarMensajeConfirmacion(textoEsperado);
    }
}