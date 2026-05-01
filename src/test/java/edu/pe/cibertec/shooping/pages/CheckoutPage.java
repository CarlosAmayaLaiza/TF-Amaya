package edu.pe.cibertec.shooping.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class CheckoutPage {
    private AppiumDriver driver;

    private By btnCheckout = By.xpath("//android.view.View[android.widget.TextView[@text='Proceder al Pago']]");
    private By tabCarrito = By.xpath("//*[contains(@text, 'Carrito')]");
    private By emptyCartMsg = By.xpath("//*[contains(@text, 'vacío')]");
    private By btnConfirmar = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.Button\").instance(0)"
    );
    private By radioContraentrega = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.RadioButton\").instance(2)"
    );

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

    public void confirmarCompra() {
        try { Thread.sleep(2000); } catch(Exception e){}
        // Seleccionar Contraentrega
        try {
            driver.findElement(radioContraentrega).click();
            System.out.println("Contraentrega seleccionada");
        } catch (Exception e) {
            System.out.println("No se pudo seleccionar Contraentrega: " + e.getMessage());
        }
        try { Thread.sleep(1000); } catch(Exception e){}
        // Confirmar compra
        driver.findElement(btnConfirmar).click();
    }

    public boolean mensajeVacioVisible() {
        return driver.findElements(emptyCartMsg).size() > 0;
    }
}