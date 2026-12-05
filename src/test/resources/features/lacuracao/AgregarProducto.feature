Feature: Búsqueda de productos en la web de La Curacao
  Background:
    Given el usuario ingresa a la página de La Curacao

  @AGREGARPRODUCTOLACURACAO
  Scenario Outline: Usuario puede agregar productos al carrito exitosamente
    When el usuario busca el producto "<Producto>"
    And presiona el botón de buscar
    And selecciono el metodo de entrega "<MetodoEntrega>"
    And selecciono la marca "<Marca>"
    And selecciono el vendedor "<VendidoPor>"
    And selecciono el procesador "<Procesador>"
    And selecciono el Tipo de producto "<Tipo>"
    And selecciono el Tipo de carga "<Tipo de carga>"
    And selecciona la imagen del "<Nombre>"
    And ingresamos la cantidad del "<Cantidad>"
    And presiona el botón Agregar al carrito
    Then se muestra el mensaje de Tu producto ha sido añadido al carrito

    Examples:
      | Producto  | MetodoEntrega | Marca  | VendidoPor  | Procesador    | Tipo  | Tipo de carga  |Nombre                                                 | Cantidad                      |
      | MONITOR   | ENVÍO         | Teros  | La Curacao  |               |       |                | Monitor Gaming Teros 27                              |    1                          |
      | MONITOR   | RETIRO        | Xiaomi | Marketplace |               |       |                | MONITOR GAMER XIAOMI G27QI 2026 27                    |    2                          |
      | LAPTOP    | ENVÍO         | Asus   |             | Intel Core i7 |       |                | Windows 11 Home Intel Core i7 16 GB 512GB Vivobook    |1                              |
      | LICUADORA | RETIRO        | Oster  | La Curacao  |               | Combo |                | Licuadora Oster 1.5LT BLSTKAG-RPB + Plancha            | 3                             |
      | Lavadoras | RETIRO        | Samsung| La Curacao  |               |       |  Superior      | Lavadora Samsung 17KG AI Wash EcoBubble WA80F17S8BPE Negra    |     2      |