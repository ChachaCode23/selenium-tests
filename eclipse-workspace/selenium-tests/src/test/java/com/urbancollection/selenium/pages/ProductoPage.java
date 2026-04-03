package com.urbancollection.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductoPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final String BASE_URL = "http://localhost:8080";

    private final By inputNombre = By.id("nombre");
    private final By inputDescripcion = By.id("descripcion");
    private final By inputPrecio = By.id("precio");
    private final By inputStock = By.id("stock");
    private final By btnGuardar = By.xpath("//button[@type='submit']");
    private final By mensajeExito = By.className("alert-success");
    private final By mensajeError = By.className("alert-danger");
    private final By tablaProductos = By.xpath("//table");

    public ProductoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void irALista() {
        driver.get(BASE_URL + "/web/productos");
    }

    public void irACrear() {
        driver.get(BASE_URL + "/web/productos/create");
    }

    public void completarFormulario(String nombre, String descripcion, String precio, String stock) {
        WebElement fieldNombre = wait.until(ExpectedConditions.visibilityOfElementLocated(inputNombre));
        fieldNombre.clear();
        fieldNombre.sendKeys(nombre);

        if (!descripcion.isEmpty()) {
            WebElement fieldDesc = driver.findElement(inputDescripcion);
            fieldDesc.clear();
            fieldDesc.sendKeys(descripcion);
        }

        WebElement fieldPrecio = driver.findElement(inputPrecio);
        fieldPrecio.clear();
        fieldPrecio.sendKeys(precio);

        WebElement fieldStock = driver.findElement(inputStock);
        fieldStock.clear();
        fieldStock.sendKeys(stock);
    }

    public void clickGuardar() {
        driver.findElement(btnGuardar).click();
    }

    public void clickPrimerEditar() {
        By btnEditar = By.xpath("//a[contains(@href,'/edit')]");
        wait.until(ExpectedConditions.elementToBeClickable(btnEditar)).click();
    }

    public void clickPrimerEliminar() {
        By btnEliminar = By.xpath("//form[contains(@action,'/delete')]//button");
        wait.until(ExpectedConditions.elementToBeClickable(btnEliminar)).click();
    }

    public boolean existeMensajeExito() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(mensajeExito)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean existeMensajeError() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(mensajeError)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean tablaEsVisible() {
        try {
            return driver.findElement(tablaProductos).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String obtenerUrlActual() {
        return driver.getCurrentUrl();
    }
}