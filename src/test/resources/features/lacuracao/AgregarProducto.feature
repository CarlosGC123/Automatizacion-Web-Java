Feature: Búsqueda de productos en la web de La Curacao
  Background:
    Given el usuario ingresa a la página de La Curacao

  @AGREGARPRODUCTOLACURACAO
  Scenario Outline: Usuario puede agregar productos al carrito exitosamente
    When el usuario busca el producto "<Producto>"
    And presiona el ícono de buscar
    And selecciona la imagen del primer producto de la lista
    Then se muestra la opcion agregar al carrito
    And presiona el botón Agregar al carrito
    Then se muestra el mensaje de Tu producto ha sido añadido al carrito
    Examples:
      | Producto          |
      | laptop lenovo     |
      | lavadora samsung  |
      | microondas        |