package com.urbancollection.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CuponPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final String BASE_URL = "http://localhost:8080";

    private final By inputCodigo = By.id("codigo");
    private final By selectTipo = By.id("tipo");
    private final By inputValor = By.id("valorDescuento");
    private final By inputMinimo = By.id("minimoCompra");
    private final By btnGuardar = By.xpath("//button[@type='submit']");
    private final By mensajeExito = By.className("alert-success");
    private final By mensajeError = By.className("alert-danger");
    private final By tablaCupones = By.xpath("//table");

    public CuponPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void irALista() {
        driver.get(BASE_URL + "/web/cupones");
    }

    public void irACrear() {
        driver.get(BASE_URL + "/web/cupones/create");
    }

    public void completarFormulario(String codigo, String tipo, String valorDescuento, String minimoCompra) {
        WebElement fieldCodigo = wait.until(ExpectedConditions.visibilityOfElementLocated(inputCodigo));
        fieldCodigo.clear();
        fieldCodigo.sendKeys(codigo);

        Select selectTipoEl = new Select(driver.findElement(selectTipo));
        selectTipoEl.selectByValue(tipo);

        WebElement fieldValor = driver.findElement(inputValor);
        fieldValor.clear();
        fieldValor.sendKeys(valorDescuento);

        if (minimoCompra != null && !minimoCompra.isEmpty()) {
            WebElement fieldMinimo = driver.findElement(inputMinimo);
            fieldMinimo.clear();
            fieldMinimo.sendKeys(minimoCompra);
        }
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
            return driver.findElement(tablaCupones).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String obtenerUrlActual() {
        return driver.getCurrentUrl();
    }
}