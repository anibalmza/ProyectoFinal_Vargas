package ar.org.icaro.steps;

import ar.org.icaro.pages.DashboardPage;
import ar.org.icaro.pages.LoginPage;
import ar.org.icaro.pages.PIMPage;
import ar.org.icaro.runner.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class FlujoCompletoSteps {
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private PIMPage pimPage;

    @Given("estoy logueado como {string}")
    public void estoyLogueadoComo(String usuario) {
        loginPage = new LoginPage(Hooks.driver);
        loginPage.goTo();
        dashboardPage = loginPage.loginAs(usuario, "admin123");
        //pimPage = dashboardPage.goToPIM();
        System.out.println("   → Logueado como: " + usuario);
    }

    @And("estoy en la pagina dashboard")
    public void estoyEnLaPaginaDashboard(){
        dashboardPage = new DashboardPage(Hooks.driver);
        Assert.assertTrue(
                dashboardPage.isOnDashboardPage(),
                "Debería estar en la página de dashboard"
        );
        System.out.println("   → Estamos en la página de dashboard");
    }

    @When("hago click en el boton pim")
    public void hagoClickEnElBotonPim() {
        dashboardPage.goToPIM();
        System.out.println("   → Click en PIM");
    }

    @And("ingreso el nombre empleado {string}")
    public void ingresoElNombreEmpleado(String empleado) {
        pimPage = new PIMPage(Hooks.driver);
        pimPage.EmployeenameField(empleado);
        System.out.println("   → Ingresando usuario: " + empleado);
    }

    @When("hago click en el boton search")
    public void hagoClickEnElBotonSearch() {
        pimPage.clickSearchButton();
        System.out.println("   → Click en Search");
    }

    @Then("deberia ver un mensaje record found")
    public void deberiaVerUnMensajeRecordFound() {
        Assert.assertTrue(
                !(pimPage.isOnNoRecordsFound()),
                "Debería mostrarse un mensaje ( ) Records Found"
        );
        System.out.println("   ✓ Verificado: Se muestra mensaje ( ) Records Found");
    }

    @Then("deberia ver un mensaje no record found")
    public void deberiaVerUnMensajeNoRecordFound() {
        Assert.assertTrue(
                pimPage.isOnNoRecordsFound(),
                "Debería mostrarse un mensaje No Records Found"
        );
        System.out.println("   ✓ Verificado: Se muestra mensaje No Records Found");
    }


    @Then("hago click en logout")
    public void hagoClickEnLogout() {
        dashboardPage.logout();
        System.out.println("   → Click en Logout");
    }

    @And("deberia estar en la pagina de login")
    public void deberiaEstarEnLaPaginaDeLogin() {
        Assert.assertTrue(
                loginPage.isOnLoginPage(),
                "Debería estar en la página de login"
        );
        System.out.println("   ✓ Verificado: Estamos en la página de login");
    }

}
