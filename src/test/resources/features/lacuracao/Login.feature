Feature: Login - La Curacao

  @LOGIN
  Scenario : Usuario inicia sesion en La Curacao
    Given el usuario ingresa a la página de La Curacao
    When usuario ingresa su correo electronico
    And usuario ingresa su password
    Then valido el Login correcto a La Curacao

  @LOGIN_MEJORADO
  Scenario: Usuario ingresa e inicia sesion en La Curacao
    Given usuario ingresa e iniciar sesion en la Curacao