# language: es
@pregunta1 @alertas
Característica: Diálogos modales y selección de alertas
  Como estudiante de pruebas de software
  Quiero seleccionar una opción en un diálogo de lista
  Para verificar el mensaje de confirmación mostrado por la aplicación

  Escenario: Seleccionar "Command two" en List dialog
    Dado que la aplicación ApiDemos está abierta en el menú principal
    Cuando el usuario navega a Alert Dialogs en la sección App
    Y abre el diálogo "List dialog" y selecciona "Command two"
    Entonces el mensaje de confirmación contiene "Command two"