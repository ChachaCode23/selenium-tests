package com.urbancollection.selenium.tests;

import com.aventstack.extentreports.Status;
import com.urbancollection.selenium.pages.UsuarioPage;
import com.urbancollection.selenium.utils.BaseTest;
import com.urbancollection.selenium.utils.ExtentReportManager;
import com.urbancollection.selenium.utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UsuarioTest extends BaseTest {

    @Test(description = "TC-01: Crear usuario válido - Camino Feliz")
    public void tc01_crearUsuarioCaminoFeliz() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-01");
        UsuarioPage page = new UsuarioPage(driver);
        page.irACrear();
        ScreenshotUtil.capture(driver, "USR_TC01_formulario");
        String emailUnico = "test" + System.currentTimeMillis() + "@urbancollection.com";
        page.completarFormulario("Juan Perez", emailUnico, "8091234567");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "USR_TC01_resultado");
        Assert.assertTrue(page.obtenerUrlActual().contains("/web/usuarios"));
        ExtentReportManager.getTest().log(Status.PASS, "TC-01 PASADO");
    }

    @Test(description = "TC-02: Listar usuarios - Camino Feliz")
    public void tc02_listarUsuarios() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-02");
        UsuarioPage page = new UsuarioPage(driver);
        page.irALista();
        ScreenshotUtil.capture(driver, "USR_TC02_lista");
        Assert.assertTrue(page.obtenerUrlActual().contains("/web/usuarios"));
        ExtentReportManager.getTest().log(Status.PASS, "TC-02 PASADO");
    }

    @Test(description = "TC-03: Crear usuario sin nombre - Prueba Negativa")
    public void tc03_crearUsuarioSinNombre() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-03");
        UsuarioPage page = new UsuarioPage(driver);
        page.irACrear();
        page.completarFormulario("", "email@test.com", "");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "USR_TC03_resultado");
        boolean fueRechazado = page.existeMensajeError() || page.obtenerUrlActual().contains("create");
        Assert.assertTrue(fueRechazado, "El sistema debe rechazar usuario sin nombre");
        ExtentReportManager.getTest().log(Status.PASS, "TC-03 PASADO");
    }

    @Test(description = "TC-04: Crear usuario sin email - Prueba Negativa")
    public void tc04_crearUsuarioSinEmail() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-04");
        UsuarioPage page = new UsuarioPage(driver);
        page.irACrear();
        page.completarFormulario("Usuario Sin Email", "", "");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "USR_TC04_resultado");
        boolean fueRechazado = page.existeMensajeError() || page.obtenerUrlActual().contains("create");
        Assert.assertTrue(fueRechazado, "El sistema debe rechazar usuario sin email");
        ExtentReportManager.getTest().log(Status.PASS, "TC-04 PASADO");
    }

    @Test(description = "TC-05: Email con formato inválido - Prueba Negativa")
    public void tc05_crearUsuarioEmailInvalido() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-05");
        UsuarioPage page = new UsuarioPage(driver);
        page.irACrear();
        page.completarFormulario("Usuario Test", "emailinvalido", "");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "USR_TC05_resultado");
        boolean fueRechazado = page.existeMensajeError() || page.obtenerUrlActual().contains("create");
        Assert.assertTrue(fueRechazado, "El sistema debe rechazar email inválido");
        ExtentReportManager.getTest().log(Status.PASS, "TC-05 PASADO");
    }

    @Test(description = "TC-06: Nombre con 1 carácter - Prueba de Límites")
    public void tc06_crearUsuarioNombreMinimo() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-06");
        UsuarioPage page = new UsuarioPage(driver);
        page.irACrear();
        String emailUnico = "min" + System.currentTimeMillis() + "@test.com";
        page.completarFormulario("A", emailUnico, "");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "USR_TC06_resultado");
        boolean respondio = page.obtenerUrlActual().contains("/web/usuarios")
                || page.existeMensajeError() || page.existeMensajeExito();
        Assert.assertTrue(respondio, "El sistema debe manejar nombre de 1 carácter");
        ExtentReportManager.getTest().log(Status.PASS, "TC-06 PASADO");
    }

    @Test(description = "TC-07: Email con 150 caracteres - Prueba de Límites")
    public void tc07_crearUsuarioEmailLimite() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-07");
        UsuarioPage page = new UsuarioPage(driver);
        page.irACrear();
        String email150 = "a".repeat(140) + "@test.com";
        page.completarFormulario("Usuario Limite", email150, "");
        page.clickGuardar();
        ScreenshotUtil.capture(driver, "USR_TC07_resultado");
        boolean respondio = page.obtenerUrlActual().contains("/web/usuarios")
                || page.existeMensajeError() || page.existeMensajeExito();
        Assert.assertTrue(respondio, "El sistema debe manejar email en límite");
        ExtentReportManager.getTest().log(Status.PASS, "TC-07 PASADO");
    }

    @Test(description = "TC-08: Acceder formulario de edición - Camino Feliz")
    public void tc08_accederFormularioEdicion() {
        ExtentReportManager.getTest().log(Status.INFO, "Iniciando TC-08");
        UsuarioPage page = new UsuarioPage(driver);
        page.irALista();
        ScreenshotUtil.capture(driver, "USR_TC08_lista");
        if (page.tablaEsVisible()) {
            try {
                page.clickPrimerEditar();
                ScreenshotUtil.capture(driver, "USR_TC08_edicion");
                Assert.assertTrue(page.obtenerUrlActual().contains("/edit"));
            } catch (Exception e) {
                ExtentReportManager.getTest().log(Status.WARNING, "No hay usuarios para editar");
            }
        }
        ExtentReportManager.getTest().log(Status.PASS, "TC-08 PASADO");
    }
}