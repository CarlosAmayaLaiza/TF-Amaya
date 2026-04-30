package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.hooks.AppiumHooks;
import edu.pe.cibertec.shooping.tasks.Login;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import org.junit.jupiter.api.Assertions;

import edu.pe.cibertec.shooping.pages.ProfilePage;

public class LogoutSteps {

    @Given("que el usuario ya inicio sesion")
    public void usuarioYaLogueado() throws InterruptedException {
        OnStage.theActorCalled("Andrea").attemptsTo(Login.withCredentials("admin@test.com", "123456"));
        Thread.sleep(3000);
    }

    @When("hace clic en el menu de usuario")
    public void clicMenu() {
        ProfilePage page = new ProfilePage(AppiumHooks.getDriver());
        page.abrirMenu();
    }

    @And("hace clic en cerrar sesion")
    public void clicCerrarSesion() {
        ProfilePage page = new ProfilePage(AppiumHooks.getDriver());
        page.cerrarSesion();
    }

    @Then("deberia regresar a la pantalla de login")
    public void verificaPantallaLogin() {
        ProfilePage page = new ProfilePage(AppiumHooks.getDriver());
        Assertions.assertTrue(page.estaEnLogin(), "El logout falló");
    }
}