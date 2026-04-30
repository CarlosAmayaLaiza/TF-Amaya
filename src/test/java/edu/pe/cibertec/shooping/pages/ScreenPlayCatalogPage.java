package edu.pe.cibertec.shooping.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ScreenPlayCatalogPage {
    private AppiumDriver driver;


    private By searchInput = By.className("android.widget.EditText");
    private By categoryElectronica = By.xpath("//*[@text='Electrónica']");
    private By productList = By.xpath("//*[contains(@text, 'S/.')]");
    private By btnAgregarCarrito = By.xpath("//*[@content-desc='Agregar al carrito']");

    public ScreenPlayCatalogPage(AppiumDriver driver) { this.driver = driver; }

    public void buscarProducto(String producto) {
        driver.findElement(searchInput).sendKeys(producto);

    }

    public void filtrarPorCategoriaElectronica() {
        driver.findElement(categoryElectronica).click();
    }

    public boolean existenProductosEnPantalla() {
        return driver.findElements(productList).size() > 0;
    }

    public void agregarPrimerProductoAlCarrito() {
        driver.findElement(btnAgregarCarrito).click();
        try { Thread.sleep(2000); } catch(Exception e){}
    }
}