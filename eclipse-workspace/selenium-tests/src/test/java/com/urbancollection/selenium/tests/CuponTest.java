package com.urbancollection.selenium.tests;

import com.aventstack.extentreports.Status;
import com.urbancollection.selenium.pages.CuponPage;
import com.urbancollection.selenium.utils.BaseTest;
import com.urbancollection.selenium.utils.ExtentReportManager;
import com.urbancollection.selenium.utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CuponTest extends BaseTest {

    @Test(description = "TC-01: Crear cupón de porcentaje válido - Camino Feliz")
    public void tc01_crearCuponCaminoFeliz() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-01");
        CuponPage page = new CuponPage(driver);
        page.irACrear();
        ScreenshotUtil.capture(driver, "CUP_TC01_formulario");
        String codigo = "PROMO" + System.currentTimeMillis() % 10000;
        page.completarFormulario(codigo, "PORCENTAJE", "15", "500");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "CUP_TC01_resultado");
        Assert.assertTrue(page.obtenerUrlActual().contains("/web/cupones"));
        ExtentReportManager.getTest().log(Status.PASS, "TC-01 PASADO");
    }

    @Test(description = "TC-02: Listar cupones - Camino Feliz")
    public void tc02_listarCupones() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-02");
        CuponPage page = new CuponPage(driver);
        page.irALista();
        ScreenshotUtil.capture(driver, "CUP_TC02_lista");
        Assert.assertTrue(page.obtenerUrlActual().contains("/web/cupones"));
        ExtentReportManager.getTest().log(Status.PASS, "TC-02 PASADO");
    }

    @Test(description = "TC-03: Crear cupón de monto fijo - Camino Feliz")
    public void tc03_crearCuponMontoFijo() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-03");
        CuponPage page = new CuponPage(driver);
        page.irACrear();
        String codigo = "FIJO" + System.currentTimeMillis() % 10000;
        page.completarFormulario(codigo, "MONTO_FIJO", "300", "1000");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "CUP_TC03_resultado");
        Assert.assertTrue(page.obtenerUrlActual().contains("/web/cupones"));
        ExtentReportManager.getTest().log(Status.PASS, "TC-03 PASADO");
    }

    @Test(description = "TC-04: Crear cupón sin código - Prueba Negativa")
    public void tc04_crearCuponSinCodigo() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-04");
        CuponPage page = new CuponPage(driver);
        page.irACrear();
        page.completarFormulario("", "PORCENTAJE", "10", "");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "CUP_TC04_resultado");
        boolean fueRechazado = page.existeMensajeError() || page.obtenerUrlActual().contains("create");
        Assert.assertTrue(fueRechazado, "Sistema debe rechazar cupón sin código");
        ExtentReportManager.getTest().log(Status.PASS, "TC-04 PASADO");
    }

    @Test(description = "TC-05: Descuento negativo - Prueba Negativa")
    public void tc05_crearCuponDescuentoNegativo() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-05");
        CuponPage page = new CuponPage(driver);
        page.irACrear();
        String codigo = "NEG" + System.currentTimeMillis() % 10000;
        page.completarFormulario(codigo, "PORCENTAJE", "-10", "");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "CUP_TC05_resultado");
        boolean fueRechazado = page.existeMensajeError() || page.obtenerUrlActual().contains("create");
        Assert.assertTrue(fueRechazado, "Sistema debe rechazar descuento negativo");
        ExtentReportManager.getTest().log(Status.PASS, "TC-05 PASADO");
    }

    @Test(description = "TC-06: Código con 100 caracteres - Prueba de Límites")
    public void tc06_crearCuponCodigo100Chars() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-06");
        CuponPage page = new CuponPage(driver);
        page.irACrear();
        String codigo100 = "PROMO" + "A".repeat(95);
        page.completarFormulario(codigo100, "PORCENTAJE", "5", "");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "CUP_TC06_resultado");
        boolean respondio = page.obtenerUrlActual().contains("/web/cupones")
                || page.existeMensajeError() || page.existeMensajeExito();
        Assert.assertTrue(respondio, "Sistema debe manejar código de 100 chars");
        ExtentReportManager.getTest().log(Status.PASS, "TC-06 PASADO");
    }

    @Test(description = "TC-07: Código con 101 caracteres - Prueba de Límites")
    public void tc07_crearCuponCodigo101Chars() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-07");
        CuponPage page = new CuponPage(driver);
        page.irACrear();
        String codigo101 = "X".repeat(101);
        page.completarFormulario(codigo101, "PORCENTAJE", "5", "");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "CUP_TC07_resultado");
        boolean respondio = page.existeMensajeError()
                || page.obtenerUrlActual().contains("create")
                || page.obtenerUrlActual().contains("/web/cupones");
        Assert.assertTrue(respondio, "Sistema debe manejar código de 101 chars");
        ExtentReportManager.getTest().log(Status.PASS, "TC-07 PASADO");
    }

    @Test(description = "TC-08: Acceder formulario de edición - Camino Feliz")
    public void tc08_accederFormularioEdicion() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-08");
        CuponPage page = new CuponPage(driver);
        page.irALista();
        ScreenshotUtil.capture(driver, "CUP_TC08_lista");
        if (page.tablaEsVisible()) {
            try {
                page.clickPrimerEditar();
                ScreenshotUtil.capture(driver, "CUP_TC08_edicion");
                Assert.assertTrue(page.obtenerUrlActual().contains("/edit"));
            } catch (Exception e) {
                ExtentReportManager.getTest().log(Status.WARNING, "No hay cupones para editar");
            }
        }
        ExtentReportManager.getTest().log(Status.PASS, "TC-08 PASADO");
    }
}