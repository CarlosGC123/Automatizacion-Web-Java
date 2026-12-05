Feature: Suscripcion - La Curacao

  Background:
    Given el usuario ingresa a la página de La Curacao
  @SUSCRIPCION
  Scenario: Proceso de suscripcion exitoso
    When ingresa su correo electronico
    And selecciona el tipo de documento
    And selecciona DNI
    And ingresa numero de documento de indentidad
    And selecciona los terminos y condiciones
    And presiona en el boton Quiero suscribirme
    Then se visualiza el mensaje de suscripcion exitosa