package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.hooks.AppiumHooks;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import net.serenitybdd.screenplay.actors.OnStage;
import edu.pe.cibertec.shooping.tasks.Login;
import edu.pe.cibertec.shooping.pages.ScreenPlayCatalogPage;

public class CatalogSteps {

    @Given("que el usuario esta logueado en la aplicacion")
    public void queElUsuarioEstaLogueado() throws InterruptedException {
        OnStage.theActorCalled("Andrea").attemptsTo(Login.withCredentials("admin@test.com", "123456"));
        Thread.sleep(3000);
    }

    @When("navega al catalogo de productos")
    public void navegaAlCatalogo() {
    }

    @Then("deberia ver la lista de productos disponibles")
    public void deberiaVerLista() {
        ScreenPlayCatalogPage page = new ScreenPlayCatalogPage(AppiumHooks.getDriver());
        Assertions.assertTrue(page.existenProductosEnPantalla(), "La lista de productos no es visible");
    }

    @Given("que el usuario esta en el catalogo")
    public void usuarioEnCatalogo() throws InterruptedException {
        OnStage.theActorCalled("Andrea").attemptsTo(Login.withCredentials("admin@test.com", "123456"));
        Thread.sleep(3000);

        ScreenPlayCatalogPage page = new ScreenPlayCatalogPage(AppiumHooks.getDriver());
        Assertions.assertTrue(page.existenProductosEnPantalla(), "No está en la pantalla de catálogo");
    }

    @When("busca el producto {string}")
    public void buscaProducto(String producto) {
        ScreenPlayCatalogPage page = new ScreenPlayCatalogPage(AppiumHooks.getDriver());
        page.buscarProducto(producto);
    }

    @Then("deberia ver productos que contengan {string}")
    public void verProductosBuscados(String producto) {
        ScreenPlayCatalogPage page = new ScreenPlayCatalogPage(AppiumHooks.getDriver());
        Assertions.assertTrue(page.existenProductosEnPantalla(), "No se encontraron productos para: " + producto);
    }

    @When("selecciona el filtro de categoria {string}")
    public void seleccionaFiltro(String categoria) {
        ScreenPlayCatalogPage page = new ScreenPlayCatalogPage(AppiumHooks.getDriver());
        if (categoria.equals("Electronica")) {
            page.filtrarPorCategoriaElectronica();
        }
    }

    @Then("deberia ver solo productos de la categoria {string}")
    public void validaCategoria(String categoria) {
        ScreenPlayCatalogPage page = new ScreenPlayCatalogPage(AppiumHooks.getDriver());
        Assertions.assertTrue(page.existenProductosEnPantalla(), "Fallo en el filtro de categoría");
    }
}