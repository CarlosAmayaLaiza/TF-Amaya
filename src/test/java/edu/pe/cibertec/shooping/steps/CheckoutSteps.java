package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.hooks.AppiumHooks;
import edu.pe.cibertec.shooping.pages.ScreenPlayCatalogPage;
import edu.pe.cibertec.shooping.tasks.Login;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import org.junit.jupiter.api.Assertions;

import edu.pe.cibertec.shooping.pages.CheckoutPage;
import edu.pe.cibertec.shooping.pages.ShippingPage;

public class CheckoutSteps {

    @Given("que el usuario tiene productos en el carrito")
    public void usuarioTieneProductos() throws InterruptedException {
        OnStage.theActorCalled("Andrea")
                .attemptsTo(Login.withCredentials("admin@test.com", "123456"));

        Thread.sleep(3000);

        ScreenPlayCatalogPage catalog = new ScreenPlayCatalogPage(AppiumHooks.getDriver());
        catalog.agregarPrimerProductoAlCarrito();
    }

    @When("procede al checkout")
    public void procedeCheckout() {
        CheckoutPage page = new CheckoutPage(AppiumHooks.getDriver());
        page.procederCheckout();
    }

    @And("ingresa los datos de envio")
    public void ingresaDatosEnvio() {
        ShippingPage page = new ShippingPage(AppiumHooks.getDriver());
        page.ingresarDireccion("Av. Las Flores 123");
    }
    @And("confirma la compra")
    public void confirmaLaCompra() {
        CheckoutPage page = new CheckoutPage(AppiumHooks.getDriver());
        page.confirmarCompra();
    }

    @Then("deberia ver el mensaje de compra exitosa")
    public void verificaCompraExitosa() {
        ShippingPage page = new ShippingPage(AppiumHooks.getDriver());

        Assertions.assertTrue(
                page.compraExitosa(),
                "No se mostró el mensaje de éxito"
        );
    }

    @Given("que el usuario tiene el carrito vacio")
    public void carritoVacio() throws InterruptedException {
        OnStage.theActorCalled("Andrea")
                .attemptsTo(Login.withCredentials("admin@test.com", "123456"));

        Thread.sleep(3000);
    }

    @When("intenta proceder al checkout")
    public void intentaCheckout() {
        CheckoutPage page = new CheckoutPage(AppiumHooks.getDriver());
        page.procederCheckout();
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void verificaMensajeVacio() {
        CheckoutPage page = new CheckoutPage(AppiumHooks.getDriver());

        Assertions.assertTrue(
                page.mensajeVacioVisible(),
                "No se mostró la alerta de carrito vacío"
        );
    }

    @And("confirma la compra sin ingresar direccion")
    public void confirmaCompraSinDireccion() {
        ShippingPage page = new ShippingPage(AppiumHooks.getDriver());

        page.intentarAvanceSinDireccion();
    }

    @Then("deberia ver error de direccion requerida")
    public void verificaErrorDireccion() {
        ShippingPage page = new ShippingPage(AppiumHooks.getDriver());

        Assertions.assertTrue(
                page.errorDireccionVisible(),
                "El sistema permitió avanzar sin dirección"
        );
    }
}