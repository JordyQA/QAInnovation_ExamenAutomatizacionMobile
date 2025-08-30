package com.nttdata.screens;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static net.serenitybdd.core.Serenity.getDriver;
import static org.apache.commons.io.FileUtils.waitFor;


public class MyDemoAppScreen {

    @AndroidFindBy(xpath = "")
    private WebElement tituloApp;

    @AndroidFindBy(xpath = "")
    private WebElement botonCarrito;

    @AndroidFindBy(xpath = "")
    private WebElement nombreProducto;

    @AndroidFindBy(xpath = "")
    private WebElement cantidadProducto;

    @AndroidFindBy(xpath = "")
    private WebElement prod;

    @AndroidFindBy(xpath = "")
    private WebElement botonAgregar;

    @AndroidFindBy(xpath = "")
    private WebElement carrito;

    @AndroidFindBy(xpath = "")
    private WebElement getNombreProducto;

    @AndroidFindBy(xpath = "")
    private WebElement botonImagenProducto;


    public boolean validarTituloApp(String titulo) {
        WebDriverWait wait = new WebDriverWait(getDriver(), 10);
        wait.until(ExpectedConditions.visibilityOf(tituloApp));
        return tituloApp.getText().equals(titulo);
    }


    public boolean validarProductosCargados() {
        WebDriverWait wait = new WebDriverWait(getDriver(), 10);
        try {
            wait.until(ExpectedConditions.visibilityOf(nombreProducto));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void seleccionarProducto(String producto) {
        WebDriverWait wait = new WebDriverWait(getDriver(), 10);
        wait.until(ExpectedConditions.elementToBeClickable(prod));
        if (nombreProducto.equals(producto)){
            botonImagenProducto.click();
        }else {
            Assert.fail("El producto no está disponible");
        }

    }

    public void agregarUnidades(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            botonAgregar.click();
        }
    }


    public boolean validarCarrito() {
        botonCarrito.click();
        WebDriverWait wait = new WebDriverWait(getDriver(), 10);
        wait.until(ExpectedConditions.visibilityOf(carrito));
        return carrito.isDisplayed();
    }
}
