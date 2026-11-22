Feature: Login - La Curacao

  Background:
    Given el usuario ingresa e iniciar sesion en La Curacao
  @LOGIN
  Scenario : Usuario inicia sesion en La Curacao
    Given el usuario ingresa a la página de La Curacao
    When usuario ingresa su correo electronico
    And usuario ingresa su password
    Then valido el Login correcto a La Curacao

  @LOGIN_MEJORADO_JAMIL
  Scenario: Usuario inicia sesison en la Curacao - Mejorado
    And valido el titulo Mis datos de la cuenta
    And presiona en la opcion Mis Datos
    Then se visualiza la informacion de la cuenta del usuario
    And presiona en la opcion Mi libreta de direcciones
    Then se visualiza la informacion de direcciones del usuario
    And presiona en la opcion Mis pedidos
    Then se visualiza la informacion de los pedidos del usuario

  @LOGIN_MEJORADO_ENFOQUE_6
  Scenario: Usuario ingresa e inicia sesion en La Curacao
    Given usuario ingresa e iniciar sesion en la Curacao