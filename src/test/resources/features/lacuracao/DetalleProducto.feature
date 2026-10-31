Feature: Visualización de detalle de productos

  Background:
    Given el usuario ingresa a la página de La Curacao

  @DETALLEPRODUCTOLACURACAO
  Scenario Outline: Usuario visualiza el detalle de un producto

    When el usuario busca el producto "<Producto>"
    And presiona el boton de buscar
    And selecciona la imagen del primer producto
    Then se muestra el detalle del producto
    And se muestra la marcar del producto
    And se muestra el nombre del producto
    And se muestra la serie del producto
    And se muestra el precio del producto
    And se muestra carrusel del producto
    And se muestra la opcion Disponible a envio a domicilio
    And se muestra la opcion Disponible retiro en tienda y locker
    And se muestra galeria de imagenes del producto
    And se muestra especificaciones tecnicas del producto

    Examples:
      | Producto      |
      | laptop lenovo |
      | lavadora      |
      | tv             |