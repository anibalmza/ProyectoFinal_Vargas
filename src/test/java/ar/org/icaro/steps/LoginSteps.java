package ar.org.icaro.steps;

import ar.org.icaro.pages.DashboardPage;
import ar.org.icaro.pages.LoginPage;
import ar.org.icaro.runner.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {
    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Given("estoy en la pagina de login de OrangeHRM")
    public void estoyEnLaPaginaDeLoginDeOrangeHRM() {
        // Creamos LoginPage usando el driver estático de Hooks
        loginPage = new LoginPage(Hooks.driver);
        loginPage.goTo();
        System.out.println("   → Navegando a la página de login");
    }

    @When("ingreso el usuario {string}")
    public void ingresoElUsuario(String usuario) {
        loginPage.enterUsername(usuario);
        System.out.println("   → Ingresando usuario: " + usuario);
    }

    @And("ingreso la contraseña {string}")
    public void ingresoLaContrasena(String password) {
        loginPage.enterPassword(password);
        System.out.println("   → Ingresando contraseña: " );
    }

    @And("hago click en el boton login")
    public void hagoClickEnElBotonLogin() {
        // No asignamos a inventoryPage aquí porque podría fallar
        loginPage.clickLoginButton();
        System.out.println("   → Click en botón Login");
    }

    // ============================================================
    // THEN STEPS - Verificaciones
    // ============================================================

    @Then("deberia estar en la pagina de dashboard")
    public void deberiaEstarEnLaPaginaDeDashboard() {
        dashboardPage = new DashboardPage(Hooks.driver);
        Assert.assertTrue(
                dashboardPage.isOnDashboardPage(),
                "Debería estar en la página de dashboard"
        );
        System.out.println("   ✓ Verificado: Estamos en la página de dashboard");
    }

    @And("el titulo deberia ser {string}")
    public void elTituloDeberiaSer(String tituloEsperado) {
        dashboardPage = new DashboardPage(Hooks.driver);
        String tituloActual = dashboardPage.getTitle();
        Assert.assertEquals(
                tituloActual,
                tituloEsperado,
                "El título no coincide"
        );
        System.out.println("   ✓ Verificado: Título es '" + tituloActual + "'");
    }

    @Then("deberia ver un mensaje de error")
    public void deberiaVerUnMensajeDeError() {
        Assert.assertTrue(
                loginPage.isErrorDisplayed(),
                "Debería mostrarse un mensaje de error"
        );
        System.out.println("   ✓ Verificado: Se muestra mensaje de error");
    }

    @Then("deberia ver un mensaje de error de campo")
    public void deberiaVerUnMensajeDeErrorDeCampo() {
        Assert.assertTrue(
                loginPage.isErrorFieldDisplayed(),
                "Debería mostrarse un mensaje de error"
        );
        System.out.println("   ✓ Verificado: Se muestra mensaje de error");
    }

    @Then("deberia ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensajeEsperado) {
        String mensajeActual = loginPage.getErrorMessage();
        Assert.assertEquals(
                mensajeActual,
                mensajeEsperado,
                "El mensaje de error no coincide"
        );
        System.out.println("   ✓ Verificado: Mensaje es '" + mensajeActual + "'");
    }

    @And("deberia permanecer en la pagina de login")
    public void deberiaPermanecerEnLaPaginaDeLogin() {
        Assert.assertTrue(
                loginPage.isOnLoginPage(),
                "Debería permanecer en la página de login"
        );
        System.out.println("   ✓ Verificado: Permanecemos en la página de login");
    }

    @Then("deberia ver la pagina de login")
    public void deberiaVerLaPaginaDeLogin() {
        loginPage = new LoginPage(Hooks.driver);
        Assert.assertTrue(
                loginPage.isLoginButtonDisplayed(),
                "Debería estar en la página de login"
        );
        System.out.println("   ✓ Verificado: Estamos en la página de login");
    }
}