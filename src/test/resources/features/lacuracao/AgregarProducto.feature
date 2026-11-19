Feature: Búsqueda de productos en la web de La Curacao
  Background:
    Given el usuario ingresa a la página de La Curacao

  @AGREGARPRODUCTOLACURACAO
  Scenario Outline: Usuario puede agregar productos al carrito exitosamente
    When el usuario busca el producto "<Producto>"
    And presiona el botón de buscar
    And selecciona la imagen del "<Nombre>"
    And ingresamos la cantidad del "<Cantidad>"
    And presiona el botón Agregar al carrito
    Then se muestra el mensaje de Tu producto ha sido añadido al carrito

    Examples:
      | Producto         | Cantidad | Nombre                           |
      | laptop lenovo    | 1        | Laptop IA Lenovo IdeaPad 5 2 en 1|
      | lavadora samsung | 2        | Lavadora Samsung 15KG            |
      | microondas       | 3        | Horno Microonda Mabe             |