package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.tasks.Login;
import edu.pe.cibertec.shooping.ui.TheMainScreen;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import org.junit.jupiter.api.Assertions;
import edu.pe.cibertec.shooping.ui.LoginScreen;


public class LoginSteps {
    private String email;
    private String password;

    @Given("Andrea opens the shopping Cart application")
    public void opensTheShoopingCartApplication() {
        Actor andrea = OnStage.theActorCalled("Andrea");

    }

    @Given("she enters her email {string} and password {string}")
    public void entersHerEmailAndPassword(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @And("she taps the Login button")
    public void tapsTheLoginButton() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Login.withCredentials(email, password));
    }


    @And("she should see the main screen of the application")
    public void checksTheMainScreenOfTheApplication() {
        boolean isVisible = TheMainScreen.isVisible().answeredBy(OnStage.theActorInTheSpotlight());
        Assertions.assertTrue(isVisible, "Error: No se pudo acceder a la pantalla principal tras el login");
    }


    @Then("deberia ver mensaje de error de login")
    public void verificaMensajeDeError() {
        boolean isErrorVisible = LoginScreen.ERROR_MESSAGE.resolveFor(OnStage.theActorInTheSpotlight()).isVisible();
        Assertions.assertTrue(isErrorVisible, "Error: No se mostró el mensaje de credenciales inválidas");
    }

}
