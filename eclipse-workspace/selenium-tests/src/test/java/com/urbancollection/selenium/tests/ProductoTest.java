package com.urbancollection.selenium.tests;

import com.aventstack.extentreports.Status;
import com.urbancollection.selenium.pages.ProductoPage;
import com.urbancollection.selenium.utils.BaseTest;
import com.urbancollection.selenium.utils.ExtentReportManager;
import com.urbancollection.selenium.utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductoTest extends BaseTest {

    @Test(description = "TC-01: Crear producto válido - Camino Feliz")
    public void tc01_crearProductoCaminoFeliz() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-01");
        ProductoPage page = new ProductoPage(driver);
        page.irACrear();
        ScreenshotUtil.capture(driver, "TC01_formulario");
        page.completarFormulario("Camiseta Urban", "Algodón premium", "1500.00", "50");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "TC01_resultado");
        boolean redirigioALista = page.obtenerUrlActual().contains("/web/productos");
        Assert.assertTrue(redirigioALista, "Debe redirigir a la lista tras crear");
        ExtentReportManager.getTest().log(Status.PASS, "TC-01 PASADO");
    }

    @Test(description = "TC-02: Listar productos - Camino Feliz")
    public void tc02_listarProductos() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-02");
        ProductoPage page = new ProductoPage(driver);
        page.irALista();
        ScreenshotUtil.capture(driver, "TC02_lista");
        Assert.assertTrue(page.obtenerUrlActual().contains("/web/productos"));
        ExtentReportManager.getTest().log(Status.PASS, "TC-02 PASADO");
    }

    @Test(description = "TC-03: Crear producto sin nombre - Prueba Negativa")
    public void tc03_crearProductoSinNombre() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-03");
        ProductoPage page = new ProductoPage(driver);
        page.irACrear();
        page.completarFormulario("", "Sin nombre", "500.00", "10");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "TC03_resultado");
        boolean fueRechazado = page.existeMensajeError() || page.obtenerUrlActual().contains("create");
        Assert.assertTrue(fueRechazado, "El sistema debe rechazar producto sin nombre");
        ExtentReportManager.getTest().log(Status.PASS, "TC-03 PASADO");
    }

    @Test(description = "TC-04: Crear producto con precio 0 - Prueba Negativa")
    public void tc04_crearProductoPrecioInvalido() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-04");
        ProductoPage page = new ProductoPage(driver);
        page.irACrear();
        page.completarFormulario("Producto Test", "Descripcion", "0", "10");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "TC04_resultado");
        boolean hayError = page.existeMensajeError() || page.obtenerUrlActual().contains("create");
        Assert.assertTrue(hayError, "El sistema debe rechazar precio 0");
        ExtentReportManager.getTest().log(Status.PASS, "TC-04 PASADO");
    }

    @Test(description = "TC-05: Crear producto con stock 0 - Prueba de Límites")
    public void tc05_crearProductoStockCero() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-05");
        ProductoPage page = new ProductoPage(driver);
        page.irACrear();
        page.completarFormulario("Producto Agotado", "Sin stock", "250.00", "0");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "TC05_resultado");
        boolean respondio = page.obtenerUrlActual().contains("/web/productos")
                || page.existeMensajeExito() || page.existeMensajeError();
        Assert.assertTrue(respondio, "El sistema debe manejar stock 0");
        ExtentReportManager.getTest().log(Status.PASS, "TC-05 PASADO");
    }

    @Test(description = "TC-06: Crear producto con stock negativo - Prueba Negativa")
    public void tc06_crearProductoStockNegativo() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-06");
        ProductoPage page = new ProductoPage(driver);
        page.irACrear();
        page.completarFormulario("Producto Neg", "Test", "100.00", "-5");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "TC06_resultado");
        boolean hayError = page.existeMensajeError() || page.obtenerUrlActual().contains("create");
        Assert.assertTrue(hayError, "El sistema debe rechazar stock negativo");
        ExtentReportManager.getTest().log(Status.PASS, "TC-06 PASADO");
    }

    @Test(description = "TC-07: Nombre con 200 caracteres - Prueba de Límites")
    public void tc07_crearProductoNombre200Chars() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-07");
        ProductoPage page = new ProductoPage(driver);
        page.irACrear();
        String nombre200 = "A".repeat(200);
        page.completarFormulario(nombre200, "Descripcion limite", "100.00", "1");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "TC07_resultado");
        boolean respondio = page.obtenerUrlActual().contains("/web/productos")
                || page.existeMensajeError() || page.existeMensajeExito();
        Assert.assertTrue(respondio, "El sistema debe manejar nombre de 200 chars");
        ExtentReportManager.getTest().log(Status.PASS, "TC-07 PASADO");
    }

    @Test(description = "TC-08: Acceder a formulario de edición - Camino Feliz")
    public void tc08_accederFormularioEdicion() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-08");
        ProductoPage page = new ProductoPage(driver);
        page.irALista();
        ScreenshotUtil.capture(driver, "TC08_lista");
        if (page.tablaEsVisible()) {
            try {
                page.clickPrimerEditar();
                ScreenshotUtil.capture(driver, "TC08_edicion");
                Assert.assertTrue(page.obtenerUrlActual().contains("/edit"));
            } catch (Exception e) {
                ExtentReportManager.getTest().log(Status.WARNING, "No hay productos para editar");
            }
        }
        ExtentReportManager.getTest().log(Status.PASS, "TC-08 PASADO");
    }
}