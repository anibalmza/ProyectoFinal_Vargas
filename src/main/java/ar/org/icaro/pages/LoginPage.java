package ar.org.icaro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    // Localizadores
    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.className("orangehrm-login-button");
    private By errorMessage = By.className("oxd-alert--error");
    private By errorMessageField = By.xpath("//span[text()='Required']");

    private static final String URL = "https://opensource-demo.orangehrmlive.com/";

    // Constructor
    public LoginPage(WebDriver driver){
        super(driver);
    }

    // Navega a la página de login
    public LoginPage goTo() {
        driver.get(URL);
        return this;
    }

    // Ingresa el nombre de usuario
    public LoginPage enterUsername(String username){
        type(usernameField,username);
        return this;
    }

    // Ingresa la contraseña
    public LoginPage enterPassword(String password) {
        type(passwordField,password);
        return this;
    }

    // Hace click en el boton Login
    // Retorna DashboardPage porque esperamos un login exitoso
    public DashboardPage clickLogin(){
        click(loginButton);
        return new DashboardPage(driver);
    }

    // Hace click en Login sin esperar navegación
    // Usado para tests donde esperamos error
    public void clickLoginButton() {
        click(loginButton);
    }

    // Realiza login completo en una solo metodo
    public DashboardPage loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        return clickLogin();
    }

    // Realiza login completo donde esperamos error
    public LoginPage loginExpectingError(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        click(loginButton);
        return this;
    }

    // Verifica si estamos en la pagina de login
    public boolean isOnLoginPage(){
        return waitForUrlContains("login");
    }

    // Verifica si se muestra mensaje de error
    public boolean isErrorDisplayed() {
        return isElementVisible(errorMessage);
    }

    // Verifica si se muestra mensaje de error de campo
    public boolean isErrorFieldDisplayed() {
        return isElementVisible(errorMessageField);
    }

    // Obtiene el texto del mensaje de error
    public String getErrorMessage() {
        return getText(errorMessage);
    }

    // Verifica si el campo usuario es visible
    public boolean isUsernameFieldDisplayed() {
        return isElementVisible(usernameField);
    }

    // Verifica si el campo contraseña es visible
    public boolean isPasswordFieldDisplayed() {
        return isElementVisible(passwordField);
    }

    // Verifica si el boton de login es visible
    public boolean isLoginButtonDisplayed() {
        return isElementVisible(loginButton);
    }
}