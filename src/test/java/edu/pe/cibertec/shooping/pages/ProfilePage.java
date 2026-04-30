package edu.pe.cibertec.shooping.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ProfilePage {
    private AppiumDriver driver;

    private By tabPerfil = By.xpath("//*[contains(@text, 'Perfil')]");
    private By btnLogout = By.xpath("//*[contains(@content-desc, 'Cerrar') or contains(@text, 'Cerrar')]");
    private By loginScreenTitle = By.xpath("//android.widget.TextView[@text='Iniciar Sesión']");
    private By btnConfirmLogout = By.xpath("//android.widget.TextView[@text='Sí, cerrar sesión']");

    public ProfilePage(AppiumDriver driver) { this.driver = driver; }

    public void abrirMenu() {
        driver.findElement(tabPerfil).click();
    }


    public void cerrarSesion() {
        driver.findElement(btnLogout).click();

        try { Thread.sleep(1500); } catch(Exception e){}

        driver.findElement(btnConfirmLogout).click();
    }

    public boolean estaEnLogin() {
        return driver.findElements(loginScreenTitle).size() > 0;
    }

}