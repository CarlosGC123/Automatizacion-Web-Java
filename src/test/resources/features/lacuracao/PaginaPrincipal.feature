Feature: Página principal de La Curacao
  Background:
    Given el usuario ingresa a la página de La Curacao
  @HOMELACURACAO
  Scenario: Validar carga correcta de la página principal
    Then se muestra el logo de La Curacao
    And se muestra el buscador de productos
    And se muestra la opcion Sigue tu pedido
    And se muestra la opcion Mi cuenta
    And se muestra la opcion Categorias
    And se muestra la opcion Ingresa tu ubicacion
    And se muestra un carrusel
    And se muestra el titulo Potencia y tecnología para una gran experiencia
    And se muestra el Lo último en tecnología
    And se muestra el titulo Renueva tu casa
    And se muestra la opcion Libro de Reclamaciones
    And se muestra la razon social