Feature: Búsqueda de productos por categorías en La Curacao
  Background:
    Given el usuario ingresa a la página de La Curacao
  @CATEGORIASLACURACAO
  Scenario Outline: Usuario navega por diferentes categorías
    When el usuario visualiza la opcion Categorias
    And presiona la opcion Categorias
    Then se muestra el menu de Categorias
    And presiona la opcion "<Categoria>"
    Then se muestra el título del listado de productos de la categoría "<Categoria>"

    Examples:
      | Categoria      |
      | Estilo de vida |
      | Tecnologia     |
      | Electrohogar   |
      | Hogar          |
      | Muebles        |

  @SUBCATEGORIASLACURACAO
  Scenario Outline: Usuario navega por las subcategorías de una categoría
    When el usuario visualiza la opción Categorías
    And presiona la opción Categorías
    Then se muestra el menú de Categorías
    When presiona la categoría "<Categoria>"
    And selecciona la subcategoría "<Subcategoria>"
    Then se muestra el titulo del listado de productos de la subcategoría "<Subcategoria>"

    Examples:
      | Categoria    | Subcategoria      |
      | Tecnología   | Laptops           |
      | Tecnología   | Gaming            |
      | Electrohogar | Electrodomésticos |
      | Electrohogar | Licuadora         |
      | Hogar        | Cocina            |