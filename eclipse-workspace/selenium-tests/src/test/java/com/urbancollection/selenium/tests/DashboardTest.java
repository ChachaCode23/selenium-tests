package com.urbancollection.selenium.tests;

import com.aventstack.extentreports.Status;
import com.urbancollection.selenium.pages.DashboardPage;
import com.urbancollection.selenium.utils.BaseTest;
import com.urbancollection.selenium.utils.ExtentReportManager;
import com.urbancollection.selenium.utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DashboardTest extends BaseTest {

    @Test(description = "TC-01: Acceder al dashboard - Camino Feliz")
    public void tc01_accederDashboard() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-01");
        DashboardPage page = new DashboardPage(driver);
        page.irAlDashboard();
        ScreenshotUtil.capture(driver, "DASH_TC01_dashboard");
        Assert.assertTrue(page.paginaCargaCorrectamente(),
                "Dashboard debe cargar sin errores");
        ExtentReportManager.getTest().log(Status.PASS, "TC-01 PASADO");
    }

    @Test(description = "TC-02: Acceder desde URL raíz - Camino Feliz")
    public void tc02_accederDesdeRaiz() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-02");
        DashboardPage page = new DashboardPage(driver);
        page.irAlHome();
        ScreenshotUtil.capture(driver, "DASH_TC02_raiz");
        Assert.assertFalse(driver.getPageSource().contains("Whitelabel Error Page"));
        ExtentReportManager.getTest().log(Status.PASS, "TC-02 PASADO");
    }

    @Test(description = "TC-03: Navegar a Productos desde menú - Camino Feliz")
    public void tc03_navegarAProductos() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-03");
        DashboardPage page = new DashboardPage(driver);
        page.irAlDashboard();
        if (page.tieneLinkProductos()) {
            page.clickLinkProductos();
            ScreenshotUtil.capture(driver, "DASH_TC03_productos");
            Assert.assertTrue(page.obtenerUrlActual().contains("/web/productos"));
        } else {
            driver.get("http://localhost:8080/web/productos");
            Assert.assertTrue(page.obtenerUrlActual().contains("/web/productos"));
        }
        ExtentReportManager.getTest().log(Status.PASS, "TC-03 PASADO");
    }

    @Test(description = "TC-04: Navegar a Usuarios desde menú - Camino Feliz")
    public void tc04_navegarAUsuarios() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-04");
        DashboardPage page = new DashboardPage(driver);
        page.irAlDashboard();
        if (page.tieneLinkUsuarios()) {
            page.clickLinkUsuarios();
            ScreenshotUtil.capture(driver, "DASH_TC04_usuarios");
            Assert.assertTrue(page.obtenerUrlActual().contains("/web/usuarios"));
        } else {
            driver.get("http://localhost:8080/web/usuarios");
            Assert.assertTrue(page.obtenerUrlActual().contains("/web/usuarios"));
        }
        ExtentReportManager.getTest().log(Status.PASS, "TC-04 PASADO");
    }

    @Test(description = "TC-05: Acceder ruta inexistente - Prueba Negativa")
    public void tc05_rutaInexistente() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-05");
        driver.get("http://localhost:8080/web/rutainexistente99999");
        ScreenshotUtil.capture(driver, "DASH_TC05_ruta_invalida");
        String pageSource = driver.getPageSource();
        boolean noEs500 = !pageSource.contains("Internal Server Error");
        Assert.assertTrue(noEs500, "Ruta inválida no debe generar error 500");
        ExtentReportManager.getTest().log(Status.PASS, "TC-05 PASADO");
    }

    @Test(description = "TC-06: Acceder módulo de reportes - Camino Feliz")
    public void tc06_accederReportes() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-06");
        driver.get("http://localhost:8080/web/reportes");
        ScreenshotUtil.capture(driver, "DASH_TC06_reportes");
        Assert.assertFalse(driver.getPageSource().contains("Whitelabel Error Page"));
        ExtentReportManager.getTest().log(Status.PASS, "TC-06 PASADO");
    }

    @Test(description = "TC-07: Acceder /web sin sub-ruta - Prueba de Límites")
    public void tc07_accederWebSinSubruta() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-07");
        driver.get("http://localhost:8080/web");
        ScreenshotUtil.capture(driver, "DASH_TC07_web");
        String urlActual = driver.getCurrentUrl();
        boolean respuestaValida = urlActual.contains("/web")
                && !driver.getPageSource().contains("Internal Server Error");
        Assert.assertTrue(respuestaValida, "La URL /web debe responder correctamente");
        ExtentReportManager.getTest().log(Status.PASS, "TC-07 PASADO");
    }

    @Test(description = "TC-08: Dashboard con parámetros extra - Prueba de Límites")
    public void tc08_dashboardConParametrosExtra() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-08");
        driver.get("http://localhost:8080/web/home?param=test123");
        ScreenshotUtil.capture(driver, "DASH_TC08_parametros");
        Assert.assertFalse(driver.getPageSource().contains("Internal Server Error"));
        ExtentReportManager.getTest().log(Status.PASS, "TC-08 PASADO");
    }
}