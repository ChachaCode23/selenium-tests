package com.urbancollection.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final String BASE_URL = "http://localhost:8080";

    private final By linkProductos = By.xpath("//a[contains(@href,'/web/productos')]");
    private final By linkUsuarios = By.xpath("//a[contains(@href,'/web/usuarios')]");
    private final By linkCupones = By.xpath("//a[contains(@href,'/web/cupones')]");
    private final By linkEnvios = By.xpath("//a[contains(@href,'/web/envios')]");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void irAlDashboard() {
        driver.get(BASE_URL + "/web/home");
    }

    public void irAlHome() {
        driver.get(BASE_URL + "/");
    }

    public boolean tieneLinkProductos() {
        try {
            return driver.findElement(linkProductos).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean tieneLinkUsuarios() {
        try {
            return driver.findElement(linkUsuarios).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean tieneLinkCupones() {
        try {
            return driver.findElement(linkCupones).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean tieneLinkEnvios() {
        try {
            return driver.findElement(linkEnvios).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickLinkProductos() {
        wait.until(ExpectedConditions.elementToBeClickable(linkProductos)).click();
    }

    public void clickLinkUsuarios() {
        wait.until(ExpectedConditions.elementToBeClickable(linkUsuarios)).click();
    }

    public String obtenerUrlActual() {
        return driver.getCurrentUrl();
    }

    public String obtenerTituloPagina() {
        return driver.getTitle();
    }

    public boolean paginaCargaCorrectamente() {
        try {
            String pageSource = driver.getPageSource();
            return !pageSource.contains("Whitelabel Error Page")
                    && !pageSource.contains("Internal Server Error");
        } catch (Exception e) {
            return false;
        }
    }
}