package com.urbancollection.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EnvioPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final String BASE_URL = "http://localhost:8080";

    private final By selectPedido = By.id("pedidoId");
    private final By inputTracking = By.id("tracking");
    private final By selectEstado = By.id("estado");
    private final By btnGuardar = By.xpath("//button[@type='submit']");
    private final By mensajeExito = By.className("alert-success");
    private final By mensajeError = By.className("alert-danger");
    private final By tablaEnvios = By.xpath("//table");

    public EnvioPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void irALista() {
        driver.get(BASE_URL + "/web/envios");
    }

    public void irACrear() {
        driver.get(BASE_URL + "/web/envios/create");
    }

    public void irAEditar(Long id) {
        driver.get(BASE_URL + "/web/envios/" + id + "/edit");
    }

    public void completarFormularioEdicion(String tracking, String estado) {
        WebElement fieldTracking = wait.until(ExpectedConditions.visibilityOfElementLocated(inputTracking));
        fieldTracking.clear();
        fieldTracking.sendKeys(tracking);

        Select selectEstadoEl = new Select(driver.findElement(selectEstado));
        selectEstadoEl.selectByValue(estado);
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
            return driver.findElement(tablaEnvios).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean hayPedidosDisponibles() {
        try {
            Select sel = new Select(driver.findElement(selectPedido));
            return sel.getOptions().size() > 1;
        } catch (Exception e) {
            return false;
        }
    }

    public String obtenerUrlActual() {
        return driver.getCurrentUrl();
    }
}