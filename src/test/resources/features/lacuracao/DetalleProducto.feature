Feature: Visualización de detalle de productos

  Background:
    Given el usuario ingresa a la página de La Curacao

  @DETALLEPRODUCTOLACURACAO
  Scenario Outline: Usuario visualiza el detalle de un producto

    When el usuario busca el producto "<Producto>"
    And presiona el botón de buscar
    And selecciona la imagen del "<Nombre>"
    Then se muestra el nombre del producto "<Nombre>"
    And se muestra la "<Marca>" del producto
    And se muestra el codigo de "<Serie>" del producto
    #And se muestra el "<Precio>" del producto
    And se muestra la opcion Disponible a envio a domicilio
    And se muestra la opcion Disponible retiro en tienda y locker
    And se muestra especificaciones tecnicas del producto

    Examples:
      | Producto          | Nombre                           | Marca  | Serie       | Precio               |
      | laptop lenovo     | Laptop IA Lenovo IdeaPad 5 2 en 1| Lenovo | 83UJ000RLM  | 3,799.00             |
      | lavadora samsung  | Lavadora Samsung 22KG BubbleStorm|Samsung | WA22A8377GV |2,199.00              |
      | microondas        | Horno Microonda Mabe             |Mabe    | GTX-HMM07PBN| 259.00               |
