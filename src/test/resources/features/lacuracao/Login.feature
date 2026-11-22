Feature: Login - La Curacao

  Background:
    Given el usuario ingresa e iniciar sesion en La Curacao
  @LOGIN_MEJORADO
  Scenario: Usuario inicia sesison en la Curacao - Mejorado
    And valido el titulo Mis datos de la cuenta
    And presiona en la opcion Mis Datos
    Then se visualiza la informacion de la cuenta del usuario
    And presiona en la opcion Mi libreta de direcciones
    Then se visualiza la informacion de direcciones del usuario
    And presiona en la opcion Mis pedidos
    Then se visualiza la informacion de los pedidos del usuario
