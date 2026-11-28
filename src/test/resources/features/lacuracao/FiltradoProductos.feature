Feature: LaCuracao - Filtrado de Productos

  Background:
    Given el usuario ingresa a la página de La Curacao

  @FILTRADO_PRODUCTOS
  Scenario Outline: Usuario filtra productos en Curacao segun condiciones
    When el usuario busca el producto "<Producto>"
    And presiona el botón de buscar
    And selecciono el metodo de entrega "<MetodoEntrega>"
    And selecciono la marca "<Marca>"
    And selecciono el vendedor "<VendidoPor>"
    And selecciono el procesador "<Procesador>"
    And selecciono el Tipo de producto "<Tipo>"
    And selecciono el Tipo de carga "<Tipo de carga>"

    Examples:
      | Producto  | MetodoEntrega | Marca  | VendidoPor  | Procesador    | Tipo  | Tipo de carga  |
      | MONITOR   | ENVÍO         | Teros  | La Curacao  |               |       |                |
      | MONITOR   | RETIRO        | Xiaomi | Marketplace |               |       |                |
      | LAPTOP    | ENVÍO         | Asus   |             | Intel Core i7 |       |                |
      | LICUADORA | RETIRO        | Oster  | La Curacao  |               | Combo |                |
      | Lavadoras | RETIRO        | Samsung| La Curacao  |               |       |  Superior      |