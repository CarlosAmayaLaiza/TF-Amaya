@catalogo
Feature: Catalogo de productos
  Scenario: Ver lista de productos
    Given que el usuario esta logueado en la aplicacion
    When navega al catalogo de productos
    Then deberia ver la lista de productos disponibles

  Scenario: Buscar producto por nombre
    Given que el usuario esta en el catalogo
    When busca el producto "Laptop"
    Then deberia ver productos que contengan "Laptop"
    
  Scenario: Filtrar productos por categoria Electronica
    Given que el usuario esta en el catalogo
    When selecciona el filtro de categoria "Electronica"
    Then deberia ver solo productos de la categoria "Electronica"

  Scenario: No se puede completar compra sin direccion
    Given que el usuario tiene productos en el carrito
    When intenta proceder al checkout
    And confirma la compra sin ingresar direccion
    Then deberia ver error de direccion requerida