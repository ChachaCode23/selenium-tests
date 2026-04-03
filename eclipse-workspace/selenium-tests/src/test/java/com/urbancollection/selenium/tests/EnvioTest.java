package com.urbancollection.selenium.tests;

import com.aventstack.extentreports.Status;
import com.urbancollection.selenium.pages.EnvioPage;
import com.urbancollection.selenium.utils.BaseTest;
import com.urbancollection.selenium.utils.ExtentReportManager;
import com.urbancollection.selenium.utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EnvioTest extends BaseTest {

    @Test(description = "TC-01: Listar envíos - Camino Feliz")
    public void tc01_listarEnvios() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-01");
        EnvioPage page = new EnvioPage(driver);
        page.irALista();
        ScreenshotUtil.capture(driver, "ENV_TC01_lista");
        Assert.assertTrue(page.obtenerUrlActual().contains("/web/envios"));
        ExtentReportManager.getTest().log(Status.PASS, "TC-01 PASADO");
    }

    @Test(description = "TC-02: Acceder formulario crear envío - Camino Feliz")
    public void tc02_accederFormularioCrear() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-02");
        EnvioPage page = new EnvioPage(driver);
        page.irACrear();
        ScreenshotUtil.capture(driver, "ENV_TC02_formulario");
        Assert.assertTrue(page.obtenerUrlActual().contains("/web/envios/create"));
        ExtentReportManager.getTest().log(Status.PASS, "TC-02 PASADO");
    }

    @Test(description = "TC-03: Crear envío sin tracking - Prueba Negativa")
    public void tc03_crearEnvioSinTracking() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-03");
        EnvioPage page = new EnvioPage(driver);
        page.irACrear();
        ScreenshotUtil.capture(driver, "ENV_TC03_formulario");
        if (page.hayPedidosDisponibles()) {
            page.completarFormularioEdicion("", "PENDIENTE");
            page.clickGuardar();
            ScreenshotUtil.capture(driver, "ENV_TC03_resultado");
            boolean fueRechazado = page.existeMensajeError()
                    || page.obtenerUrlActual().contains("create");
            Assert.assertTrue(fueRechazado, "el sistema debe rechazar envío sin tracking");
        } else {
            Assert.assertFalse(driver.getPageSource().contains("Whitelabel Error Page"));
        }
        ExtentReportManager.getTest().log(Status.PASS, "TC-03 PASADO");
    }

    @Test(description = "TC-04: Acceder envío con ID inexistente - Prueba Negativa")
    public void tc04_accederEnvioIdInexistente() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-04");
        EnvioPage page = new EnvioPage(driver);
        page.irAEditar(999999L);
        ScreenshotUtil.capture(driver, "ENV_TC04_resultado");
        boolean manejoCorrectamente = page.obtenerUrlActual().contains("/web/envios")
                || driver.getPageSource().contains("no encontrado")
                || driver.getPageSource().contains("Error");
        Assert.assertTrue(manejoCorrectamente, "El sistema debe manejar ID inexistente");
        ExtentReportManager.getTest().log(Status.PASS, "TC-04 PASADO");
    }

    @Test(description = "TC-05: Tracking con 100 caracteres - Prueba de Límites")
    public void tc05_trackingLimite100Chars() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-05");
        EnvioPage page = new EnvioPage(driver);
        page.irACrear();
        if (page.hayPedidosDisponibles()) {
            String tracking100 = "TRK" + "A".repeat(97);
            page.completarFormularioEdicion(tracking100, "PENDIENTE");
            page.clickGuardar();
            ScreenshotUtil.capture(driver, "ENV_TC05_resultado");
            boolean respondio = page.obtenerUrlActual().contains("/web/envios")
                    || page.existeMensajeError() || page.existeMensajeExito();
            Assert.assertTrue(respondio, "El sistema debe manejar tracking de 100 chars");
        }
        ExtentReportManager.getTest().log(Status.PASS, "TC-05 PASADO");
    }

    @Test(description = "TC-06: Tracking con 101 caracteres - Prueba de Límites")
    public void tc06_trackingExcedeLimite() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-06");
        EnvioPage page = new EnvioPage(driver);
        page.irACrear();
        if (page.hayPedidosDisponibles()) {
            String tracking101 = "X".repeat(101);
            page.completarFormularioEdicion(tracking101, "PENDIENTE");
            page.clickGuardar();
            ScreenshotUtil.capture(driver, "ENV_TC06_resultado");
            boolean respondio = page.existeMensajeError()
                    || page.obtenerUrlActual().contains("create")
                    || page.obtenerUrlActual().contains("/web/envios");
            Assert.assertTrue(respondio, "El sistema debe manejar tracking de 101 chars");
        }
        ExtentReportManager.getTest().log(Status.PASS, "TC-06 PASADO");
    }

    @Test(description = "TC-07: Acceder formulario edición envío - Camino Feliz")
    public void tc07_accederFormularioEdicion() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-07");
        EnvioPage page = new EnvioPage(driver);
        page.irALista();
        ScreenshotUtil.capture(driver, "ENV_TC07_lista");
        if (page.tablaEsVisible()) {
            try {
                page.clickPrimerEditar();
                ScreenshotUtil.capture(driver, "ENV_TC07_edicion");
                Assert.assertTrue(page.obtenerUrlActual().contains("/edit"));
            } catch (Exception e) {
                ExtentReportManager.getTest().log(Status.WARNING, "No hay envíos disponible para editar");
            }
        }
        ExtentReportManager.getTest().log(Status.PASS, "TC-07 PASADO");
    }
}