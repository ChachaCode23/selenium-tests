package com.urbancollection.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UsuarioPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final String BASE_URL = "http://localhost:8080";

    private final By inputNombre = By.id("nombre");
    private final By inputEmail = By.id("correo");
    private final By btnGuardar = By.xpath("//button[@type='submit']");
    private final By mensajeExito = By.className("alert-success");
    private final By mensajeError = By.className("alert-danger");
    private final By tablaUsuarios = By.xpath("//table");

    public UsuarioPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void irALista() {
        driver.get(BASE_URL + "/web/usuarios");
    }

    public void irACrear() {
        driver.get(BASE_URL + "/web/usuarios/create");
    }

    public void completarFormulario(String nombre, String email, String telefono) {
        WebElement fieldNombre = wait.until(ExpectedConditions.visibilityOfElementLocated(inputNombre));
        fieldNombre.clear();
        fieldNombre.sendKeys(nombre);

        WebElement fieldEmail = driver.findElement(inputEmail);
        fieldEmail.clear();
        fieldEmail.sendKeys(email);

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
            return driver.findElement(tablaUsuarios).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String obtenerUrlActual() {
        return driver.getCurrentUrl();
    }
}