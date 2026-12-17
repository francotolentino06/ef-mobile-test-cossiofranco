package com.cibertec.ef.steps;

import com.cibertec.ef.screens.AlertDialogsScreen;
import com.cibertec.ef.screens.InicioScreen;
import net.serenitybdd.annotations.Step;

import static org.assertj.core.api.Assertions.assertThat;

public class AlertDialogsSteps {

    InicioScreen inicioScreen;
    AlertDialogsScreen alertDialogsScreen;

    @Step("Verificar que ApiDemos está abierta en el menú principal")
    public void verificarMenuPrincipal() {
        assertThat(inicioScreen.estaVisible())
                .as("El menú principal de ApiDemos debe estar visible")
                .isTrue();
    }

    @Step("Navegar a App -> Alert Dialogs")
    public void navegarAAlertDialogs() {
        inicioScreen.abrirApp();
        alertDialogsScreen.abrirAlertDialogs();
    }

    @Step("Abrir List dialog y seleccionar \"{0}\"")
    public void seleccionarEnListDialog(String opcion) {
        alertDialogsScreen.abrirListDialog();
        alertDialogsScreen.seleccionarOpcion(opcion);
    }

    @Step("Validar que el mensaje de confirmación contiene \"{0}\"")
    public void validarMensajeConfirmacion(String textoEsperado) {
        String mensaje = alertDialogsScreen.obtenerMensajeConfirmacion();
        assertThat(mensaje)
                .as("El mensaje de confirmación del diálogo debe contener la opción seleccionada")
                .contains(textoEsperado);
    }
}