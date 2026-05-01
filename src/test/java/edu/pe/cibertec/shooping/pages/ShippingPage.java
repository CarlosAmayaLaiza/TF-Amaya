package edu.pe.cibertec.shooping.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ShippingPage {

    private AppiumDriver driver;


    private By txtAddress = By.className("android.widget.EditText");


    private By successMsg = By.xpath(
            "//*[contains(@text,'Pedido Confirmado') or contains(@text,'Gracias por tu compra') or contains(@text,'ORD-2026')]"
    );


    private By errorMsg = By.xpath(
            "//*[contains(@text,'dirección') or contains(@text,'Dirección') or contains(@text,'requerid')]"
    );

    public ShippingPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void ingresarDireccion(String direccion) {
        try { Thread.sleep(1500); } catch(Exception e) {}
        driver.findElement(txtAddress).sendKeys(direccion);
    }

    public void confirmarCompra() {
        try { Thread.sleep(1000); } catch(Exception e) {}

        try {
            driver.findElement(By.xpath("//*[@clickable='true']")).click();
        } catch (Exception e) {
            System.out.println("No se encontró botón de confirmación en esta pantalla");
        }
    }

    public void intentarAvanceSinDireccion() {
        try { Thread.sleep(1000); } catch(Exception e) {}

        try {

            ((io.appium.java_client.AppiumDriver) driver).executeScript(
                    "mobile: scrollGesture",
                    java.util.Map.of(
                            "direction", "down",
                            "percent", 0.7
                    )
            );

            driver.findElement(By.xpath("//*[@clickable='true']")).click();

        } catch (Exception e) {
            System.out.println("No se pudo avanzar sin dirección (esperado en validación)");
        }
    }

    public boolean compraExitosa() {
        try { Thread.sleep(3000); } catch(Exception e) {}
        return driver.findElements(successMsg).size() > 0;
    }

    public boolean errorDireccionVisible() {
        try { Thread.sleep(1000); } catch(Exception e) {}
        return driver.findElements(errorMsg).size() > 0;
    }
}