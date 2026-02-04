package ar.org.icaro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DashboardPage extends BasePage{

    // Localizadores
    // Título de la página (muestra "OrangeHRM")
    private By pageHeader = By.className("oxd-topbar-header-title");

    // Menú hamburguesa (tres líneas horizontales)
    private By menuButton = By.className("oxd-topbar-header-hamburger");

    // Menu usuario (Foto del Usuario)
    private By menuUsuario = By.className("oxd-userdropdown-tab");

    // Link de PIM dentro del menú lateral
    private By pimLink = By.xpath("//span[text()='PIM']");

    // Link de logout dentro del menú usuario
    private By logoutLink = By.xpath("//a[text()='Logout']");

    // Constructor
    public DashboardPage(WebDriver driver) {
        super(driver);
    }


    // Navega a la pagina PIM
    public PIMPage goToPIM() {
        // verificar si esta visible el menu hamburguesa
        if(isOnMenuHamburger()){
//            System.out.println("El Menu Hamburguesa esta Visible");
            wait.until(ExpectedConditions.elementToBeClickable(menuButton));
            click(menuButton);
//        }else{
//            System.out.println("El Menu Hamburguesa NO esta Visible");
        }

        // hacer clic en el link PIM
        wait.until(ExpectedConditions.visibilityOfElementLocated(pimLink));
        click(pimLink);
        return new PIMPage(driver);
    }

    // Realiza el logout
    public LoginPage logout(){
        wait.until(ExpectedConditions.elementToBeClickable(menuUsuario));
        click(menuUsuario);

        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutLink));
        click(logoutLink);

        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("dashboard")));
        return new LoginPage(driver);
    }


    // Verifica si estamos en la página de dashboard
    public boolean isOnDashboardPage(){
        return waitForUrlContains("dashboard");
    }

    // Obtiene el título de la pagina
    public String getHeaderText(){
        return getText(pageHeader);
    }

    // Verifica si el menu hamburguesa es visible
    public boolean isOnMenuHamburger(){
        return isElementVisible(menuButton);
    }

}