Feature: Búsqueda de productos en la web de La Curacao
  Background:
    Given el usuario ingresa a la página de La Curacao

  @AGREGARPRODUCTOLACURACAO
  Scenario Outline: Usuario puede agregar productos al carrito exitosamente
    When el usuario busca el producto "<Producto>"
    And presiona el botón de buscar
    And selecciona la imagen del primer producto de la lista
    And incrementa la cantidad del producto hasta "<Cantidad>"
    And presiona el botón Agregar al carrito
    Then se muestra el mensaje de Tu producto ha sido añadido al carrito

    Examples:
      | Producto         | Cantidad |
      | laptop lenovo    | 1        |
      | lavadora samsung | 2        |
      | microondas       | 3        |