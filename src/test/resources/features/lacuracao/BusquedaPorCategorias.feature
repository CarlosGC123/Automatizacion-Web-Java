Feature: Búsqueda de productos por categorías en La Curacao
  Background:
    Given el usuario ingresa a la página de La Curacao
  @CATEGORIASLACURACAO
  Scenario Outline: Usuario navega por diferentes categorías
    When presiona la opcion Categorias
    Then se muestra el menu de Categorias
    And presiona la opcion "<Categoria>"
    Then se muestra el título del listado de productos de la categoría "<Categoria>"

    Examples:
      | Categoria      |
      | Estilo de vida |
      | Tecnología     |
      | Electrohogar   |
      | Hogar          |
      | Muebles        |

  @SUBCATEGORIASLACURACAO
  Scenario Outline: Usuario navega por las subcategorías de una categoría
    And presiona la opcion Categorias
    Then se muestra el menu de Categorias
    When se posiciona el cursor en la opcion "<Categoria>"
    And selecciona la subcategoría "<Categoria>"-"<Subcategoria>"
    Then se muestra el titulo del listado de productos de la subcategoría "<Subcategoria>"

    Examples:
      | Categoria       | Subcategoria      |
      | Estilo de vida  | Laptops           |
      | Tecnología      | Gaming            |
      | Electrohogar    | Electrodomésticos |
      | Electrohogar    | Licuadoras         |
      | Hogar           | Cocina            |