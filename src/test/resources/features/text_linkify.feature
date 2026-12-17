# language: es
@pregunta2 @text
Característica: Controles de texto y validación de estado dinámico
  Como estudiante de pruebas de software
  Quiero ingresar una URL parametrizada en un campo editable EditText
  Para verificar que el componente refleja correctamente el texto ingresado

  Esquema del escenario: Ingresar la URL "<url>" en el campo EditText
    Dado que el usuario navega a una pantalla con campo de texto editable
    Cuando limpia el campo e ingresa la URL "<url>"
    Entonces el campo de texto muestra exactamente la URL "<url>"

    Ejemplos:
      | url                         |
      | https://www.cibertec.edu.pe |