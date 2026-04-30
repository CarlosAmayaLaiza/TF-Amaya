package edu.pe.cibertec.shooping.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class CheckoutPage {
    private AppiumDriver driver;

    private By btnCheckout = By.xpath("//android.view.View[android.widget.TextView[@text='Proceder al Pago']]");
    private By tabCarrito = By.xpath("//*[contains(@text, 'Carrito')]");
    private By emptyCartMsg = By.xpath("//*[contains(@text, 'vacío')]");

    public CheckoutPage(AppiumDriver driver) { this.driver = driver; }

    public void procederCheckout() {
        driver.findElement(tabCarrito).click();

        try { Thread.sleep(2000); } catch(Exception e){}
        try {
            driver.findElement(btnCheckout).click();
        } catch (Exception e) {
            System.out.println("Test de carrito vacío. No hay botón de proceder.");
        }

    }

    public boolean mensajeVacioVisible() {
        return driver.findElements(emptyCartMsg).size() > 0;
    }
}