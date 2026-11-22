Feature: LaCuracao - Filtrado de Productos

  Background:
    Given usuario ingresa e iniciar sesion en la Curacao

  @FILTRADO_PRODUCTOS
  Scenario Outline: Usuario filtra productos en Curacao segun condiciones
    When el usuario busca el producto "<Producto>"
    And presiona el botón de buscar
    And selecciono el metodo de entrega "<MetodoEntrega>"

    Examples:
     | Producto | MetodoEntrega |
     | MONITOR  | ENVÍO         |
     | MONITOR  | RETIRO        |